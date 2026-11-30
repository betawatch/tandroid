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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private w21 bulletin;
    private e31 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private jw5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private io8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new cic(this, 1);

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    /* loaded from: classes.dex */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final mm showCrossAnimated;
        private final mm showTimerAnimated;
        private final long startTime;
        private final hn timer;
        private final mm timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            hn hnVar = new hn(false, true, true);
            this.timer = hnVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = lq7.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            hnVar.setCallback(view);
            hnVar.b = 17;
            hnVar.w(hl.M(12.0f));
            hnVar.x(hl.o1("fonts/num.otf"));
            hnVar.N = hl.q.x;
            hnVar.u(-1);
            v43 v43Var = v43.h;
            this.showCrossAnimated = new mm(view, 0L, 420L, v43Var);
            this.showTimerAnimated = new mm(view, 0L, 420L, v43Var);
            this.timerScaleAnimated = new mm(view, 0L, 420L, v43Var);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            float centerX = getBounds().centerX();
            float centerY = getBounds().centerY();
            long currentTimeMillis = ((this.paused ? this.pausedTime : System.currentTimeMillis()) - this.minusTime) - this.startTime;
            long max = Math.max(0L, this.min_display_duration - currentTimeMillis);
            long j = this.min_display_duration;
            float f = max / j;
            float d = this.showTimerAnimated.d(currentTimeMillis < j);
            String valueOf = String.valueOf((int) Math.ceil(max / 1000.0d));
            float e = this.timerScaleAnimated.e(false, valueOf.length() >= 3 ? 0.825f : valueOf.length() >= 2 ? 0.875f : 1.0f);
            canvas.save();
            canvas.scale(e, e, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            hn hnVar = this.timer;
            hnVar.C = (int) (this.alpha * d);
            hnVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(hl.M(2.0f));
            RectF rectF = hl.P;
            rectF.set(centerX - hl.M(9.0f), centerY - hl.M(9.0f), hl.M(9.0f) + centerX, hl.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float d2 = this.showCrossAnimated.d((1.0f - f) * 360.0f > 75.0f);
            float S1 = hl.S1(centerX, hl.M(8.0f) + centerX, d);
            float S12 = hl.S1(centerY, centerY - hl.M(8.0f), d);
            float S13 = hl.S1(0.35f, 1.0f, d2) * hl.V1(d, hl.M(5.0f), hl.M(3.0f));
            this.paint.setAlpha((int) (this.alpha * d2));
            float f2 = S1 - S13;
            float f3 = S12 - S13;
            float f4 = S1 + S13;
            float f5 = S13 + S12;
            canvas.drawLine(f2, f3, f4, f5, this.paint);
            canvas.drawLine(f2, f5, f4, f3, this.paint);
            if (d > 0.0f) {
                this.parentView.invalidate();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return hl.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return hl.M(24.0f);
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

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    /* loaded from: classes.dex */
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

    private VideoAds(int i, long j, int i2, e31 e31Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(e31Var);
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

    private void init(e31 e31Var) {
        this.bulletinFactory = e31Var;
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
                ef7.s1(this.currentAccount).j4(tL_messages_sponsoredMessages.users, false);
                ef7.s1(this.currentAccount).c4(tL_messages_sponsoredMessages.chats, false);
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
        hl.d3(new sac(this, tLObject, (byte) 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        hl.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(jw5 jw5Var) {
        if (!wec.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        jw5Var.v();
        w21 w21Var = this.bulletin;
        if (w21Var != null) {
            w21Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(xd6.M0(2131754481, null)).j();
        ef7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, jw5 jw5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        e31 e31Var = this.bulletinFactory;
        i63 i63Var = new i63();
        cic cicVar = new cic(this, (byte) 0);
        Objects.requireNonNull(jw5Var);
        xn1 xn1Var = new xn1(jw5Var, (byte) 12);
        int i2 = ef9.v1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new i35(context, i63Var, j, bArr, xn1Var, e31Var, cicVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(jw5 jw5Var) {
        if (!wec.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        jw5Var.v();
        w21 w21Var = this.bulletin;
        if (w21Var != null) {
            w21Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(xd6.M0(2131754481, null)).j();
        ef7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(ngc ngcVar) {
        ngcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
    
        if (r4.startsWith("https://" + ef7.s1(r21.currentAccount).N2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(w21 w21Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, trb trbVar, AdLayout adLayout, ngc ngcVar, View view) {
        ViewGroup viewGroup;
        i63 i63Var;
        Context context2;
        byte b;
        int i;
        w21 w21Var2 = this.bulletin;
        if (w21Var2 == null || w21Var2 != w21Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) w21Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        i63 i63Var2 = new i63();
        final jw5 jw5Var = new jw5(viewGroup, i63Var2, this.bulletin.e, true, false, false);
        jw5Var.M = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = jw5Var.I;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        jw5Var.N = true;
        jw5Var.s = (short) 0;
        jw5Var.t = false;
        jw5Var.O = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            b = 13;
            i63Var = i63Var2;
            if (!wec.h(this.currentAccount).p() && !ef7.s1(this.currentAccount).M3() && !tL_sponsoredMessage.can_report) {
                final byte b2 = 1;
                jw5Var.b(R.drawable.msg_block2, xd6.M0(2131749069, null), new Runnable(this) { // from class: bic
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        jw5 jw5Var2 = jw5Var;
                        VideoAds videoAds = this.b;
                        switch (b3) {
                            case 0:
                                videoAds.lambda$show$15(jw5Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(jw5Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                jw5Var.b(R.drawable.msg_info, xd6.M0(2131754939, null), new sac(context2, i63Var, (byte) 14), false);
                String M0 = xd6.M0(2131745953, null);
                cwa cwaVar = new cwa((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) jw5Var, (byte) 24);
                jw5Var = jw5Var;
                jw5Var.b(R.drawable.msg_block2, M0, cwaVar, false);
                if (!ef7.s1(this.currentAccount).M3()) {
                    jw5Var.k();
                    final byte b3 = 0;
                    jw5Var.b(R.drawable.msg_cancel, xd6.M0(2131746039, null), new Runnable(this) { // from class: bic
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            jw5 jw5Var2 = jw5Var;
                            VideoAds videoAds = this.b;
                            switch (b32) {
                                case 0:
                                    videoAds.lambda$show$15(jw5Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(jw5Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (jw5Var.A() <= 0) {
                this.currentMenu = jw5Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                ngcVar.a(Boolean.TRUE);
                jw5Var.p = new sac(this, ngcVar, b);
                jw5Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        jw5 M = jw5Var.M();
        i63Var = i63Var2;
        a8 a8Var = new a8(0, i63Var, context, true, false);
        context2 = context;
        a8Var.setItemHeight(44);
        a8Var.j(xd6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
        a8Var.getTextView().setPadding(xd6.a0 ? 0 : hl.M(40.0f), 0, xd6.a0 ? hl.M(40.0f) : 0, 0);
        a8Var.setOnClickListener(new sn1(jw5Var, (byte) 3));
        M.r(a8Var, rwe.o(-1, -2));
        M.r(new j8(context2, i63Var), rwe.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(hl.K0(str2, false), ef7.s1(this.currentAccount).N2)) {
            TextView textView = new TextView(context2);
            vsb.X(textView, xrb.Xc, i63Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(hl.M(18.0f), hl.M(10.0f), hl.M(18.0f), hl.M(10.0f));
            textView.setMaxWidth(hl.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(n01.x(parse, null, null, n01.a(parse.getHost()), null));
            int i2 = xrb.I5;
            hf0 Y = xrb.Y(xrb.v0(i2, i63Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            rsb M2 = vsb.M(i2);
            textView.setBackground(Y);
            vsb.j(textView, Y, null, M2, i63Var);
            textView.setOnClickListener(new cg((Object) this, (Object) jw5Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 17));
            textView.setOnLongClickListener(new ys(tL_sponsoredMessage, (byte) 19));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            vsb.X(textView2, xrb.E8, i63Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(hl.M(18.0f), hl.M(10.0f), hl.M(18.0f), hl.M(10.0f));
            textView2.setMaxWidth(hl.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = xrb.I5;
            hf0 Y2 = xrb.Y(xrb.v0(i3, i63Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            rsb M3 = vsb.M(i3);
            textView2.setBackground(Y2);
            vsb.j(textView2, Y2, null, M3, i63Var);
            final byte b4 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: eic
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                    switch (b5) {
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
            vsb.X(textView3, xrb.E8, i63Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(hl.M(18.0f), hl.M(10.0f), hl.M(18.0f), hl.M(10.0f));
            textView3.setMaxWidth(hl.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = xrb.I5;
            hf0 Y3 = xrb.Y(xrb.v0(i4, trbVar), 0, 6);
            rsb M4 = vsb.M(i4);
            textView3.setBackground(Y3);
            vsb.j(textView3, Y3, null, M4, trbVar);
            final byte b5 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: eic
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b52 = b5;
                    TLRPC.TL_sponsoredMessage tL_sponsoredMessage2 = tL_sponsoredMessage;
                    switch (b52) {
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
                vsb.h(xrb.d7, i63Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = rwe.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, rwe.o(i, -2));
        }
        b = 13;
        jw5Var.b(R.drawable.msg_channel, xd6.M0(2131744897, null), new b10(jw5Var, M, b), false);
        if (!wec.h(this.currentAccount).p()) {
            final byte b22 = 1;
            jw5Var.b(R.drawable.msg_block2, xd6.M0(2131749069, null), new Runnable(this) { // from class: bic
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b22;
                    jw5 jw5Var2 = jw5Var;
                    VideoAds videoAds = this.b;
                    switch (b32) {
                        case 0:
                            videoAds.lambda$show$15(jw5Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(jw5Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (jw5Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        n01.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, ef7.s1(wec.t0).l4.J2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            w21 w21Var = this.bulletin;
            if (w21Var != null) {
                w21Var.b();
                return;
            }
            return;
        }
        if (!wec.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        w21 w21Var2 = this.bulletin;
        if (w21Var2 != null) {
            w21Var2.b();
            this.bulletin = null;
        }
        ef7.s1(this.currentAccount).n0(true);
        this.bulletinFactory.c(xd6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(w21 w21Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        w21 w21Var2 = this.bulletin;
        if (w21Var2 == null || w21Var2 != w21Var) {
            return;
        }
        w21Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
        w21Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(w21 w21Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        w21 w21Var2 = this.bulletin;
        if (w21Var2 == null || w21Var2 != w21Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            hl.r(runnable);
            return;
        }
        hl.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            w21 w21Var3 = this.bulletin;
            if (w21Var3 != null) {
                w21Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            hl.e3(runnable, j2);
            return;
        }
        w21 w21Var4 = this.bulletin;
        w21Var4.j = (int) j3;
        w21Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(w21 w21Var, boolean[] zArr) {
        w21 w21Var2 = this.bulletin;
        if (w21Var2 == null || w21Var2 != w21Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        jw5 jw5Var = this.currentMenu;
        if (jw5Var != null) {
            jw5Var.v();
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
    public void lambda$show$7(jw5 jw5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        jw5Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        n01.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, ef7.s1(this.currentAccount).l4.J2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        hl.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        hl.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(io8 io8Var) {
        if (io8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (wec.h(this.currentAccount).p() && ef7.s1(this.currentAccount).J2()) {
            return;
        }
        this.loading = true;
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = ef7.s1(this.currentAccount).j1(this.dialogId);
        tL_messages_getSponsoredMessages.flags |= 1;
        tL_messages_getSponsoredMessages.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new pt9(this, (byte) 23));
    }

    public static VideoAds make(int i, long j, int i2, e31 e31Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, e31Var, videoAdsCache);
    }

    private void schedule() {
        hl.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        hl.e3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        w21 w21Var = this.bulletin;
        if (w21Var != null) {
            w21Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        trb trbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, trbVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // a21
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, a21, qrb
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        xpa xpaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = xrb.Fi;
        xpaVar.i(new AdOptionsDrawable(X2, xrb.v0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, mp5.b(tL_sponsoredMessage.media.document), mp5.c(zc4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = zc4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, mp5.i(x, tL_sponsoredMessage.media.photo), mp5.i(zc4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = zc4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, mp5.i(x2, tL_sponsoredMessage.photo), mp5.i(zc4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(xrb.v0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        byte b = 12;
        adLayout.buttonView.setOnClickListener(new anb(this, closeDrawable, b));
        final w21 b2 = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b2;
        b2.v = false;
        b2.i(false);
        final twb twbVar = new twb((Object) this, (Object) b2, (Object) tL_sponsoredMessage, (byte) 11);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        ngc ngcVar = new ngc() { // from class: dic
            @Override // ngc
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b2, zArr, closeDrawable, jArr2, twbVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        hl.e3(twbVar, tL_sponsoredMessage.min_display_duration * 1000);
        w21 w21Var2 = this.bulletin;
        w21Var2.s = false;
        w21Var2.w = new twb(this, b2, new boolean[1], b);
        adLayout.titleTextView.setRightDrawableOnClick(new b85(this, b2, tL_sponsoredMessage, X, trbVar, adLayout, ngcVar, (byte) 1));
        w21 w21Var3 = this.bulletin;
        anb anbVar = new anb(this, tL_sponsoredMessage, (byte) 13);
        a21 a21Var = w21Var3.e;
        if (a21Var != null) {
            a21Var.setOnClickListener(anbVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        io8 io8Var = this.premiumSheet;
        if (io8Var != null) {
            io8Var.dismiss();
            this.premiumSheet = null;
        }
        io8 io8Var2 = new io8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return hl.X(LaunchActivity.H1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e
            public Activity getParentActivity() {
                Activity X = hl.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.H1 : X;
            }
        }, 3, true);
        this.premiumSheet = io8Var2;
        io8Var2.n(new sac(this, io8Var2, (byte) 11));
        io8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        jw5 jw5Var = this.currentMenu;
        if (jw5Var != null && jw5Var.G()) {
            return true;
        }
        io8 io8Var = this.premiumSheet;
        return (io8Var == null || io8Var.J) ? false : true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
        tL_messages_clickSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        tL_messages_clickSponsoredMessage.media = false;
        tL_messages_clickSponsoredMessage.fullscreen = false;
        boolean z = g11.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = g11.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            hl.r(this.showRunnable);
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
        jw5 jw5Var = this.currentMenu;
        if (jw5Var != null) {
            jw5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        hl.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    public static class AdLayout extends r11 {
        public final ImageView buttonView;
        public final de0 imageView;
        private final LinearLayout linearLayout;
        public final v86 subtitleTextView;
        public final xpa titleTextView;

        public AdLayout(Context context, trb trbVar) {
            super(context, trbVar);
            setBackground(getThemedColor(xrb.wj));
            de0 de0Var = new de0(context);
            this.imageView = de0Var;
            de0Var.setRoundRadius(hl.M(48.0f));
            addView(de0Var, rwe.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = xrb.yj;
            getThemedColor(i);
            int i2 = xrb.xj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, rwe.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            xpa xpaVar = new xpa(context);
            this.titleTextView = xpaVar;
            xpaVar.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
            vsb.W(xpaVar, i, trbVar);
            xpaVar.setTextSize(14);
            xpaVar.setTypeface(hl.o());
            linearLayout.addView(xpaVar);
            v86 v86Var = new v86(context, null);
            this.subtitleTextView = v86Var;
            v86Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
            vsb.X(v86Var, i, trbVar);
            vsb.G(v86Var, i2, trbVar);
            v86Var.setTypeface(Typeface.SANS_SERIF);
            v86Var.setTextSize(1, 13.0f);
            linearLayout.addView(v86Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = xrb.Fi;
            hf0 f0 = xrb.f0(xrb.p1(0.15f, getThemedColor(i3)), 7, -1);
            rsb K = vsb.K(0.15f, i3);
            imageView.setBackground(f0);
            vsb.j(imageView, f0, null, K, trbVar);
            addView(imageView, rwe.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // a21
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(rwe.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // a21
        public void onShow() {
            super.onShow();
        }

        @Override // a21, qrb
        public void addColorKeys(HashSet hashSet) {
        }
    }

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    /* loaded from: classes3.dex */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final mob text = new mob(xd6.M0(2131744907, null), 11.0f, hl.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = b00.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = hl.P;
            rectF.set(getBounds());
            rectF.left += hl.M(4.0f);
            this.backgroundPaint.setColor(xrb.p1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + hl.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - hl.M(12.99f), getBounds().centerY() - hl.M(5.665f), getBounds().right - hl.M(1.66f), hl.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return hl.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + hl.M(4.0f) + hl.M(18.0f));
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
}
