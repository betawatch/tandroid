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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
    private uz5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private os8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new lmc(this, 1);

    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final fn showCrossAnimated;
        private final fn showTimerAnimated;
        private final long startTime;
        private final ho timer;
        private final fn timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            ho hoVar = new ho(false, true, true);
            this.timer = hoVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = ru7.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            hoVar.setCallback(view);
            hoVar.b = 17;
            hoVar.w(am.M(12.0f));
            hoVar.x(am.q1("fonts/num.otf"));
            hoVar.N = am.q.x;
            hoVar.u(-1);
            r63 r63Var = r63.h;
            this.showCrossAnimated = new fn(view, 0L, 420L, r63Var);
            this.showTimerAnimated = new fn(view, 0L, 420L, r63Var);
            this.timerScaleAnimated = new fn(view, 0L, 420L, r63Var);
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
            ho hoVar = this.timer;
            hoVar.C = (int) (this.alpha * d);
            hoVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(am.M(2.0f));
            RectF rectF = am.P;
            rectF.set(centerX - am.M(9.0f), centerY - am.M(9.0f), am.M(9.0f) + centerX, am.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float d2 = this.showCrossAnimated.d((1.0f - f) * 360.0f > 75.0f);
            float U1 = am.U1(centerX, am.M(8.0f) + centerX, d);
            float U12 = am.U1(centerY, centerY - am.M(8.0f), d);
            float U13 = am.U1(0.35f, 1.0f, d2) * am.X1(d, am.M(5.0f), am.M(3.0f));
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
            return am.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return am.M(24.0f);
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

    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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

    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                li7.s1(this.currentAccount).k4(tL_messages_sponsoredMessages.users, false);
                li7.s1(this.currentAccount).d4(tL_messages_sponsoredMessages.chats, false);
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
        am.f3(new hjc(this, tLObject, (byte) 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        am.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(uz5 uz5Var) {
        if (!djc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        uz5Var.v();
        e41 e41Var = this.bulletin;
        if (e41Var != null) {
            e41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(jh6.M0(2131754481, null)).j();
        li7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, uz5 uz5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        m41 m41Var = this.bulletinFactory;
        d83 d83Var = new d83();
        lmc lmcVar = new lmc(this, (byte) 0);
        Objects.requireNonNull(uz5Var);
        vo1 vo1Var = new vo1(uz5Var, (byte) 8);
        int i2 = kj9.r1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new t65(context, d83Var, j, bArr, vo1Var, m41Var, lmcVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(uz5 uz5Var) {
        if (!djc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        uz5Var.v();
        e41 e41Var = this.bulletin;
        if (e41Var != null) {
            e41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(jh6.M0(2131754481, null)).j();
        li7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(xkc xkcVar) {
        xkcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + li7.s1(r21.currentAccount).P2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(e41 e41Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, ewb ewbVar, AdLayout adLayout, xkc xkcVar, View view) {
        ViewGroup viewGroup;
        d83 d83Var;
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
        d83 d83Var2 = new d83();
        final uz5 uz5Var = new uz5(viewGroup, d83Var2, this.bulletin.e, true, false, false);
        uz5Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = uz5Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        uz5Var.P = true;
        uz5Var.s = (short) 0;
        uz5Var.t = false;
        uz5Var.Q = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            d83Var = d83Var2;
            if (!djc.h(this.currentAccount).p() && !li7.s1(this.currentAccount).N3() && !tL_sponsoredMessage.can_report) {
                final byte b = 1;
                uz5Var.b(R.drawable.msg_block2, jh6.M0(2131749053, null), new Runnable(this) { // from class: kmc
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        uz5 uz5Var2 = uz5Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$15(uz5Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(uz5Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                uz5Var.b(R.drawable.msg_info, jh6.M0(2131754939, null), new hjc(context2, d83Var, (byte) 6), false);
                String M0 = jh6.M0(2131745890, null);
                p0b p0bVar = new p0b((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) uz5Var, (byte) 23);
                uz5Var = uz5Var;
                uz5Var.b(R.drawable.msg_block2, M0, p0bVar, false);
                if (!li7.s1(this.currentAccount).N3()) {
                    uz5Var.k();
                    final byte b2 = 0;
                    uz5Var.b(R.drawable.msg_cancel, jh6.M0(2131745978, null), new Runnable(this) { // from class: kmc
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            uz5 uz5Var2 = uz5Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$15(uz5Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(uz5Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (uz5Var.A() <= 0) {
                this.currentMenu = uz5Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                xkcVar.a(Boolean.TRUE);
                uz5Var.p = new hjc(this, xkcVar, (byte) 5);
                uz5Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        uz5 M = uz5Var.M();
        d83Var = d83Var2;
        c8 c8Var = new c8(0, d83Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(jh6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(jh6.a0 ? 0 : am.M(40.0f), 0, jh6.a0 ? am.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new ro1(uz5Var, (byte) 3));
        M.r(c8Var, b1f.o(-1, -2));
        M.r(new l8(context2, d83Var), b1f.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(am.K0(str2, false), li7.s1(this.currentAccount).P2)) {
            TextView textView = new TextView(context2);
            hxb.X(textView, jwb.Xc, d83Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(am.M(18.0f), am.M(10.0f), am.M(18.0f), am.M(10.0f));
            textView.setMaxWidth(am.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(v11.x(parse, null, null, v11.a(parse.getHost()), null));
            int i2 = jwb.I5;
            pg0 Y = jwb.Y(jwb.w0(i2, d83Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            dxb M2 = hxb.M(i2);
            textView.setBackground(Y);
            hxb.j(textView, Y, null, M2, d83Var);
            textView.setOnClickListener(new vg((Object) this, (Object) uz5Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 18));
            textView.setOnLongClickListener(new xt(tL_sponsoredMessage, (byte) 19));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            hxb.X(textView2, jwb.E8, d83Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(am.M(18.0f), am.M(10.0f), am.M(18.0f), am.M(10.0f));
            textView2.setMaxWidth(am.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = jwb.I5;
            pg0 Y2 = jwb.Y(jwb.w0(i3, d83Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            dxb M3 = hxb.M(i3);
            textView2.setBackground(Y2);
            hxb.j(textView2, Y2, null, M3, d83Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: nmc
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
            hxb.X(textView3, jwb.E8, d83Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(am.M(18.0f), am.M(10.0f), am.M(18.0f), am.M(10.0f));
            textView3.setMaxWidth(am.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = jwb.I5;
            pg0 Y3 = jwb.Y(jwb.w0(i4, ewbVar), 0, 6);
            dxb M4 = hxb.M(i4);
            textView3.setBackground(Y3);
            hxb.j(textView3, Y3, null, M4, ewbVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: nmc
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
                hxb.h(jwb.d7, d83Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = b1f.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, b1f.o(i, -2));
        }
        uz5Var.b(R.drawable.msg_channel, jh6.M0(2131744824, null), new j20(uz5Var, M, (byte) 13), false);
        if (!djc.h(this.currentAccount).p()) {
            final byte b5 = 1;
            uz5Var.b(R.drawable.msg_block2, jh6.M0(2131749053, null), new Runnable(this) { // from class: kmc
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    uz5 uz5Var2 = uz5Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$15(uz5Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(uz5Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (uz5Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        v11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, li7.s1(djc.t0).n4.K2.f, false, false);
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
        if (!djc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        e41 e41Var2 = this.bulletin;
        if (e41Var2 != null) {
            e41Var2.b();
            this.bulletin = null;
        }
        li7.s1(this.currentAccount).n0(true);
        this.bulletinFactory.c(jh6.M0(2131754481, null)).j();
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
            am.r(runnable);
            return;
        }
        am.r(runnable);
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
            am.g3(runnable, j2);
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
        uz5 uz5Var = this.currentMenu;
        if (uz5Var != null) {
            uz5Var.v();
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
    public void lambda$show$7(uz5 uz5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        uz5Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        v11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, li7.s1(this.currentAccount).n4.K2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        am.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        am.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(os8 os8Var) {
        if (os8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (djc.h(this.currentAccount).p() && li7.s1(this.currentAccount).J2()) {
            return;
        }
        this.loading = true;
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = li7.s1(this.currentAccount).j1(this.dialogId);
        tL_messages_getSponsoredMessages.flags |= 1;
        tL_messages_getSponsoredMessages.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new lu9(this, (byte) 24));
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
        am.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        am.g3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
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
        ewb ewbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, ewbVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // i31
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, i31, bwb
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        kua kuaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = jwb.Di;
        kuaVar.i(new AdOptionsDrawable(X2, jwb.w0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, vs5.b(tL_sponsoredMessage.media.document), vs5.c(gf4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = gf4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, vs5.i(x, tL_sponsoredMessage.media.photo), vs5.i(gf4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = gf4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, vs5.i(x2, tL_sponsoredMessage.photo), vs5.i(gf4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(jwb.w0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        byte b = 15;
        adLayout.buttonView.setOnClickListener(new tib(this, closeDrawable, b));
        final e41 b2 = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b2;
        b2.v = false;
        b2.i(false);
        final ezb ezbVar = new ezb(this, b2, tL_sponsoredMessage, (byte) 14);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        xkc xkcVar = new xkc() { // from class: mmc
            @Override // xkc
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b2, zArr, closeDrawable, jArr2, ezbVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        am.g3(ezbVar, tL_sponsoredMessage.min_display_duration * 1000);
        e41 e41Var2 = this.bulletin;
        e41Var2.s = false;
        e41Var2.w = new ezb(this, b2, new boolean[1], b);
        adLayout.titleTextView.setRightDrawableOnClick(new nb5(this, b2, tL_sponsoredMessage, X, ewbVar, adLayout, xkcVar, (byte) 1));
        e41 e41Var3 = this.bulletin;
        tib tibVar = new tib(this, tL_sponsoredMessage, (byte) 16);
        i31 i31Var = e41Var3.e;
        if (i31Var != null) {
            i31Var.setOnClickListener(tibVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        os8 os8Var = this.premiumSheet;
        if (os8Var != null) {
            os8Var.dismiss();
            this.premiumSheet = null;
        }
        os8 os8Var2 = new os8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return am.X(LaunchActivity.I1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e, jw5
            public Activity getParentActivity() {
                Activity X = am.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.I1 : X;
            }
        }, 3, true);
        this.premiumSheet = os8Var2;
        os8Var2.n(new hjc(this, os8Var2, (byte) 3));
        os8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        uz5 uz5Var = this.currentMenu;
        if (uz5Var != null && uz5Var.G()) {
            return true;
        }
        os8 os8Var = this.premiumSheet;
        return (os8Var == null || os8Var.I) ? false : true;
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
            am.r(this.showRunnable);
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
        uz5 uz5Var = this.currentMenu;
        if (uz5Var != null) {
            uz5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        am.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final ysb text = new ysb(jh6.M0(2131744834, null), 11.0f, am.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = j10.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = am.P;
            rectF.set(getBounds());
            rectF.left += am.M(4.0f);
            this.backgroundPaint.setColor(jwb.r1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + am.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - am.M(12.99f), getBounds().centerY() - am.M(5.665f), getBounds().right - am.M(1.66f), am.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return am.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + am.M(4.0f) + am.M(18.0f));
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

    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    /* loaded from: classes3.dex */
    public static class AdLayout extends z21 {
        public final ImageView buttonView;
        public final lf0 imageView;
        private final LinearLayout linearLayout;
        public final hc6 subtitleTextView;
        public final kua titleTextView;

        public AdLayout(Context context, ewb ewbVar) {
            super(context, ewbVar);
            setBackground(getThemedColor(jwb.uj));
            lf0 lf0Var = new lf0(context);
            this.imageView = lf0Var;
            lf0Var.setRoundRadius(am.M(48.0f));
            addView(lf0Var, b1f.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = jwb.wj;
            getThemedColor(i);
            int i2 = jwb.vj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, b1f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            kua kuaVar = new kua(context);
            this.titleTextView = kuaVar;
            kuaVar.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            hxb.W(kuaVar, i, ewbVar);
            kuaVar.setTextSize(14);
            kuaVar.setTypeface(am.o());
            linearLayout.addView(kuaVar);
            hc6 hc6Var = new hc6(context, null);
            this.subtitleTextView = hc6Var;
            hc6Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            hxb.X(hc6Var, i, ewbVar);
            hxb.G(hc6Var, i2, ewbVar);
            hc6Var.setTypeface(Typeface.SANS_SERIF);
            hc6Var.setTextSize(1, 13.0f);
            linearLayout.addView(hc6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = jwb.Di;
            pg0 f0 = jwb.f0(jwb.r1(0.15f, getThemedColor(i3)), 7, -1);
            dxb K = hxb.K(0.15f, i3);
            imageView.setBackground(f0);
            hxb.j(imageView, f0, null, K, ewbVar);
            addView(imageView, b1f.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // i31
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(b1f.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // i31
        public void onShow() {
            super.onShow();
        }

        @Override // i31, bwb
        public void addColorKeys(HashSet hashSet) {
        }
    }
}
