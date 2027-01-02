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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private w31 bulletin;
    private d41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private uv5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private gn8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<zvc> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new plf(this, 1);

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
            this.alpha = jq7.d4;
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
            q33 q33Var = q33.h;
            this.showCrossAnimated = new un(view, 0L, 420L, q33Var);
            this.showTimerAnimated = new un(view, 0L, 420L, q33Var);
            this.timerScaleAnimated = new un(view, 0L, 420L, q33Var);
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

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    private static class VideoAdsCache {
        final ArrayList<zvc> ads = new ArrayList<>();
        int betweenDelay;
        long loadTime;
        boolean loaded;
        final int msgId;
        int startDelay;

        public VideoAdsCache(int i) {
            this.msgId = i;
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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

    private VideoAds(int i, long j, int i2, d41 d41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(d41Var);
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

    private void init(d41 d41Var) {
        this.bulletinFactory = d41Var;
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
            if (tLObject instanceof gpd) {
                gpd gpdVar = (gpd) tLObject;
                rd7.w1(this.currentAccount).o4(gpdVar.users, false);
                rd7.w1(this.currentAccount).h4(gpdVar.chats, false);
                this.ads.addAll(gpdVar.messages);
                this.start_delay = gpdVar.start_delay;
                this.between_delay = gpdVar.between_delay;
                this.cache.ads.clear();
                this.cache.ads.addAll(gpdVar.messages);
                VideoAdsCache videoAdsCache = this.cache;
                videoAdsCache.startDelay = gpdVar.start_delay;
                videoAdsCache.betweenDelay = gpdVar.between_delay;
            }
            this.cache.loadTime = System.currentTimeMillis();
            this.cache.loaded = true;
            this.loaded = true;
            this.loading = false;
            schedule();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$1(TLObject tLObject, bvb bvbVar) {
        pm.h3(new mif(this, tLObject, (byte) 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(zvc zvcVar, View view) {
        pm.g(zvcVar.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(uv5 uv5Var) {
        if (!yhf.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        uv5Var.v();
        w31 w31Var = this.bulletin;
        if (w31Var != null) {
            w31Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(md6.M0(2131754481, null)).j();
        rd7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, zvc zvcVar, uv5 uv5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        d41 d41Var = this.bulletinFactory;
        d53 d53Var = new d53();
        plf plfVar = new plf(this, (byte) 0);
        Objects.requireNonNull(uv5Var);
        io1 io1Var = new io1(uv5Var, (byte) 9);
        int i2 = ic9.u1;
        if (context == null) {
            return;
        }
        fee feeVar = new fee();
        byte[] bArr = zvcVar.random_id;
        feeVar.random_id = bArr;
        feeVar.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(feeVar, new n45(context, d53Var, j, bArr, io1Var, d41Var, plfVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(uv5 uv5Var) {
        if (!yhf.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        uv5Var.v();
        w31 w31Var = this.bulletin;
        if (w31Var != null) {
            w31Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(md6.M0(2131754481, null)).j();
        rd7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(xjf xjfVar) {
        xjfVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + rd7.w1(r21.currentAccount).S2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(w31 w31Var, final zvc zvcVar, Context context, ave aveVar, AdLayout adLayout, xjf xjfVar, View view) {
        ViewGroup viewGroup;
        d53 d53Var;
        Context context2;
        int i;
        w31 w31Var2 = this.bulletin;
        if (w31Var2 == null || w31Var2 != w31Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) w31Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        d53 d53Var2 = new d53();
        final uv5 uv5Var = new uv5(viewGroup, d53Var2, this.bulletin.e, true, false, false);
        uv5Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = uv5Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        uv5Var.P = true;
        uv5Var.s = (short) 0;
        uv5Var.t = false;
        uv5Var.Q = false;
        if (zvcVar.sponsor_info == null && zvcVar.additional_info == null) {
            String str = zvcVar.url;
            if (str != null) {
            }
            context2 = context;
            d53Var = d53Var2;
            if (!yhf.h(this.currentAccount).p() && !rd7.w1(this.currentAccount).R3() && !zvcVar.can_report) {
                final byte b = 0;
                uv5Var.b(R.drawable.msg_block2, md6.M0(2131748965, null), new Runnable(this) { // from class: olf
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        uv5 uv5Var2 = uv5Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$12(uv5Var2);
                                break;
                            default:
                                videoAds.lambda$show$15(uv5Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (zvcVar.can_report) {
                uv5Var.b(R.drawable.msg_info, md6.M0(2131754939, null), new mif(context2, d53Var, (byte) 11), false);
                String M0 = md6.M0(2131745763, null);
                fqa fqaVar = new fqa((Object) this, (Object) context2, (Object) zvcVar, (Object) uv5Var, (byte) 27);
                uv5Var = uv5Var;
                uv5Var.b(R.drawable.msg_block2, M0, fqaVar, false);
                if (!rd7.w1(this.currentAccount).R3()) {
                    uv5Var.k();
                    final byte b2 = 1;
                    uv5Var.b(R.drawable.msg_cancel, md6.M0(2131745851, null), new Runnable(this) { // from class: olf
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            uv5 uv5Var2 = uv5Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$12(uv5Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$15(uv5Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (uv5Var.A() <= 0) {
                this.currentMenu = uv5Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                xjfVar.a(Boolean.TRUE);
                uv5Var.p = new mif(this, xjfVar, (byte) 9);
                uv5Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        uv5 M = uv5Var.M();
        d53Var = d53Var2;
        c8 c8Var = new c8(0, d53Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(md6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(md6.a0 ? 0 : pm.M(40.0f), 0, md6.a0 ? pm.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new xn1(uv5Var, (byte) 3));
        M.r(c8Var, f2i.o(-1, -2));
        M.r(new l8(context2, d53Var), f2i.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = zvcVar.url;
        if (str2 != null && !TextUtils.equals(pm.L0(str2, false), rd7.w1(this.currentAccount).S2)) {
            TextView textView = new TextView(context2);
            fwe.X(textView, eve.Rc, d53Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(10.0f));
            textView.setMaxWidth(pm.M(300.0f));
            Uri parse = Uri.parse(zvcVar.url);
            textView.setText(i4h.x(parse, null, null, i4h.a(parse.getHost()), null));
            int i2 = eve.C5;
            km9 W = eve.W(eve.u0(i2, d53Var), 0, zvcVar.additional_info == null ? 6 : 0);
            bwe M2 = fwe.M(i2);
            textView.setBackground(W);
            fwe.j(textView, W, null, M2, d53Var);
            textView.setOnClickListener(new xh((Object) this, (Object) uv5Var, (Object) zvcVar, (Object) context2, (byte) 19));
            textView.setOnLongClickListener(new lu(zvcVar, (byte) 20));
            arrayList.add(textView);
        }
        if (zvcVar.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            fwe.X(textView2, eve.y8, d53Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(10.0f));
            textView2.setMaxWidth(pm.M(300.0f));
            textView2.setText(zvcVar.sponsor_info);
            int i3 = eve.C5;
            km9 W2 = eve.W(eve.u0(i3, d53Var), 0, zvcVar.additional_info == null ? 6 : 0);
            bwe M3 = fwe.M(i3);
            textView2.setBackground(W2);
            fwe.j(textView2, W2, null, M3, d53Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: nlf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b3;
                    zvc zvcVar2 = zvcVar;
                    switch (b4) {
                        case 0:
                            VideoAds.lambda$show$9(zvcVar2, view2);
                            break;
                        default:
                            VideoAds.lambda$show$10(zvcVar2, view2);
                            break;
                    }
                }
            });
            arrayList.add(textView2);
        }
        if (zvcVar.additional_info != null) {
            TextView textView3 = new TextView(context2);
            fwe.X(textView3, eve.y8, d53Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(10.0f));
            textView3.setMaxWidth(pm.M(300.0f));
            textView3.setText(zvcVar.additional_info);
            int i4 = eve.C5;
            km9 W3 = eve.W(eve.u0(i4, aveVar), 0, 6);
            bwe M4 = fwe.M(i4);
            textView3.setBackground(W3);
            fwe.j(textView3, W3, null, M4, aveVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: nlf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b42 = b4;
                    zvc zvcVar2 = zvcVar;
                    switch (b42) {
                        case 0:
                            VideoAds.lambda$show$9(zvcVar2, view2);
                            break;
                        default:
                            VideoAds.lambda$show$10(zvcVar2, view2);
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
                fwe.h(eve.X6, d53Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = f2i.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, f2i.o(i, -2));
        }
        uv5Var.b(R.drawable.msg_channel, md6.M0(2131744665, null), new x20(uv5Var, M, (byte) 13), false);
        if (!yhf.h(this.currentAccount).p()) {
            final byte b5 = 0;
            uv5Var.b(R.drawable.msg_block2, md6.M0(2131748965, null), new Runnable(this) { // from class: olf
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    uv5 uv5Var2 = uv5Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$12(uv5Var2);
                            break;
                        default:
                            videoAds.lambda$show$15(uv5Var2);
                            break;
                    }
                }
            }, false);
        }
        if (zvcVar.can_report) {
        }
        if (uv5Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(zvc zvcVar, View view) {
        logSponsoredClicked(zvcVar);
        i4h.t(view.getContext(), Uri.parse(zvcVar.url), true, false, false, null, null, false, rd7.w1(yhf.w0).r4.S2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            w31 w31Var = this.bulletin;
            if (w31Var != null) {
                w31Var.b();
                return;
            }
            return;
        }
        if (!yhf.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        w31 w31Var2 = this.bulletin;
        if (w31Var2 != null) {
            w31Var2.b();
            this.bulletin = null;
        }
        rd7.w1(this.currentAccount).o0(true);
        this.bulletinFactory.c(md6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(w31 w31Var, zvc zvcVar) {
        w31 w31Var2 = this.bulletin;
        if (w31Var2 == null || w31Var2 != w31Var) {
            return;
        }
        w31Var2.j = (zvcVar.max_display_duration - zvcVar.min_display_duration) * 1000;
        w31Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(w31 w31Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, zvc zvcVar, Boolean bool) {
        w31 w31Var2 = this.bulletin;
        if (w31Var2 == null || w31Var2 != w31Var || bool.booleanValue() == zArr[0]) {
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
        long j2 = (zvcVar.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (zvcVar.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            w31 w31Var3 = this.bulletin;
            if (w31Var3 != null) {
                w31Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            pm.i3(runnable, j2);
            return;
        }
        w31 w31Var4 = this.bulletin;
        w31Var4.j = (int) j3;
        w31Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(w31 w31Var, boolean[] zArr) {
        w31 w31Var2 = this.bulletin;
        if (w31Var2 == null || w31Var2 != w31Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        uv5 uv5Var = this.currentMenu;
        if (uv5Var != null) {
            uv5Var.v();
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
    public void lambda$show$7(uv5 uv5Var, zvc zvcVar, Context context, View view) {
        uv5Var.v();
        logSponsoredClicked(zvcVar);
        i4h.t(context, Uri.parse(zvcVar.url), true, false, false, null, null, false, rd7.w1(this.currentAccount).r4.S2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(zvc zvcVar, View view) {
        pm.g(zvcVar.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(zvc zvcVar, View view) {
        pm.g(zvcVar.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(gn8 gn8Var) {
        if (gn8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (yhf.h(this.currentAccount).p() && rd7.w1(this.currentAccount).N2()) {
            return;
        }
        this.loading = true;
        kce kceVar = new kce();
        kceVar.peer = rd7.w1(this.currentAccount).n1(this.dialogId);
        kceVar.flags |= 1;
        kceVar.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(kceVar, new xfa(this, (byte) 22));
    }

    public static VideoAds make(int i, long j, int i2, d41 d41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, d41Var, videoAdsCache);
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
        final zvc zvcVar = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        w31 w31Var = this.bulletin;
        if (w31Var != null) {
            w31Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        ave aveVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, aveVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // c31
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, c31, xue
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(zvcVar.title);
        nka nkaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = eve.xi;
        nkaVar.i(new AdOptionsDrawable(X2, eve.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(zvcVar.message);
        fec fecVar = zvcVar.media;
        if (fecVar != null) {
            dsb dsbVar = fecVar.document;
            if (dsbVar != null) {
                adLayout.imageView.i(0, 0L, vo5.b(zvcVar.media.document), vo5.c(sc4.y(dsbVar.thumbs, 48, false, null, false), zvcVar.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = fecVar.photo;
                if (photo != null) {
                    qnc y = sc4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, vo5.h(y, zvcVar.media.photo), vo5.h(sc4.y(zvcVar.media.photo.sizes, 48, true, y, false), zvcVar.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = zvcVar.photo;
            if (photo2 != null) {
                qnc y2 = sc4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, vo5.h(y2, zvcVar.photo), vo5.h(sc4.y(zvcVar.photo.sizes, 48, true, y2, false), zvcVar.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, zvcVar.min_display_duration, zvcVar.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(eve.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new ppe(this, closeDrawable, (byte) 14));
        final w31 b = this.bulletinFactory.b(adLayout, zvcVar.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final r2b r2bVar = new r2b((Object) this, (Object) b, (Object) zvcVar, (byte) 28);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        xjf xjfVar = new xjf() { // from class: qlf
            @Override // xjf
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, r2bVar, jArr, currentTimeMillis, zvcVar, (Boolean) obj);
            }
        };
        pm.i3(r2bVar, zvcVar.min_display_duration * 1000);
        w31 w31Var2 = this.bulletin;
        w31Var2.s = false;
        w31Var2.w = new r2b((Object) this, (Object) b, (Object) new boolean[1], (byte) 29);
        adLayout.titleTextView.setRightDrawableOnClick(new p95(this, b, zvcVar, X, aveVar, adLayout, xjfVar, (byte) 1));
        w31 w31Var3 = this.bulletin;
        ppe ppeVar = new ppe(this, zvcVar, (byte) 13);
        c31 c31Var = w31Var3.e;
        if (c31Var != null) {
            c31Var.setOnClickListener(ppeVar);
        }
        this.bulletin.j();
        logSponsoredShown(zvcVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        gn8 gn8Var = this.premiumSheet;
        if (gn8Var != null) {
            gn8Var.dismiss();
            this.premiumSheet = null;
        }
        gn8 gn8Var2 = new gn8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return pm.X(LaunchActivity.N1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e, qs5
            public Activity getParentActivity() {
                Activity X = pm.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.N1 : X;
            }
        }, 3, true);
        this.premiumSheet = gn8Var2;
        gn8Var2.m(new mif(this, gn8Var2, (byte) 10));
        gn8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        uv5 uv5Var = this.currentMenu;
        if (uv5Var != null && uv5Var.G()) {
            return true;
        }
        gn8 gn8Var = this.premiumSheet;
        return (gn8Var == null || gn8Var.L) ? false : true;
    }

    public void logSponsoredClicked(zvc zvcVar) {
        if (zvcVar == null) {
            return;
        }
        x7e x7eVar = new x7e();
        x7eVar.random_id = zvcVar.random_id;
        x7eVar.media = false;
        x7eVar.fullscreen = false;
        boolean z = i21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(x7eVar, null);
    }

    public void logSponsoredShown(zvc zvcVar) {
        if (zvcVar == null) {
            return;
        }
        sge sgeVar = new sge();
        sgeVar.random_id = zvcVar.random_id;
        boolean z = i21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(sgeVar, null);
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
        uv5 uv5Var = this.currentMenu;
        if (uv5Var != null) {
            uv5Var.v();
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

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class AdLayout extends t21 {
        public final ImageView buttonView;
        public final vf0 imageView;
        private final LinearLayout linearLayout;
        public final x76 subtitleTextView;
        public final nka titleTextView;

        public AdLayout(Context context, ave aveVar) {
            super(context, aveVar);
            setBackground(getThemedColor(eve.oj));
            vf0 vf0Var = new vf0(context);
            this.imageView = vf0Var;
            vf0Var.setRoundRadius(pm.M(48.0f));
            addView(vf0Var, f2i.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = eve.qj;
            getThemedColor(i);
            int i2 = eve.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, f2i.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            nka nkaVar = new nka(context);
            this.titleTextView = nkaVar;
            nkaVar.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            fwe.W(nkaVar, i, aveVar);
            nkaVar.setTextSize(14);
            nkaVar.setTypeface(pm.o());
            linearLayout.addView(nkaVar);
            x76 x76Var = new x76(context, null);
            this.subtitleTextView = x76Var;
            x76Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            fwe.X(x76Var, i, aveVar);
            fwe.G(x76Var, i2, aveVar);
            x76Var.setTypeface(Typeface.SANS_SERIF);
            x76Var.setTextSize(1, 13.0f);
            linearLayout.addView(x76Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = eve.xi;
            km9 d0 = eve.d0(eve.q1(0.15f, getThemedColor(i3)), 7, -1);
            bwe K = fwe.K(0.15f, i3);
            imageView.setBackground(d0);
            fwe.j(imageView, d0, null, K, aveVar);
            addView(imageView, f2i.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // c31
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(f2i.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // c31
        public void onShow() {
            super.onShow();
        }

        @Override // c31, xue
        public void addColorKeys(HashSet hashSet) {
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final tre text = new tre(md6.M0(2131744675, null), 11.0f, pm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = b50.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = pm.P;
            rectF.set(getBounds());
            rectF.left += pm.M(4.0f);
            this.backgroundPaint.setColor(eve.q1(this.alpha * 0.2f, this.color));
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
