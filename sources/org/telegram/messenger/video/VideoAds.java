package org.telegram.messenger.video;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_clickSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_getSponsoredMessages;
import org.telegram.tlgen.TLMethod_messages_reportSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_viewSponsoredMessage;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private w51 bulletin;
    private d61 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private g76 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private z19 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new b0d(this, 1);

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final io showCrossAnimated;
        private final io showTimerAnimated;
        private final long startTime;
        private final jp timer;
        private final io timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            jp jpVar = new jp(false, true, true);
            this.timer = jpVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = j38.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            jpVar.setCallback(view);
            jpVar.b = 17;
            jpVar.w(cn.M(12.0f));
            jpVar.x(cn.r1("fonts/num.otf"));
            jpVar.N = cn.q.x;
            jpVar.u(-1);
            m93 m93Var = m93.h;
            this.showCrossAnimated = new io(view, 0L, 420L, m93Var);
            this.showTimerAnimated = new io(view, 0L, 420L, m93Var);
            this.timerScaleAnimated = new io(view, 0L, 420L, m93Var);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            float centerX = getBounds().centerX();
            float centerY = getBounds().centerY();
            long currentTimeMillis = ((this.paused ? this.pausedTime : System.currentTimeMillis()) - this.minusTime) - this.startTime;
            long max = Math.max(0L, this.min_display_duration - currentTimeMillis);
            long j = this.min_display_duration;
            float f = max / j;
            float e = this.showTimerAnimated.e(currentTimeMillis < j);
            String valueOf = String.valueOf((int) Math.ceil(max / 1000.0d));
            float f2 = this.timerScaleAnimated.f(false, valueOf.length() >= 3 ? 0.825f : valueOf.length() >= 2 ? 0.875f : 1.0f);
            canvas.save();
            canvas.scale(f2, f2, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            jp jpVar = this.timer;
            jpVar.C = (int) (this.alpha * e);
            jpVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * e));
            this.paint.setStrokeWidth(cn.M(2.0f));
            RectF rectF = cn.P;
            rectF.set(centerX - cn.M(9.0f), centerY - cn.M(9.0f), cn.M(9.0f) + centerX, cn.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float e2 = this.showCrossAnimated.e((1.0f - f) * 360.0f > 75.0f);
            float V1 = cn.V1(centerX, cn.M(8.0f) + centerX, e);
            float V12 = cn.V1(centerY, centerY - cn.M(8.0f), e);
            float V13 = cn.V1(0.35f, 1.0f, e2) * cn.Y1(e, cn.M(5.0f), cn.M(3.0f));
            this.paint.setAlpha((int) (this.alpha * e2));
            float f3 = V1 - V13;
            float f4 = V12 - V13;
            float f5 = V1 + V13;
            float f6 = V13 + V12;
            canvas.drawLine(f3, f4, f5, f6, this.paint);
            canvas.drawLine(f3, f6, f5, f4, this.paint);
            if (e > 0.0f) {
                this.parentView.invalidate();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return cn.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return cn.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        public boolean isCrossAvailable() {
            return (this.paused ? this.pausedTime : System.currentTimeMillis() - this.minusTime) - this.startTime > this.min_display_duration;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.alpha = i;
        }

        public void setColor(int i) {
            this.timer.u(i);
            this.paint.setColor(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.timer.setColorFilter(colorFilter);
            this.paint.setColorFilter(colorFilter);
        }

        public void setPaused(boolean z) {
            if (this.paused == z) {
                return;
            }
            this.paused = z;
            if (z) {
                this.pausedTime = System.currentTimeMillis();
            } else {
                this.minusTime += System.currentTimeMillis() - this.pausedTime;
            }
        }
    }

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    private static class VideoAdsCache {
        final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
        int betweenDelay;
        long loadTime;
        boolean loaded;
        final int msgId;
        int startDelay;

        public VideoAdsCache(int i) {
            this.msgId = i;
        }
    }

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    private static class VideoAdsLocation {
        int currentAccount;
        long dialogId;

        public VideoAdsLocation(int i, long j) {
            this.currentAccount = i;
            this.dialogId = j;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                VideoAdsLocation videoAdsLocation = (VideoAdsLocation) obj;
                if (this.currentAccount == videoAdsLocation.currentAccount && this.dialogId == videoAdsLocation.dialogId) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.currentAccount), Long.valueOf(this.dialogId));
        }
    }

    private VideoAds(int i, long j, int i2, d61 d61Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(d61Var);
    }

    private void checkPopupShownCallback() {
        if (this.lastPopupShown != isPopupShown()) {
            this.lastPopupShown = isPopupShown();
            Runnable runnable = this.onPopupCallback;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public static void dropCache() {
        cached.evictAll();
    }

    private void init(d61 d61Var) {
        this.bulletinFactory = d61Var;
        this.lastTime = System.currentTimeMillis();
        this.first = true;
        VideoAdsCache videoAdsCache = this.cache;
        if (!videoAdsCache.loaded) {
            load();
            return;
        }
        this.start_delay = videoAdsCache.startDelay;
        this.between_delay = videoAdsCache.betweenDelay;
        this.ads.addAll(videoAdsCache.ads);
        this.loaded = true;
        schedule();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$0(TLObject tLObject) {
        if (this.loading) {
            if (tLObject instanceof TLRPC.TL_messages_sponsoredMessages) {
                TLRPC.TL_messages_sponsoredMessages tL_messages_sponsoredMessages = (TLRPC.TL_messages_sponsoredMessages) tLObject;
                pq7.v1(this.currentAccount).o4(tL_messages_sponsoredMessages.users, false);
                pq7.v1(this.currentAccount).h4(tL_messages_sponsoredMessages.chats, false);
                this.ads.addAll(tL_messages_sponsoredMessages.messages);
                this.start_delay = tL_messages_sponsoredMessages.start_delay;
                this.between_delay = tL_messages_sponsoredMessages.between_delay;
                this.cache.ads.clear();
                this.cache.ads.addAll(tL_messages_sponsoredMessages.messages);
                VideoAdsCache videoAdsCache = this.cache;
                videoAdsCache.startDelay = tL_messages_sponsoredMessages.start_delay;
                videoAdsCache.betweenDelay = tL_messages_sponsoredMessages.between_delay;
            }
            this.cache.loadTime = System.currentTimeMillis();
            this.cache.loaded = true;
            this.loaded = true;
            this.loading = false;
            schedule();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$1(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new fxc(this, tLObject, (byte) 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        cn.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(g76 g76Var) {
        if (!hwc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        g76Var.v();
        w51 w51Var = this.bulletin;
        if (w51Var != null) {
            w51Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(xo6.M0(2131754481, null)).j();
        pq7.v1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, g76 g76Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        d61 d61Var = this.bulletinFactory;
        bb3 bb3Var = new bb3();
        b0d b0dVar = new b0d(this, (byte) 0);
        Objects.requireNonNull(g76Var);
        yq1 yq1Var = new yq1(g76Var, (byte) 8);
        int i2 = gt9.u1;
        if (context == null) {
            return;
        }
        TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tLMethod_messages_reportSponsoredMessage.random_id = bArr;
        tLMethod_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_reportSponsoredMessage, new md5(context, bb3Var, j, bArr, yq1Var, d61Var, b0dVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(g76 g76Var) {
        if (!hwc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        g76Var.v();
        w51 w51Var = this.bulletin;
        if (w51Var != null) {
            w51Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(xo6.M0(2131754481, null)).j();
        pq7.v1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(kyc kycVar) {
        kycVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
    
        if (r4.startsWith("https://" + pq7.v1(r22.currentAccount).S2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(w51 w51Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, h8c h8cVar, AdLayout adLayout, kyc kycVar, View view) {
        ViewGroup viewGroup;
        bb3 bb3Var;
        Context context2;
        int i;
        w51 w51Var2 = this.bulletin;
        if (w51Var2 == null || w51Var2 != w51Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) w51Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        bb3 bb3Var2 = new bb3();
        final g76 g76Var = new g76(viewGroup, bb3Var2, this.bulletin.e, true, false, false);
        g76Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g76Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        g76Var.P = true;
        g76Var.s = (short) 0;
        g76Var.t = false;
        g76Var.Q = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            bb3Var = bb3Var2;
            if (!hwc.h(this.currentAccount).p() && !pq7.v1(this.currentAccount).R3() && !tL_sponsoredMessage.can_report) {
                final byte b = 1;
                g76Var.b(R.drawable.msg_block2, xo6.M0(2131748962, null), new Runnable(this) { // from class: a0d
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        g76 g76Var2 = g76Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$15(g76Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(g76Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                g76Var.b(R.drawable.msg_info, xo6.M0(2131754939, null), new fxc(context2, bb3Var, (byte) 9), false);
                String M0 = xo6.M0(2131745793, null);
                bbb bbbVar = new bbb(this, context2, tL_sponsoredMessage, g76Var, (byte) 26);
                g76Var = g76Var;
                g76Var.b(R.drawable.msg_block2, M0, bbbVar, false);
                if (!pq7.v1(this.currentAccount).R3()) {
                    g76Var.k();
                    final byte b2 = 0;
                    g76Var.b(R.drawable.msg_cancel, xo6.M0(2131745881, null), new Runnable(this) { // from class: a0d
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            g76 g76Var2 = g76Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$15(g76Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(g76Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (g76Var.A() <= 0) {
                this.currentMenu = g76Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                kycVar.a(Boolean.TRUE);
                g76Var.p = new fxc(this, kycVar, (byte) 8);
                g76Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        g76 M = g76Var.M();
        bb3Var = bb3Var2;
        c8 c8Var = new c8(0, bb3Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(xo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(xo6.a0 ? 0 : cn.M(40.0f), 0, xo6.a0 ? cn.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new jq1(g76Var, (byte) 3));
        M.r(c8Var, mgf.o(-1, -2));
        M.r(new l8(context2, bb3Var), mgf.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(cn.L0(str2, false), pq7.v1(this.currentAccount).S2)) {
            TextView textView = new TextView(context2);
            n9c.X(textView, l8c.Rc, bb3Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(10.0f));
            textView.setMaxWidth(cn.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(m31.x(parse, null, null, m31.a(parse.getHost()), null));
            int i2 = l8c.C5;
            l4a W = l8c.W(l8c.u0(i2, bb3Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            j9c M2 = n9c.M(i2);
            textView.setBackground(W);
            n9c.j(textView, W, null, M2, bb3Var);
            textView.setOnClickListener(new xh((Object) this, (Object) g76Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 18));
            textView.setOnLongClickListener(new av(tL_sponsoredMessage, (byte) 20));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            n9c.X(textView2, l8c.y8, bb3Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(10.0f));
            textView2.setMaxWidth(cn.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = l8c.C5;
            l4a W2 = l8c.W(l8c.u0(i3, bb3Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            j9c M3 = n9c.M(i3);
            textView2.setBackground(W2);
            n9c.j(textView2, W2, null, M3, bb3Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: e0d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b3;
                    TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                    switch (b4) {
                        case 0:
                            VideoAds.lambda$show$9(tL_sponsoredMessage2, view2);
                            break;
                        default:
                            VideoAds.lambda$show$10(tL_sponsoredMessage2, view2);
                            break;
                    }
                }
            });
            arrayList.add(textView2);
        }
        if (tL_sponsoredMessage.additional_info != null) {
            TextView textView3 = new TextView(context2);
            n9c.X(textView3, l8c.y8, bb3Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(10.0f));
            textView3.setMaxWidth(cn.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = l8c.C5;
            l4a W3 = l8c.W(l8c.u0(i4, h8cVar), 0, 6);
            j9c M4 = n9c.M(i4);
            textView3.setBackground(W3);
            n9c.j(textView3, W3, null, M4, h8cVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: e0d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b42 = b4;
                    TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                    switch (b42) {
                        case 0:
                            VideoAds.lambda$show$9(tL_sponsoredMessage2, view2);
                            break;
                        default:
                            VideoAds.lambda$show$10(tL_sponsoredMessage2, view2);
                            break;
                    }
                }
            });
            arrayList.add(textView3);
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            View view2 = (View) arrayList.get(i5);
            if (i5 > 0) {
                FrameLayout frameLayout = new FrameLayout(context2);
                n9c.h(l8c.X6, bb3Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = mgf.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, mgf.o(i, -2));
        }
        g76Var.b(R.drawable.msg_channel, xo6.M0(2131744698, null), new u30(g76Var, M, (byte) 13), false);
        if (!hwc.h(this.currentAccount).p()) {
            final byte b5 = 1;
            g76Var.b(R.drawable.msg_block2, xo6.M0(2131748962, null), new Runnable(this) { // from class: a0d
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    g76 g76Var2 = g76Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$15(g76Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(g76Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (g76Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        m31.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, pq7.v1(hwc.w0).r4.P2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            w51 w51Var = this.bulletin;
            if (w51Var != null) {
                w51Var.b();
                return;
            }
            return;
        }
        if (!hwc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        w51 w51Var2 = this.bulletin;
        if (w51Var2 != null) {
            w51Var2.b();
            this.bulletin = null;
        }
        pq7.v1(this.currentAccount).n0(true);
        this.bulletinFactory.c(xo6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(w51 w51Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        w51 w51Var2 = this.bulletin;
        if (w51Var2 == null || w51Var2 != w51Var) {
            return;
        }
        w51Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
        w51Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(w51 w51Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        w51 w51Var2 = this.bulletin;
        if (w51Var2 == null || w51Var2 != w51Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            cn.r(runnable);
            return;
        }
        cn.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            w51 w51Var3 = this.bulletin;
            if (w51Var3 != null) {
                w51Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            cn.h3(runnable, j2);
            return;
        }
        w51 w51Var4 = this.bulletin;
        w51Var4.j = (int) j3;
        w51Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(w51 w51Var, boolean[] zArr) {
        w51 w51Var2 = this.bulletin;
        if (w51Var2 == null || w51Var2 != w51Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        g76 g76Var = this.currentMenu;
        if (g76Var != null) {
            g76Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        this.currentBulletinPassedTime = 0L;
        this.lastTime = System.currentTimeMillis();
        if (this.waitingPaused) {
            this.waitingTimeSince = System.currentTimeMillis();
        }
        if (!this.ads.isEmpty()) {
            this.ads.remove(0);
        }
        this.first = false;
        schedule();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$7(g76 g76Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        g76Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        m31.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, pq7.v1(this.currentAccount).r4.P2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        cn.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        cn.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(z19 z19Var) {
        if (z19Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (hwc.h(this.currentAccount).p() && pq7.v1(this.currentAccount).M2()) {
            return;
        }
        this.loading = true;
        TLMethod_messages_getSponsoredMessages tLMethod_messages_getSponsoredMessages = new TLMethod_messages_getSponsoredMessages();
        tLMethod_messages_getSponsoredMessages.peer = pq7.v1(this.currentAccount).m1(this.dialogId);
        tLMethod_messages_getSponsoredMessages.flags |= 1;
        tLMethod_messages_getSponsoredMessages.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getSponsoredMessages, new aka(this, (byte) 24));
    }

    public static VideoAds make(int i, long j, int i2, d61 d61Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, d61Var, videoAdsCache);
    }

    private void schedule() {
        cn.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        cn.h3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        w51 w51Var = this.bulletin;
        if (w51Var != null) {
            w51Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        h8c h8cVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, h8cVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // a51
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, a51, e8c
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        p5b p5bVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = l8c.xi;
        p5bVar.i(new AdOptionsDrawable(X2, l8c.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, xz5.b(tL_sponsoredMessage.media.document), xz5.c(ok4.y(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = ok4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, xz5.i(y, tL_sponsoredMessage.media.photo), xz5.i(ok4.y(tL_sponsoredMessage.media.photo.sizes, 48, true, y, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = ok4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, xz5.i(y2, tL_sponsoredMessage.photo), xz5.i(ok4.y(tL_sponsoredMessage.photo.sizes, 48, true, y2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(l8c.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new o2c(this, closeDrawable, (byte) 14));
        final w51 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final fpb fpbVar = new fpb((Object) this, (Object) b, (Object) tL_sponsoredMessage, (byte) 29);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        kyc kycVar = new kyc() { // from class: c0d
            @Override // kyc
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, fpbVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        cn.h3(fpbVar, tL_sponsoredMessage.min_display_duration * 1000);
        w51 w51Var2 = this.bulletin;
        w51Var2.s = false;
        w51Var2.w = new d0d(this, b, new boolean[1], (byte) 0);
        adLayout.titleTextView.setRightDrawableOnClick(new pi5(this, b, tL_sponsoredMessage, X, h8cVar, adLayout, kycVar, (byte) 1));
        w51 w51Var3 = this.bulletin;
        o2c o2cVar = new o2c(this, tL_sponsoredMessage, (byte) 15);
        a51 a51Var = w51Var3.e;
        if (a51Var != null) {
            a51Var.setOnClickListener(o2cVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        z19 z19Var = this.premiumSheet;
        if (z19Var != null) {
            z19Var.dismiss();
            this.premiumSheet = null;
        }
        z19 z19Var2 = new z19(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return cn.X(LaunchActivity.O1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e
            public Activity getParentActivity() {
                Activity X = cn.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.O1 : X;
            }
        }, 3, true);
        this.premiumSheet = z19Var2;
        z19Var2.m(new fxc(this, z19Var2, (byte) 6));
        z19Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        g76 g76Var = this.currentMenu;
        if (g76Var != null && g76Var.G()) {
            return true;
        }
        z19 z19Var = this.premiumSheet;
        return (z19Var == null || z19Var.L) ? false : true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
        tLMethod_messages_clickSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        tLMethod_messages_clickSponsoredMessage.media = false;
        tLMethod_messages_clickSponsoredMessage.fullscreen = false;
        boolean z = g41.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLMethod_messages_viewSponsoredMessage tLMethod_messages_viewSponsoredMessage = new TLMethod_messages_viewSponsoredMessage();
        tLMethod_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = g41.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            cn.r(this.showRunnable);
            if (z) {
                this.waitingTimeSince = System.currentTimeMillis();
                return;
            }
            this.lastTime += System.currentTimeMillis() - this.waitingTimeSince;
            if (this.bulletin == null) {
                schedule();
            }
        }
    }

    public void stop() {
        if (this.bulletin != null) {
            this.currentBulletinPassedTime = System.currentTimeMillis() - this.bulletinShowTime;
            if (!this.ads.isEmpty()) {
                if (this.currentBulletinPassedTime > this.ads.get(0).min_display_duration * 1000) {
                    this.currentBulletinPassedTime = 0L;
                    this.ads.remove(0);
                    this.first = false;
                }
            }
            this.bulletin.b();
            this.bulletin = null;
        } else {
            this.currentBulletinPassedTime = 0L;
        }
        g76 g76Var = this.currentMenu;
        if (g76Var != null) {
            g76Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        cn.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final z4c text = new z4c(xo6.M0(2131744708, null), 11.0f, cn.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = y50.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = cn.P;
            rectF.set(getBounds());
            rectF.left += cn.M(4.0f);
            this.backgroundPaint.setColor(l8c.q1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + cn.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - cn.M(12.99f), getBounds().centerY() - cn.M(5.665f), getBounds().right - cn.M(1.66f), cn.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return cn.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + cn.M(4.0f) + cn.M(18.0f));
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.alpha = i / 255.0f;
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    /* loaded from: classes3.dex */
    public static class AdLayout extends r41 {
        public final ImageView buttonView;
        public final yg0 imageView;
        private final LinearLayout linearLayout;
        public final vj6 subtitleTextView;
        public final p5b titleTextView;

        public AdLayout(Context context, h8c h8cVar) {
            super(context, h8cVar);
            setBackground(getThemedColor(l8c.oj));
            yg0 yg0Var = new yg0(context);
            this.imageView = yg0Var;
            yg0Var.setRoundRadius(cn.M(48.0f));
            addView(yg0Var, mgf.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = l8c.qj;
            getThemedColor(i);
            int i2 = l8c.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, mgf.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            p5b p5bVar = new p5b(context);
            this.titleTextView = p5bVar;
            p5bVar.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            n9c.W(p5bVar, i, h8cVar);
            p5bVar.setTextSize(14);
            p5bVar.setTypeface(cn.o());
            linearLayout.addView(p5bVar);
            vj6 vj6Var = new vj6(context, null);
            this.subtitleTextView = vj6Var;
            vj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            n9c.X(vj6Var, i, h8cVar);
            n9c.G(vj6Var, i2, h8cVar);
            vj6Var.setTypeface(Typeface.SANS_SERIF);
            vj6Var.setTextSize(1, 13.0f);
            linearLayout.addView(vj6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = l8c.xi;
            l4a d0 = l8c.d0(l8c.q1(0.15f, getThemedColor(i3)), 7, -1);
            j9c K = n9c.K(0.15f, i3);
            imageView.setBackground(d0);
            n9c.j(imageView, d0, null, K, h8cVar);
            addView(imageView, mgf.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // a51
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(mgf.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // a51
        public void onShow() {
            super.onShow();
        }

        @Override // a51, e8c
        public void addColorKeys(HashSet hashSet) {
        }
    }
}
