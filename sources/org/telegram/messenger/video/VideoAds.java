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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private e41 bulletin;
    private m41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private v06 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private ut8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new qoc(this, 1);

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final gn showCrossAnimated;
        private final gn showTimerAnimated;
        private final long startTime;
        private final io timer;
        private final gn timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            io ioVar = new io(false, true, true);
            this.timer = ioVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = uv7.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            ioVar.setCallback(view);
            ioVar.b = 17;
            ioVar.w(bm.M(12.0f));
            ioVar.x(bm.q1("fonts/num.otf"));
            ioVar.N = bm.q.x;
            ioVar.u(-1);
            f73 f73Var = f73.h;
            this.showCrossAnimated = new gn(view, 0L, 420L, f73Var);
            this.showTimerAnimated = new gn(view, 0L, 420L, f73Var);
            this.timerScaleAnimated = new gn(view, 0L, 420L, f73Var);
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
            io ioVar = this.timer;
            ioVar.C = (int) (this.alpha * d);
            ioVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(bm.M(2.0f));
            RectF rectF = bm.P;
            rectF.set(centerX - bm.M(9.0f), centerY - bm.M(9.0f), bm.M(9.0f) + centerX, bm.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float d2 = this.showCrossAnimated.d((1.0f - f) * 360.0f > 75.0f);
            float U1 = bm.U1(centerX, bm.M(8.0f) + centerX, d);
            float U12 = bm.U1(centerY, centerY - bm.M(8.0f), d);
            float U13 = bm.U1(0.35f, 1.0f, d2) * bm.X1(d, bm.M(5.0f), bm.M(3.0f));
            this.paint.setAlpha((int) (this.alpha * d2));
            float f2 = U1 - U13;
            float f3 = U12 - U13;
            float f4 = U1 + U13;
            float f5 = U13 + U12;
            canvas.drawLine(f2, f3, f4, f5, this.paint);
            canvas.drawLine(f2, f5, f4, f3, this.paint);
            if (d > 0.0f) {
                this.parentView.invalidate();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return bm.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return bm.M(24.0f);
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

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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

    private VideoAds(int i, long j, int i2, m41 m41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(m41Var);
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

    private void init(m41 m41Var) {
        this.bulletinFactory = m41Var;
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
                oj7.s1(this.currentAccount).k4(tL_messages_sponsoredMessages.users, false);
                oj7.s1(this.currentAccount).d4(tL_messages_sponsoredMessages.chats, false);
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
        bm.f3(new hlc(this, tLObject, (byte) 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(v06 v06Var) {
        if (!ilc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        v06Var.v();
        e41 e41Var = this.bulletin;
        if (e41Var != null) {
            e41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(ki6.M0(2131754481, null)).j();
        oj7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, v06 v06Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        m41 m41Var = this.bulletinFactory;
        r83 r83Var = new r83();
        qoc qocVar = new qoc(this, (byte) 0);
        Objects.requireNonNull(v06Var);
        uo1 uo1Var = new uo1(v06Var, (byte) 8);
        int i2 = rk9.r1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new o75(context, r83Var, j, bArr, uo1Var, m41Var, qocVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(v06 v06Var) {
        if (!ilc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        v06Var.v();
        e41 e41Var = this.bulletin;
        if (e41Var != null) {
            e41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(ki6.M0(2131754481, null)).j();
        oj7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(cnc cncVar) {
        cncVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + oj7.s1(r21.currentAccount).P2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(e41 e41Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, cyb cybVar, AdLayout adLayout, cnc cncVar, View view) {
        ViewGroup viewGroup;
        r83 r83Var;
        Context context2;
        int i;
        e41 e41Var2 = this.bulletin;
        if (e41Var2 == null || e41Var2 != e41Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) e41Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        r83 r83Var2 = new r83();
        final v06 v06Var = new v06(viewGroup, r83Var2, this.bulletin.e, true, false, false);
        v06Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v06Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        v06Var.P = true;
        v06Var.s = (short) 0;
        v06Var.t = false;
        v06Var.Q = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            r83Var = r83Var2;
            if (!ilc.h(this.currentAccount).p() && !oj7.s1(this.currentAccount).N3() && !tL_sponsoredMessage.can_report) {
                final byte b = 1;
                v06Var.b(R.drawable.msg_block2, ki6.M0(2131749044, null), new Runnable(this) { // from class: poc
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        v06 v06Var2 = v06Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$15(v06Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(v06Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                v06Var.b(R.drawable.msg_info, ki6.M0(2131754939, null), new hlc(context2, r83Var, (byte) 7), false);
                String M0 = ki6.M0(2131745874, null);
                d2b d2bVar = new d2b((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) v06Var, (byte) 24);
                v06Var = v06Var;
                v06Var.b(R.drawable.msg_block2, M0, d2bVar, false);
                if (!oj7.s1(this.currentAccount).N3()) {
                    v06Var.k();
                    final byte b2 = 0;
                    v06Var.b(R.drawable.msg_cancel, ki6.M0(2131745962, null), new Runnable(this) { // from class: poc
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            v06 v06Var2 = v06Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$15(v06Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(v06Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (v06Var.A() <= 0) {
                this.currentMenu = v06Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                cncVar.a(Boolean.TRUE);
                v06Var.p = new hlc(this, cncVar, (byte) 6);
                v06Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        v06 M = v06Var.M();
        r83Var = r83Var2;
        c8 c8Var = new c8(0, r83Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(ki6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(ki6.a0 ? 0 : bm.M(40.0f), 0, ki6.a0 ? bm.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new qo1(v06Var, (byte) 3));
        M.r(c8Var, l3f.o(-1, -2));
        M.r(new l8(context2, r83Var), l3f.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(bm.K0(str2, false), oj7.s1(this.currentAccount).P2)) {
            TextView textView = new TextView(context2);
            izb.X(textView, gyb.Rc, r83Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
            textView.setMaxWidth(bm.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(v11.x(parse, null, null, v11.a(parse.getHost()), null));
            int i2 = gyb.C5;
            zv9 V = gyb.V(gyb.u0(i2, r83Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            ezb M2 = izb.M(i2);
            textView.setBackground(V);
            izb.j(textView, V, null, M2, r83Var);
            textView.setOnClickListener(new wg((Object) this, (Object) v06Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 18));
            textView.setOnLongClickListener(new yt(tL_sponsoredMessage, (byte) 19));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            izb.X(textView2, gyb.y8, r83Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
            textView2.setMaxWidth(bm.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = gyb.C5;
            zv9 V2 = gyb.V(gyb.u0(i3, r83Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            ezb M3 = izb.M(i3);
            textView2.setBackground(V2);
            izb.j(textView2, V2, null, M3, r83Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: soc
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
            izb.X(textView3, gyb.y8, r83Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
            textView3.setMaxWidth(bm.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = gyb.C5;
            zv9 V3 = gyb.V(gyb.u0(i4, cybVar), 0, 6);
            ezb M4 = izb.M(i4);
            textView3.setBackground(V3);
            izb.j(textView3, V3, null, M4, cybVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: soc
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
                izb.h(gyb.X6, r83Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = l3f.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, l3f.o(i, -2));
        }
        v06Var.b(R.drawable.msg_channel, ki6.M0(2131744808, null), new j20(v06Var, M, (byte) 13), false);
        if (!ilc.h(this.currentAccount).p()) {
            final byte b5 = 1;
            v06Var.b(R.drawable.msg_block2, ki6.M0(2131749044, null), new Runnable(this) { // from class: poc
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    v06 v06Var2 = v06Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$15(v06Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(v06Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (v06Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        v11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, oj7.s1(ilc.t0).n4.J2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            e41 e41Var = this.bulletin;
            if (e41Var != null) {
                e41Var.b();
                return;
            }
            return;
        }
        if (!ilc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        e41 e41Var2 = this.bulletin;
        if (e41Var2 != null) {
            e41Var2.b();
            this.bulletin = null;
        }
        oj7.s1(this.currentAccount).n0(true);
        this.bulletinFactory.c(ki6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(e41 e41Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        e41 e41Var2 = this.bulletin;
        if (e41Var2 == null || e41Var2 != e41Var) {
            return;
        }
        e41Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
        e41Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(e41 e41Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        e41 e41Var2 = this.bulletin;
        if (e41Var2 == null || e41Var2 != e41Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            bm.r(runnable);
            return;
        }
        bm.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            e41 e41Var3 = this.bulletin;
            if (e41Var3 != null) {
                e41Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            bm.g3(runnable, j2);
            return;
        }
        e41 e41Var4 = this.bulletin;
        e41Var4.j = (int) j3;
        e41Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(e41 e41Var, boolean[] zArr) {
        e41 e41Var2 = this.bulletin;
        if (e41Var2 == null || e41Var2 != e41Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        v06 v06Var = this.currentMenu;
        if (v06Var != null) {
            v06Var.v();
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
    public void lambda$show$7(v06 v06Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        v06Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        v11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, oj7.s1(this.currentAccount).n4.J2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(ut8 ut8Var) {
        if (ut8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (ilc.h(this.currentAccount).p() && oj7.s1(this.currentAccount).J2()) {
            return;
        }
        this.loading = true;
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = oj7.s1(this.currentAccount).j1(this.dialogId);
        tL_messages_getSponsoredMessages.flags |= 1;
        tL_messages_getSponsoredMessages.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new xv9(this, (byte) 24));
    }

    public static VideoAds make(int i, long j, int i2, m41 m41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, m41Var, videoAdsCache);
    }

    private void schedule() {
        bm.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        bm.g3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        e41 e41Var = this.bulletin;
        if (e41Var != null) {
            e41Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        cyb cybVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, cybVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // i31
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, i31, zxb
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        yva yvaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = gyb.xi;
        yvaVar.i(new AdOptionsDrawable(X2, gyb.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, vt5.b(tL_sponsoredMessage.media.document), vt5.c(xf4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = xf4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, vt5.i(x, tL_sponsoredMessage.media.photo), vt5.i(xf4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = xf4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, vt5.i(x2, tL_sponsoredMessage.photo), vt5.i(xf4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(gyb.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new msb(this, closeDrawable, (byte) 14));
        final e41 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final jub jubVar = new jub(this, b, tL_sponsoredMessage, (byte) 16);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        cnc cncVar = new cnc() { // from class: roc
            @Override // cnc
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, jubVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        bm.g3(jubVar, tL_sponsoredMessage.min_display_duration * 1000);
        e41 e41Var2 = this.bulletin;
        e41Var2.s = false;
        e41Var2.w = new jub(this, b, new boolean[1], (byte) 17);
        adLayout.titleTextView.setRightDrawableOnClick(new pc5(this, b, tL_sponsoredMessage, X, cybVar, adLayout, cncVar, (byte) 1));
        e41 e41Var3 = this.bulletin;
        msb msbVar = new msb(this, tL_sponsoredMessage, (byte) 15);
        i31 i31Var = e41Var3.e;
        if (i31Var != null) {
            i31Var.setOnClickListener(msbVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        ut8 ut8Var = this.premiumSheet;
        if (ut8Var != null) {
            ut8Var.dismiss();
            this.premiumSheet = null;
        }
        ut8 ut8Var2 = new ut8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return bm.X(LaunchActivity.I1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e, kx5
            public Activity getParentActivity() {
                Activity X = bm.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.I1 : X;
            }
        }, 3, true);
        this.premiumSheet = ut8Var2;
        ut8Var2.n(new hlc(this, ut8Var2, (byte) 4));
        ut8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        v06 v06Var = this.currentMenu;
        if (v06Var != null && v06Var.G()) {
            return true;
        }
        ut8 ut8Var = this.premiumSheet;
        return (ut8Var == null || ut8Var.I) ? false : true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
        tL_messages_clickSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        tL_messages_clickSponsoredMessage.media = false;
        tL_messages_clickSponsoredMessage.fullscreen = false;
        boolean z = o21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = o21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            bm.r(this.showRunnable);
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
        v06 v06Var = this.currentMenu;
        if (v06Var != null) {
            v06Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        bm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
    public static class AdLayout extends z21 {
        public final ImageView buttonView;
        public final mf0 imageView;
        private final LinearLayout linearLayout;
        public final id6 subtitleTextView;
        public final yva titleTextView;

        public AdLayout(Context context, cyb cybVar) {
            super(context, cybVar);
            setBackground(getThemedColor(gyb.oj));
            mf0 mf0Var = new mf0(context);
            this.imageView = mf0Var;
            mf0Var.setRoundRadius(bm.M(48.0f));
            addView(mf0Var, l3f.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = gyb.qj;
            getThemedColor(i);
            int i2 = gyb.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, l3f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            yva yvaVar = new yva(context);
            this.titleTextView = yvaVar;
            yvaVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            izb.W(yvaVar, i, cybVar);
            yvaVar.setTextSize(14);
            yvaVar.setTypeface(bm.o());
            linearLayout.addView(yvaVar);
            id6 id6Var = new id6(context, null);
            this.subtitleTextView = id6Var;
            id6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            izb.X(id6Var, i, cybVar);
            izb.G(id6Var, i2, cybVar);
            id6Var.setTypeface(Typeface.SANS_SERIF);
            id6Var.setTextSize(1, 13.0f);
            linearLayout.addView(id6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = gyb.xi;
            zv9 c0 = gyb.c0(gyb.p1(0.15f, getThemedColor(i3)), 7, -1);
            ezb K = izb.K(0.15f, i3);
            imageView.setBackground(c0);
            izb.j(imageView, c0, null, K, cybVar);
            addView(imageView, l3f.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // i31
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(l3f.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // i31
        public void onShow() {
            super.onShow();
        }

        @Override // i31, zxb
        public void addColorKeys(HashSet hashSet) {
        }
    }

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final xub text = new xub(ki6.M0(2131744818, null), 11.0f, bm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = o40.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = bm.P;
            rectF.set(getBounds());
            rectF.left += bm.M(4.0f);
            this.backgroundPaint.setColor(gyb.p1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + bm.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - bm.M(12.99f), getBounds().centerY() - bm.M(5.665f), getBounds().right - bm.M(1.66f), bm.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return bm.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + bm.M(4.0f) + bm.M(18.0f));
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
