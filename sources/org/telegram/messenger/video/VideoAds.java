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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private z31 bulletin;
    private h41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private sy5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private tr8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new amc(this, 1);

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final zm showCrossAnimated;
        private final zm showTimerAnimated;
        private final long startTime;
        private final zn timer;
        private final zm timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            zn znVar = new zn(false, true, true);
            this.timer = znVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = yt7.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            znVar.setCallback(view);
            znVar.b = 17;
            znVar.w(ul.M(12.0f));
            znVar.x(ul.p1("fonts/num.otf"));
            znVar.N = ul.q.x;
            znVar.u(-1);
            n63 n63Var = n63.h;
            this.showCrossAnimated = new zm(view, 0L, 420L, n63Var);
            this.showTimerAnimated = new zm(view, 0L, 420L, n63Var);
            this.timerScaleAnimated = new zm(view, 0L, 420L, n63Var);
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
            zn znVar = this.timer;
            znVar.C = (int) (this.alpha * d);
            znVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(ul.M(2.0f));
            RectF rectF = ul.P;
            rectF.set(centerX - ul.M(9.0f), centerY - ul.M(9.0f), ul.M(9.0f) + centerX, ul.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float d2 = this.showCrossAnimated.d((1.0f - f) * 360.0f > 75.0f);
            float T1 = ul.T1(centerX, ul.M(8.0f) + centerX, d);
            float T12 = ul.T1(centerY, centerY - ul.M(8.0f), d);
            float T13 = ul.T1(0.35f, 1.0f, d2) * ul.W1(d, ul.M(5.0f), ul.M(3.0f));
            this.paint.setAlpha((int) (this.alpha * d2));
            float f2 = T1 - T13;
            float f3 = T12 - T13;
            float f4 = T1 + T13;
            float f5 = T13 + T12;
            canvas.drawLine(f2, f3, f4, f5, this.paint);
            canvas.drawLine(f2, f5, f4, f3, this.paint);
            if (d > 0.0f) {
                this.parentView.invalidate();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return ul.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return ul.M(24.0f);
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

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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

    private VideoAds(int i, long j, int i2, h41 h41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(h41Var);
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

    private void init(h41 h41Var) {
        this.bulletinFactory = h41Var;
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
                qh7.s1(this.currentAccount).k4(tL_messages_sponsoredMessages.users, false);
                qh7.s1(this.currentAccount).d4(tL_messages_sponsoredMessages.chats, false);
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
        ul.e3(new x0c((Object) this, (Object) tLObject, (byte) 24));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        ul.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(sy5 sy5Var) {
        if (!uic.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        sy5Var.v();
        z31 z31Var = this.bulletin;
        if (z31Var != null) {
            z31Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(fg6.M0(2131754481, null)).j();
        qh7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, sy5 sy5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        h41 h41Var = this.bulletinFactory;
        a83 a83Var = new a83();
        amc amcVar = new amc(this, (byte) 0);
        Objects.requireNonNull(sy5Var);
        uo1 uo1Var = new uo1(sy5Var, (byte) 12);
        int i2 = oi9.r1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new p55(context, a83Var, j, bArr, uo1Var, h41Var, amcVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(sy5 sy5Var) {
        if (!uic.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        sy5Var.v();
        z31 z31Var = this.bulletin;
        if (z31Var != null) {
            z31Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(fg6.M0(2131754481, null)).j();
        qh7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(mkc mkcVar) {
        mkcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + qh7.s1(r21.currentAccount).P2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(z31 z31Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, nvb nvbVar, AdLayout adLayout, mkc mkcVar, View view) {
        ViewGroup viewGroup;
        a83 a83Var;
        Context context2;
        int i;
        z31 z31Var2 = this.bulletin;
        if (z31Var2 == null || z31Var2 != z31Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) z31Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        a83 a83Var2 = new a83();
        final sy5 sy5Var = new sy5(viewGroup, a83Var2, this.bulletin.e, true, false, false);
        sy5Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = sy5Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        sy5Var.P = true;
        sy5Var.s = (short) 0;
        sy5Var.t = false;
        sy5Var.Q = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            a83Var = a83Var2;
            if (!uic.h(this.currentAccount).p() && !qh7.s1(this.currentAccount).N3() && !tL_sponsoredMessage.can_report) {
                final byte b = 1;
                sy5Var.b(R.drawable.msg_block2, fg6.M0(2131749070, null), new Runnable(this) { // from class: zlc
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        sy5 sy5Var2 = sy5Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$15(sy5Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(sy5Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                sy5Var.b(R.drawable.msg_info, fg6.M0(2131754939, null), new x0c((Object) context2, (Object) a83Var, (byte) 26), false);
                String M0 = fg6.M0(2131745907, null);
                zza zzaVar = new zza((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) sy5Var, (byte) 24);
                sy5Var = sy5Var;
                sy5Var.b(R.drawable.msg_block2, M0, zzaVar, false);
                if (!qh7.s1(this.currentAccount).N3()) {
                    sy5Var.k();
                    final byte b2 = 0;
                    sy5Var.b(R.drawable.msg_cancel, fg6.M0(2131745995, null), new Runnable(this) { // from class: zlc
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            sy5 sy5Var2 = sy5Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$15(sy5Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(sy5Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (sy5Var.A() <= 0) {
                this.currentMenu = sy5Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                mkcVar.a(Boolean.TRUE);
                sy5Var.p = new x0c((Object) this, (Object) mkcVar, (byte) 25);
                sy5Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        sy5 M = sy5Var.M();
        a83Var = a83Var2;
        c8 c8Var = new c8(0, a83Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(fg6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(fg6.a0 ? 0 : ul.M(40.0f), 0, fg6.a0 ? ul.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new po1(sy5Var, (byte) 3));
        M.r(c8Var, n0f.o(-1, -2));
        M.r(new l8(context2, a83Var), n0f.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(ul.K0(str2, false), qh7.s1(this.currentAccount).P2)) {
            TextView textView = new TextView(context2);
            qwb.X(textView, svb.Xc, a83Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(ul.M(18.0f), ul.M(10.0f), ul.M(18.0f), ul.M(10.0f));
            textView.setMaxWidth(ul.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(q11.x(parse, null, null, q11.a(parse.getHost()), null));
            int i2 = svb.I5;
            kg0 Y = svb.Y(svb.w0(i2, a83Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            mwb M2 = qwb.M(i2);
            textView.setBackground(Y);
            qwb.j(textView, Y, null, M2, a83Var);
            textView.setOnClickListener(new qg((Object) this, (Object) sy5Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 18));
            textView.setOnLongClickListener(new rt(tL_sponsoredMessage, (byte) 19));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            qwb.X(textView2, svb.E8, a83Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(ul.M(18.0f), ul.M(10.0f), ul.M(18.0f), ul.M(10.0f));
            textView2.setMaxWidth(ul.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = svb.I5;
            kg0 Y2 = svb.Y(svb.w0(i3, a83Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            mwb M3 = qwb.M(i3);
            textView2.setBackground(Y2);
            qwb.j(textView2, Y2, null, M3, a83Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: cmc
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
            qwb.X(textView3, svb.E8, a83Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(ul.M(18.0f), ul.M(10.0f), ul.M(18.0f), ul.M(10.0f));
            textView3.setMaxWidth(ul.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = svb.I5;
            kg0 Y3 = svb.Y(svb.w0(i4, nvbVar), 0, 6);
            mwb M4 = qwb.M(i4);
            textView3.setBackground(Y3);
            qwb.j(textView3, Y3, null, M4, nvbVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: cmc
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
                qwb.h(svb.d7, a83Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = n0f.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, n0f.o(i, -2));
        }
        sy5Var.b(R.drawable.msg_channel, fg6.M0(2131744847, null), new f20(sy5Var, M, (byte) 13), false);
        if (!uic.h(this.currentAccount).p()) {
            final byte b5 = 1;
            sy5Var.b(R.drawable.msg_block2, fg6.M0(2131749070, null), new Runnable(this) { // from class: zlc
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    sy5 sy5Var2 = sy5Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$15(sy5Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(sy5Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (sy5Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        q11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, qh7.s1(uic.t0).n4.L2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            z31 z31Var = this.bulletin;
            if (z31Var != null) {
                z31Var.b();
                return;
            }
            return;
        }
        if (!uic.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        z31 z31Var2 = this.bulletin;
        if (z31Var2 != null) {
            z31Var2.b();
            this.bulletin = null;
        }
        qh7.s1(this.currentAccount).n0(true);
        this.bulletinFactory.c(fg6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(z31 z31Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        z31 z31Var2 = this.bulletin;
        if (z31Var2 == null || z31Var2 != z31Var) {
            return;
        }
        z31Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
        z31Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(z31 z31Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        z31 z31Var2 = this.bulletin;
        if (z31Var2 == null || z31Var2 != z31Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            ul.r(runnable);
            return;
        }
        ul.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            z31 z31Var3 = this.bulletin;
            if (z31Var3 != null) {
                z31Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            ul.f3(runnable, j2);
            return;
        }
        z31 z31Var4 = this.bulletin;
        z31Var4.j = (int) j3;
        z31Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(z31 z31Var, boolean[] zArr) {
        z31 z31Var2 = this.bulletin;
        if (z31Var2 == null || z31Var2 != z31Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        sy5 sy5Var = this.currentMenu;
        if (sy5Var != null) {
            sy5Var.v();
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
    public void lambda$show$7(sy5 sy5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        sy5Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        q11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, qh7.s1(this.currentAccount).n4.L2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        ul.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        ul.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(tr8 tr8Var) {
        if (tr8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (uic.h(this.currentAccount).p() && qh7.s1(this.currentAccount).J2()) {
            return;
        }
        this.loading = true;
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = qh7.s1(this.currentAccount).j1(this.dialogId);
        tL_messages_getSponsoredMessages.flags |= 1;
        tL_messages_getSponsoredMessages.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new yt9(this, (byte) 24));
    }

    public static VideoAds make(int i, long j, int i2, h41 h41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, h41Var, videoAdsCache);
    }

    private void schedule() {
        ul.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        ul.f3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        z31 z31Var = this.bulletin;
        if (z31Var != null) {
            z31Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        nvb nvbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, nvbVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // d31
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, d31, kvb
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        tta ttaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = svb.Di;
        ttaVar.i(new AdOptionsDrawable(X2, svb.w0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, sr5.b(tL_sponsoredMessage.media.document), sr5.c(df4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = df4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, sr5.i(x, tL_sponsoredMessage.media.photo), sr5.i(df4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = df4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, sr5.i(x2, tL_sponsoredMessage.photo), sr5.i(df4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(svb.w0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        byte b = 14;
        adLayout.buttonView.setOnClickListener(new vpb(this, closeDrawable, b));
        final z31 b2 = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b2;
        b2.v = false;
        b2.i(false);
        final oyb oybVar = new oyb((Object) this, (Object) b2, (Object) tL_sponsoredMessage, (byte) 13);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        mkc mkcVar = new mkc() { // from class: bmc
            @Override // mkc
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b2, zArr, closeDrawable, jArr2, oybVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        ul.f3(oybVar, tL_sponsoredMessage.min_display_duration * 1000);
        z31 z31Var2 = this.bulletin;
        z31Var2.s = false;
        z31Var2.w = new oyb(this, b2, new boolean[1], b);
        adLayout.titleTextView.setRightDrawableOnClick(new ia5(this, b2, tL_sponsoredMessage, X, nvbVar, adLayout, mkcVar, (byte) 1));
        z31 z31Var3 = this.bulletin;
        vpb vpbVar = new vpb(this, tL_sponsoredMessage, (byte) 15);
        d31 d31Var = z31Var3.e;
        if (d31Var != null) {
            d31Var.setOnClickListener(vpbVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        tr8 tr8Var = this.premiumSheet;
        if (tr8Var != null) {
            tr8Var.dismiss();
            this.premiumSheet = null;
        }
        tr8 tr8Var2 = new tr8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return ul.X(LaunchActivity.H1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e, hv5
            public Activity getParentActivity() {
                Activity X = ul.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.H1 : X;
            }
        }, 3, true);
        this.premiumSheet = tr8Var2;
        tr8Var2.n(new x0c((Object) this, (Object) tr8Var2, (byte) 23));
        tr8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        sy5 sy5Var = this.currentMenu;
        if (sy5Var != null && sy5Var.G()) {
            return true;
        }
        tr8 tr8Var = this.premiumSheet;
        return (tr8Var == null || tr8Var.I) ? false : true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
        tL_messages_clickSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        tL_messages_clickSponsoredMessage.media = false;
        tL_messages_clickSponsoredMessage.fullscreen = false;
        boolean z = j21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = j21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            ul.r(this.showRunnable);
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
        sy5 sy5Var = this.currentMenu;
        if (sy5Var != null) {
            sy5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        ul.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final hsb text = new hsb(fg6.M0(2131744857, null), 11.0f, ul.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = f10.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = ul.P;
            rectF.set(getBounds());
            rectF.left += ul.M(4.0f);
            this.backgroundPaint.setColor(svb.r1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + ul.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - ul.M(12.99f), getBounds().centerY() - ul.M(5.665f), getBounds().right - ul.M(1.66f), ul.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return ul.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + ul.M(4.0f) + ul.M(18.0f));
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

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    /* loaded from: classes3.dex */
    public static class AdLayout extends u21 {
        public final ImageView buttonView;
        public final gf0 imageView;
        private final LinearLayout linearLayout;
        public final db6 subtitleTextView;
        public final tta titleTextView;

        public AdLayout(Context context, nvb nvbVar) {
            super(context, nvbVar);
            setBackground(getThemedColor(svb.uj));
            gf0 gf0Var = new gf0(context);
            this.imageView = gf0Var;
            gf0Var.setRoundRadius(ul.M(48.0f));
            addView(gf0Var, n0f.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = svb.wj;
            getThemedColor(i);
            int i2 = svb.vj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, n0f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            tta ttaVar = new tta(context);
            this.titleTextView = ttaVar;
            ttaVar.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            qwb.W(ttaVar, i, nvbVar);
            ttaVar.setTextSize(14);
            ttaVar.setTypeface(ul.o());
            linearLayout.addView(ttaVar);
            db6 db6Var = new db6(context, null);
            this.subtitleTextView = db6Var;
            db6Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            qwb.X(db6Var, i, nvbVar);
            qwb.G(db6Var, i2, nvbVar);
            db6Var.setTypeface(Typeface.SANS_SERIF);
            db6Var.setTextSize(1, 13.0f);
            linearLayout.addView(db6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = svb.Di;
            kg0 f0 = svb.f0(svb.r1(0.15f, getThemedColor(i3)), 7, -1);
            mwb K = qwb.K(0.15f, i3);
            imageView.setBackground(f0);
            qwb.j(imageView, f0, null, K, nvbVar);
            addView(imageView, n0f.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // d31
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(n0f.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // d31
        public void onShow() {
            super.onShow();
        }

        @Override // d31, kvb
        public void addColorKeys(HashSet hashSet) {
        }
    }
}
