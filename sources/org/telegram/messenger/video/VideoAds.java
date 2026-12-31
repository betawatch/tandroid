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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private c41 bulletin;
    private j41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private wx5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private gq8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<cwc> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new plf(this, 1);

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final un showCrossAnimated;
        private final un showTimerAnimated;
        private final long startTime;
        private final wo timer;
        private final un timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            wo woVar = new wo(false, true, true);
            this.timer = woVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = ws7.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            woVar.setCallback(view);
            woVar.b = 17;
            woVar.w(pm.M(12.0f));
            woVar.x(pm.r1("fonts/num.otf"));
            woVar.N = pm.q.x;
            woVar.u(-1);
            t43 t43Var = t43.h;
            this.showCrossAnimated = new un(view, 0L, 420L, t43Var);
            this.showTimerAnimated = new un(view, 0L, 420L, t43Var);
            this.timerScaleAnimated = new un(view, 0L, 420L, t43Var);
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
            wo woVar = this.timer;
            woVar.C = (int) (this.alpha * e);
            woVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * e));
            this.paint.setStrokeWidth(pm.M(2.0f));
            RectF rectF = pm.P;
            rectF.set(centerX - pm.M(9.0f), centerY - pm.M(9.0f), pm.M(9.0f) + centerX, pm.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float e2 = this.showCrossAnimated.e((1.0f - f) * 360.0f > 75.0f);
            float V1 = pm.V1(centerX, pm.M(8.0f) + centerX, e);
            float V12 = pm.V1(centerY, centerY - pm.M(8.0f), e);
            float V13 = pm.V1(0.35f, 1.0f, e2) * pm.Y1(e, pm.M(5.0f), pm.M(3.0f));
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
            return pm.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return pm.M(24.0f);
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

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    private static class VideoAdsCache {
        final ArrayList<cwc> ads = new ArrayList<>();
        int betweenDelay;
        long loadTime;
        boolean loaded;
        final int msgId;
        int startDelay;

        public VideoAdsCache(int i) {
            this.msgId = i;
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    private VideoAds(int i, long j, int i2, j41 j41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(j41Var);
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

    private void init(j41 j41Var) {
        this.bulletinFactory = j41Var;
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
            if (tLObject instanceof apd) {
                apd apdVar = (apd) tLObject;
                gg7.w1(this.currentAccount).o4(apdVar.users, false);
                gg7.w1(this.currentAccount).h4(apdVar.chats, false);
                this.ads.addAll(apdVar.messages);
                this.start_delay = apdVar.start_delay;
                this.between_delay = apdVar.between_delay;
                this.cache.ads.clear();
                this.cache.ads.addAll(apdVar.messages);
                VideoAdsCache videoAdsCache = this.cache;
                videoAdsCache.startDelay = apdVar.start_delay;
                videoAdsCache.betweenDelay = apdVar.between_delay;
            }
            this.cache.loadTime = System.currentTimeMillis();
            this.cache.loaded = true;
            this.loaded = true;
            this.loading = false;
            schedule();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$1(TLObject tLObject, jxb jxbVar) {
        pm.h3(new nif(this, tLObject, (byte) 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(cwc cwcVar, View view) {
        pm.g(cwcVar.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(wx5 wx5Var) {
        if (!zhf.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        wx5Var.v();
        c41 c41Var = this.bulletin;
        if (c41Var != null) {
            c41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(rf6.M0(2131754481, null)).j();
        gg7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, cwc cwcVar, wx5 wx5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        j41 j41Var = this.bulletinFactory;
        i63 i63Var = new i63();
        plf plfVar = new plf(this, (byte) 0);
        Objects.requireNonNull(wx5Var);
        po1 po1Var = new po1(wx5Var, (byte) 9);
        int i2 = bg9.u1;
        if (context == null) {
            return;
        }
        zde zdeVar = new zde();
        byte[] bArr = cwcVar.random_id;
        zdeVar.random_id = bArr;
        zdeVar.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(zdeVar, new j65(context, i63Var, j, bArr, po1Var, j41Var, plfVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(wx5 wx5Var) {
        if (!zhf.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        wx5Var.v();
        c41 c41Var = this.bulletin;
        if (c41Var != null) {
            c41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(rf6.M0(2131754481, null)).j();
        gg7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(yjf yjfVar) {
        yjfVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + gg7.w1(r21.currentAccount).S2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(c41 c41Var, final cwc cwcVar, Context context, wue wueVar, AdLayout adLayout, yjf yjfVar, View view) {
        ViewGroup viewGroup;
        i63 i63Var;
        Context context2;
        int i;
        c41 c41Var2 = this.bulletin;
        if (c41Var2 == null || c41Var2 != c41Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) c41Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        i63 i63Var2 = new i63();
        final wx5 wx5Var = new wx5(viewGroup, i63Var2, this.bulletin.e, true, false, false);
        wx5Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = wx5Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        wx5Var.P = true;
        wx5Var.s = (short) 0;
        wx5Var.t = false;
        wx5Var.Q = false;
        if (cwcVar.sponsor_info == null && cwcVar.additional_info == null) {
            String str = cwcVar.url;
            if (str != null) {
            }
            context2 = context;
            i63Var = i63Var2;
            if (!zhf.h(this.currentAccount).p() && !gg7.w1(this.currentAccount).R3() && !cwcVar.can_report) {
                final byte b = 0;
                wx5Var.b(R.drawable.msg_block2, rf6.M0(2131748965, null), new Runnable(this) { // from class: olf
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        wx5 wx5Var2 = wx5Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$12(wx5Var2);
                                break;
                            default:
                                videoAds.lambda$show$15(wx5Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (cwcVar.can_report) {
                wx5Var.b(R.drawable.msg_info, rf6.M0(2131754939, null), new nif(context2, i63Var, (byte) 11), false);
                String M0 = rf6.M0(2131745763, null);
                cva cvaVar = new cva((Object) this, (Object) context2, (Object) cwcVar, (Object) wx5Var, (byte) 27);
                wx5Var = wx5Var;
                wx5Var.b(R.drawable.msg_block2, M0, cvaVar, false);
                if (!gg7.w1(this.currentAccount).R3()) {
                    wx5Var.k();
                    final byte b2 = 1;
                    wx5Var.b(R.drawable.msg_cancel, rf6.M0(2131745851, null), new Runnable(this) { // from class: olf
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            wx5 wx5Var2 = wx5Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$12(wx5Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$15(wx5Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (wx5Var.A() <= 0) {
                this.currentMenu = wx5Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                yjfVar.a(Boolean.TRUE);
                wx5Var.p = new nif(this, yjfVar, (byte) 9);
                wx5Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        wx5 M = wx5Var.M();
        i63Var = i63Var2;
        c8 c8Var = new c8(0, i63Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(rf6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(rf6.a0 ? 0 : pm.M(40.0f), 0, rf6.a0 ? pm.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new eo1(wx5Var, (byte) 3));
        M.r(c8Var, g2i.o(-1, -2));
        M.r(new l8(context2, i63Var), g2i.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = cwcVar.url;
        if (str2 != null && !TextUtils.equals(pm.L0(str2, false), gg7.w1(this.currentAccount).S2)) {
            TextView textView = new TextView(context2);
            bwe.X(textView, ave.Rc, i63Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(10.0f));
            textView.setMaxWidth(pm.M(300.0f));
            Uri parse = Uri.parse(cwcVar.url);
            textView.setText(j4h.x(parse, null, null, j4h.a(parse.getHost()), null));
            int i2 = ave.C5;
            rq9 W = ave.W(ave.u0(i2, i63Var), 0, cwcVar.additional_info == null ? 6 : 0);
            xve M2 = bwe.M(i2);
            textView.setBackground(W);
            bwe.j(textView, W, null, M2, i63Var);
            textView.setOnClickListener(new vh((Object) this, (Object) wx5Var, (Object) cwcVar, (Object) context2, (byte) 19));
            textView.setOnLongClickListener(new lu(cwcVar, (byte) 20));
            arrayList.add(textView);
        }
        if (cwcVar.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            bwe.X(textView2, ave.y8, i63Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(10.0f));
            textView2.setMaxWidth(pm.M(300.0f));
            textView2.setText(cwcVar.sponsor_info);
            int i3 = ave.C5;
            rq9 W2 = ave.W(ave.u0(i3, i63Var), 0, cwcVar.additional_info == null ? 6 : 0);
            xve M3 = bwe.M(i3);
            textView2.setBackground(W2);
            bwe.j(textView2, W2, null, M3, i63Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: nlf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b3;
                    cwc cwcVar2 = cwcVar;
                    switch (b4) {
                        case 0:
                            VideoAds.lambda$show$9(cwcVar2, view2);
                            break;
                        default:
                            VideoAds.lambda$show$10(cwcVar2, view2);
                            break;
                    }
                }
            });
            arrayList.add(textView2);
        }
        if (cwcVar.additional_info != null) {
            TextView textView3 = new TextView(context2);
            bwe.X(textView3, ave.y8, i63Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(10.0f));
            textView3.setMaxWidth(pm.M(300.0f));
            textView3.setText(cwcVar.additional_info);
            int i4 = ave.C5;
            rq9 W3 = ave.W(ave.u0(i4, wueVar), 0, 6);
            xve M4 = bwe.M(i4);
            textView3.setBackground(W3);
            bwe.j(textView3, W3, null, M4, wueVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: nlf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b42 = b4;
                    cwc cwcVar2 = cwcVar;
                    switch (b42) {
                        case 0:
                            VideoAds.lambda$show$9(cwcVar2, view2);
                            break;
                        default:
                            VideoAds.lambda$show$10(cwcVar2, view2);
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
                bwe.h(ave.X6, i63Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = g2i.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, g2i.o(i, -2));
        }
        wx5Var.b(R.drawable.msg_channel, rf6.M0(2131744666, null), new y20(wx5Var, M, (byte) 13), false);
        if (!zhf.h(this.currentAccount).p()) {
            final byte b5 = 0;
            wx5Var.b(R.drawable.msg_block2, rf6.M0(2131748965, null), new Runnable(this) { // from class: olf
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    wx5 wx5Var2 = wx5Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$12(wx5Var2);
                            break;
                        default:
                            videoAds.lambda$show$15(wx5Var2);
                            break;
                    }
                }
            }, false);
        }
        if (cwcVar.can_report) {
        }
        if (wx5Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(cwc cwcVar, View view) {
        logSponsoredClicked(cwcVar);
        j4h.t(view.getContext(), Uri.parse(cwcVar.url), true, false, false, null, null, false, gg7.w1(zhf.w0).r4.S2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            c41 c41Var = this.bulletin;
            if (c41Var != null) {
                c41Var.b();
                return;
            }
            return;
        }
        if (!zhf.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        c41 c41Var2 = this.bulletin;
        if (c41Var2 != null) {
            c41Var2.b();
            this.bulletin = null;
        }
        gg7.w1(this.currentAccount).o0(true);
        this.bulletinFactory.c(rf6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(c41 c41Var, cwc cwcVar) {
        c41 c41Var2 = this.bulletin;
        if (c41Var2 == null || c41Var2 != c41Var) {
            return;
        }
        c41Var2.j = (cwcVar.max_display_duration - cwcVar.min_display_duration) * 1000;
        c41Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(c41 c41Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, cwc cwcVar, Boolean bool) {
        c41 c41Var2 = this.bulletin;
        if (c41Var2 == null || c41Var2 != c41Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            pm.r(runnable);
            return;
        }
        pm.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (cwcVar.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (cwcVar.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            c41 c41Var3 = this.bulletin;
            if (c41Var3 != null) {
                c41Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            pm.i3(runnable, j2);
            return;
        }
        c41 c41Var4 = this.bulletin;
        c41Var4.j = (int) j3;
        c41Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(c41 c41Var, boolean[] zArr) {
        c41 c41Var2 = this.bulletin;
        if (c41Var2 == null || c41Var2 != c41Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        wx5 wx5Var = this.currentMenu;
        if (wx5Var != null) {
            wx5Var.v();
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
    public void lambda$show$7(wx5 wx5Var, cwc cwcVar, Context context, View view) {
        wx5Var.v();
        logSponsoredClicked(cwcVar);
        j4h.t(context, Uri.parse(cwcVar.url), true, false, false, null, null, false, gg7.w1(this.currentAccount).r4.S2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(cwc cwcVar, View view) {
        pm.g(cwcVar.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(cwc cwcVar, View view) {
        pm.g(cwcVar.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(gq8 gq8Var) {
        if (gq8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (zhf.h(this.currentAccount).p() && gg7.w1(this.currentAccount).N2()) {
            return;
        }
        this.loading = true;
        ece eceVar = new ece();
        eceVar.peer = gg7.w1(this.currentAccount).n1(this.dialogId);
        eceVar.flags |= 1;
        eceVar.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(eceVar, new oka(this, (byte) 22));
    }

    public static VideoAds make(int i, long j, int i2, j41 j41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, j41Var, videoAdsCache);
    }

    private void schedule() {
        pm.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        pm.i3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final cwc cwcVar = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        c41 c41Var = this.bulletin;
        if (c41Var != null) {
            c41Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        wue wueVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, wueVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // h31
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, h31, tue
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(cwcVar.title);
        kpa kpaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = ave.xi;
        kpaVar.i(new AdOptionsDrawable(X2, ave.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(cwcVar.message);
        mfc mfcVar = cwcVar.media;
        if (mfcVar != null) {
            TLRPC.Document document = mfcVar.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, tq5.c(cwcVar.media.document), tq5.d(le4.y(document.thumbs, 48, false, null, false), cwcVar.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = mfcVar.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = le4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, tq5.j(y, cwcVar.media.photo), tq5.j(le4.y(cwcVar.media.photo.sizes, 48, true, y, false), cwcVar.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = cwcVar.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = le4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, tq5.j(y2, cwcVar.photo), tq5.j(le4.y(cwcVar.photo.sizes, 48, true, y2, false), cwcVar.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, cwcVar.min_display_duration, cwcVar.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(ave.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new kpe(this, closeDrawable, (byte) 14));
        final c41 b = this.bulletinFactory.b(adLayout, cwcVar.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final w7b w7bVar = new w7b((Object) this, (Object) b, (Object) cwcVar, (byte) 28);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        yjf yjfVar = new yjf() { // from class: qlf
            @Override // yjf
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, w7bVar, jArr, currentTimeMillis, cwcVar, (Boolean) obj);
            }
        };
        pm.i3(w7bVar, cwcVar.min_display_duration * 1000);
        c41 c41Var2 = this.bulletin;
        c41Var2.s = false;
        c41Var2.w = new w7b((Object) this, (Object) b, (Object) new boolean[1], (byte) 29);
        adLayout.titleTextView.setRightDrawableOnClick(new lb5(this, b, cwcVar, X, wueVar, adLayout, yjfVar, (byte) 1));
        c41 c41Var3 = this.bulletin;
        kpe kpeVar = new kpe(this, cwcVar, (byte) 13);
        h31 h31Var = c41Var3.e;
        if (h31Var != null) {
            h31Var.setOnClickListener(kpeVar);
        }
        this.bulletin.j();
        logSponsoredShown(cwcVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        gq8 gq8Var = this.premiumSheet;
        if (gq8Var != null) {
            gq8Var.dismiss();
            this.premiumSheet = null;
        }
        gq8 gq8Var2 = new gq8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return pm.X(LaunchActivity.N1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e
            public Activity getParentActivity() {
                Activity X = pm.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.N1 : X;
            }
        }, 3, true);
        this.premiumSheet = gq8Var2;
        gq8Var2.n(new nif(this, gq8Var2, (byte) 10));
        gq8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        wx5 wx5Var = this.currentMenu;
        if (wx5Var != null && wx5Var.G()) {
            return true;
        }
        gq8 gq8Var = this.premiumSheet;
        return (gq8Var == null || gq8Var.L) ? false : true;
    }

    public void logSponsoredClicked(cwc cwcVar) {
        if (cwcVar == null) {
            return;
        }
        s7e s7eVar = new s7e();
        s7eVar.random_id = cwcVar.random_id;
        s7eVar.media = false;
        s7eVar.fullscreen = false;
        boolean z = n21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(s7eVar, null);
    }

    public void logSponsoredShown(cwc cwcVar) {
        if (cwcVar == null) {
            return;
        }
        kge kgeVar = new kge();
        kgeVar.random_id = cwcVar.random_id;
        boolean z = n21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(kgeVar, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            pm.r(this.showRunnable);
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
        wx5 wx5Var = this.currentMenu;
        if (wx5Var != null) {
            wx5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        pm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class AdLayout extends y21 {
        public final ImageView buttonView;
        public final wf0 imageView;
        private final LinearLayout linearLayout;
        public final aa6 subtitleTextView;
        public final kpa titleTextView;

        public AdLayout(Context context, wue wueVar) {
            super(context, wueVar);
            setBackground(getThemedColor(ave.oj));
            wf0 wf0Var = new wf0(context);
            this.imageView = wf0Var;
            wf0Var.setRoundRadius(pm.M(48.0f));
            addView(wf0Var, g2i.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = ave.qj;
            getThemedColor(i);
            int i2 = ave.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, g2i.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            kpa kpaVar = new kpa(context);
            this.titleTextView = kpaVar;
            kpaVar.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            bwe.W(kpaVar, i, wueVar);
            kpaVar.setTextSize(14);
            kpaVar.setTypeface(pm.o());
            linearLayout.addView(kpaVar);
            aa6 aa6Var = new aa6(context, null);
            this.subtitleTextView = aa6Var;
            aa6Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            bwe.X(aa6Var, i, wueVar);
            bwe.G(aa6Var, i2, wueVar);
            aa6Var.setTypeface(Typeface.SANS_SERIF);
            aa6Var.setTextSize(1, 13.0f);
            linearLayout.addView(aa6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = ave.xi;
            rq9 d0 = ave.d0(ave.q1(0.15f, getThemedColor(i3)), 7, -1);
            xve K = bwe.K(0.15f, i3);
            imageView.setBackground(d0);
            bwe.j(imageView, d0, null, K, wueVar);
            addView(imageView, g2i.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // h31
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(g2i.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // h31
        public void onShow() {
            super.onShow();
        }

        @Override // h31, tue
        public void addColorKeys(HashSet hashSet) {
        }
    }

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final ore text = new ore(rf6.M0(2131744676, null), 11.0f, pm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = c50.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = pm.P;
            rectF.set(getBounds());
            rectF.left += pm.M(4.0f);
            this.backgroundPaint.setColor(ave.q1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + pm.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - pm.M(12.99f), getBounds().centerY() - pm.M(5.665f), getBounds().right - pm.M(1.66f), pm.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return pm.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + pm.M(4.0f) + pm.M(18.0f));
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
