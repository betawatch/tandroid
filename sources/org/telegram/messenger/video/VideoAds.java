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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private n41 bulletin;
    private u41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private g16 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private lt8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<bpc> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new s9f(this, 1);

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final sn showCrossAnimated;
        private final sn showTimerAnimated;
        private final long startTime;
        private final uo timer;
        private final sn timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            uo uoVar = new uo(false, true, true);
            this.timer = uoVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = yv7.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            uoVar.setCallback(view);
            uoVar.b = 17;
            uoVar.w(nm.M(12.0f));
            uoVar.x(nm.r1("fonts/num.otf"));
            uoVar.N = nm.q.x;
            uoVar.u(-1);
            h63 h63Var = h63.h;
            this.showCrossAnimated = new sn(view, 0L, 420L, h63Var);
            this.showTimerAnimated = new sn(view, 0L, 420L, h63Var);
            this.timerScaleAnimated = new sn(view, 0L, 420L, h63Var);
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
            uo uoVar = this.timer;
            uoVar.C = (int) (this.alpha * e);
            uoVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * e));
            this.paint.setStrokeWidth(nm.M(2.0f));
            RectF rectF = nm.P;
            rectF.set(centerX - nm.M(9.0f), centerY - nm.M(9.0f), nm.M(9.0f) + centerX, nm.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float e2 = this.showCrossAnimated.e((1.0f - f) * 360.0f > 75.0f);
            float V1 = nm.V1(centerX, nm.M(8.0f) + centerX, e);
            float V12 = nm.V1(centerY, centerY - nm.M(8.0f), e);
            float V13 = nm.V1(0.35f, 1.0f, e2) * nm.Y1(e, nm.M(5.0f), nm.M(3.0f));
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
            return nm.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return nm.M(24.0f);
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

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    private static class VideoAdsCache {
        final ArrayList<bpc> ads = new ArrayList<>();
        int betweenDelay;
        long loadTime;
        boolean loaded;
        final int msgId;
        int startDelay;

        public VideoAdsCache(int i) {
            this.msgId = i;
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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

    private VideoAds(int i, long j, int i2, u41 u41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(u41Var);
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

    private void init(u41 u41Var) {
        this.bulletinFactory = u41Var;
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
            if (tLObject instanceof xdd) {
                xdd xddVar = (xdd) tLObject;
                gj7.w1(this.currentAccount).q4(xddVar.users, false);
                gj7.w1(this.currentAccount).j4(xddVar.chats, false);
                this.ads.addAll(xddVar.messages);
                this.start_delay = xddVar.start_delay;
                this.between_delay = xddVar.between_delay;
                this.cache.ads.clear();
                this.cache.ads.addAll(xddVar.messages);
                VideoAdsCache videoAdsCache = this.cache;
                videoAdsCache.startDelay = xddVar.start_delay;
                videoAdsCache.betweenDelay = xddVar.between_delay;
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
        nm.h3(new g7f((Object) this, (Object) tLObject, (byte) 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(bpc bpcVar, View view) {
        nm.g(bpcVar.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(g16 g16Var) {
        if (!b6f.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        g16Var.v();
        n41 n41Var = this.bulletin;
        if (n41Var != null) {
            n41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(ki6.M0(2131754481, null)).j();
        gj7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, bpc bpcVar, g16 g16Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        u41 u41Var = this.bulletinFactory;
        w73 w73Var = new w73();
        s9f s9fVar = new s9f(this, (byte) 0);
        Objects.requireNonNull(g16Var);
        dp1 dp1Var = new dp1(g16Var, (byte) 9);
        int i2 = uj9.u1;
        if (context == null) {
            return;
        }
        b2e b2eVar = new b2e();
        byte[] bArr = bpcVar.random_id;
        b2eVar.random_id = bArr;
        b2eVar.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(b2eVar, new d95(context, w73Var, j, bArr, dp1Var, u41Var, s9fVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(g16 g16Var) {
        if (!b6f.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        g16Var.v();
        n41 n41Var = this.bulletin;
        if (n41Var != null) {
            n41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(ki6.M0(2131754481, null)).j();
        gj7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(d8f d8fVar) {
        d8fVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + gj7.w1(r21.currentAccount).S2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(n41 n41Var, final bpc bpcVar, Context context, wie wieVar, AdLayout adLayout, d8f d8fVar, View view) {
        ViewGroup viewGroup;
        w73 w73Var;
        Context context2;
        int i;
        n41 n41Var2 = this.bulletin;
        if (n41Var2 == null || n41Var2 != n41Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) n41Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        w73 w73Var2 = new w73();
        final g16 g16Var = new g16(viewGroup, w73Var2, this.bulletin.e, true, false, false);
        g16Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g16Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        g16Var.P = true;
        g16Var.s = (short) 0;
        g16Var.t = false;
        g16Var.Q = false;
        if (bpcVar.sponsor_info == null && bpcVar.additional_info == null) {
            String str = bpcVar.url;
            if (str != null) {
            }
            context2 = context;
            w73Var = w73Var2;
            if (!b6f.h(this.currentAccount).p() && !gj7.w1(this.currentAccount).T3() && !bpcVar.can_report) {
                final byte b = 0;
                g16Var.b(R.drawable.msg_block2, ki6.M0(2131748965, null), new Runnable(this) { // from class: r9f
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        g16 g16Var2 = g16Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$12(g16Var2);
                                break;
                            default:
                                videoAds.lambda$show$15(g16Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (bpcVar.can_report) {
                g16Var.b(R.drawable.msg_info, ki6.M0(2131754939, null), new g7f((Object) context2, (Object) w73Var, (byte) 5), false);
                String M0 = ki6.M0(2131745796, null);
                k0b k0bVar = new k0b((Object) this, (Object) context2, (Object) bpcVar, (Object) g16Var, (byte) 26);
                g16Var = g16Var;
                g16Var.b(R.drawable.msg_block2, M0, k0bVar, false);
                if (!gj7.w1(this.currentAccount).T3()) {
                    g16Var.k();
                    final byte b2 = 1;
                    g16Var.b(R.drawable.msg_cancel, ki6.M0(2131745884, null), new Runnable(this) { // from class: r9f
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            g16 g16Var2 = g16Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$12(g16Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$15(g16Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (g16Var.A() <= 0) {
                this.currentMenu = g16Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                d8fVar.a(Boolean.TRUE);
                g16Var.p = new g7f((Object) this, (Object) d8fVar, (byte) 4);
                g16Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        g16 M = g16Var.M();
        w73Var = w73Var2;
        a8 a8Var = new a8(0, w73Var, context, true, false);
        context2 = context;
        a8Var.setItemHeight(44);
        a8Var.k(ki6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
        a8Var.getTextView().setPadding(ki6.a0 ? 0 : nm.M(40.0f), 0, ki6.a0 ? nm.M(40.0f) : 0, 0);
        a8Var.setOnClickListener(new so1(g16Var, (byte) 3));
        M.r(a8Var, nqh.o(-1, -2));
        M.r(new j8(context2, w73Var), nqh.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = bpcVar.url;
        if (str2 != null && !TextUtils.equals(nm.L0(str2, false), gj7.w1(this.currentAccount).S2)) {
            TextView textView = new TextView(context2);
            cke.X(textView, aje.Rc, w73Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(10.0f));
            textView.setMaxWidth(nm.M(300.0f));
            Uri parse = Uri.parse(bpcVar.url);
            textView.setText(e21.x(parse, null, null, e21.a(parse.getHost()), null));
            int i2 = aje.C5;
            wu9 W = aje.W(aje.u0(i2, w73Var), 0, bpcVar.additional_info == null ? 6 : 0);
            yje M2 = cke.M(i2);
            textView.setBackground(W);
            cke.j(textView, W, null, M2, w73Var);
            textView.setOnClickListener(new th((Object) this, (Object) g16Var, (Object) bpcVar, (Object) context2, (byte) 18));
            textView.setOnLongClickListener(new ku(bpcVar, (byte) 20));
            arrayList.add(textView);
        }
        if (bpcVar.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            cke.X(textView2, aje.y8, w73Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(10.0f));
            textView2.setMaxWidth(nm.M(300.0f));
            textView2.setText(bpcVar.sponsor_info);
            int i3 = aje.C5;
            wu9 W2 = aje.W(aje.u0(i3, w73Var), 0, bpcVar.additional_info == null ? 6 : 0);
            yje M3 = cke.M(i3);
            textView2.setBackground(W2);
            cke.j(textView2, W2, null, M3, w73Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: q9f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b3;
                    bpc bpcVar2 = bpcVar;
                    switch (b4) {
                        case 0:
                            VideoAds.lambda$show$9(bpcVar2, view2);
                            break;
                        default:
                            VideoAds.lambda$show$10(bpcVar2, view2);
                            break;
                    }
                }
            });
            arrayList.add(textView2);
        }
        if (bpcVar.additional_info != null) {
            TextView textView3 = new TextView(context2);
            cke.X(textView3, aje.y8, w73Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(10.0f));
            textView3.setMaxWidth(nm.M(300.0f));
            textView3.setText(bpcVar.additional_info);
            int i4 = aje.C5;
            wu9 W3 = aje.W(aje.u0(i4, wieVar), 0, 6);
            yje M4 = cke.M(i4);
            textView3.setBackground(W3);
            cke.j(textView3, W3, null, M4, wieVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: q9f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b42 = b4;
                    bpc bpcVar2 = bpcVar;
                    switch (b42) {
                        case 0:
                            VideoAds.lambda$show$9(bpcVar2, view2);
                            break;
                        default:
                            VideoAds.lambda$show$10(bpcVar2, view2);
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
                cke.h(aje.X6, w73Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = nqh.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, nqh.o(i, -2));
        }
        g16Var.b(R.drawable.msg_channel, ki6.M0(2131744701, null), new d30(g16Var, M, (byte) 13), false);
        if (!b6f.h(this.currentAccount).p()) {
            final byte b5 = 0;
            g16Var.b(R.drawable.msg_block2, ki6.M0(2131748965, null), new Runnable(this) { // from class: r9f
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    g16 g16Var2 = g16Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$12(g16Var2);
                            break;
                        default:
                            videoAds.lambda$show$15(g16Var2);
                            break;
                    }
                }
            }, false);
        }
        if (bpcVar.can_report) {
        }
        if (g16Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(bpc bpcVar, View view) {
        logSponsoredClicked(bpcVar);
        e21.t(view.getContext(), Uri.parse(bpcVar.url), true, false, false, null, null, false, gj7.w1(b6f.w0).r4.Q2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            n41 n41Var = this.bulletin;
            if (n41Var != null) {
                n41Var.b();
                return;
            }
            return;
        }
        if (!b6f.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        n41 n41Var2 = this.bulletin;
        if (n41Var2 != null) {
            n41Var2.b();
            this.bulletin = null;
        }
        gj7.w1(this.currentAccount).o0(true);
        this.bulletinFactory.c(ki6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(n41 n41Var, bpc bpcVar) {
        n41 n41Var2 = this.bulletin;
        if (n41Var2 == null || n41Var2 != n41Var) {
            return;
        }
        n41Var2.j = (bpcVar.max_display_duration - bpcVar.min_display_duration) * 1000;
        n41Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(n41 n41Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, bpc bpcVar, Boolean bool) {
        n41 n41Var2 = this.bulletin;
        if (n41Var2 == null || n41Var2 != n41Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            nm.r(runnable);
            return;
        }
        nm.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (bpcVar.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (bpcVar.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            n41 n41Var3 = this.bulletin;
            if (n41Var3 != null) {
                n41Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            nm.i3(runnable, j2);
            return;
        }
        n41 n41Var4 = this.bulletin;
        n41Var4.j = (int) j3;
        n41Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(n41 n41Var, boolean[] zArr) {
        n41 n41Var2 = this.bulletin;
        if (n41Var2 == null || n41Var2 != n41Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        g16 g16Var = this.currentMenu;
        if (g16Var != null) {
            g16Var.v();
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
    public void lambda$show$7(g16 g16Var, bpc bpcVar, Context context, View view) {
        g16Var.v();
        logSponsoredClicked(bpcVar);
        e21.t(context, Uri.parse(bpcVar.url), true, false, false, null, null, false, gj7.w1(this.currentAccount).r4.Q2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(bpc bpcVar, View view) {
        nm.g(bpcVar.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(bpc bpcVar, View view) {
        nm.g(bpcVar.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(lt8 lt8Var) {
        if (lt8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (b6f.h(this.currentAccount).p() && gj7.w1(this.currentAccount).N2()) {
            return;
        }
        this.loading = true;
        g0e g0eVar = new g0e();
        g0eVar.peer = gj7.w1(this.currentAccount).n1(this.dialogId);
        g0eVar.flags |= 1;
        g0eVar.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(g0eVar, new kpa(this, (byte) 22));
    }

    public static VideoAds make(int i, long j, int i2, u41 u41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, u41Var, videoAdsCache);
    }

    private void schedule() {
        nm.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        nm.i3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final bpc bpcVar = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        n41 n41Var = this.bulletin;
        if (n41Var != null) {
            n41Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        wie wieVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, wieVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // s31
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, s31, tie
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(bpcVar.title);
        hua huaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = aje.xi;
        huaVar.i(new AdOptionsDrawable(X2, aje.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(bpcVar.message);
        TLRPC.MessageMedia messageMedia = bpcVar.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, yt5.b(bpcVar.media.document), yt5.c(og4.y(document.thumbs, 48, false, null, false), bpcVar.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = og4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, yt5.i(y, bpcVar.media.photo), yt5.i(og4.y(bpcVar.media.photo.sizes, 48, true, y, false), bpcVar.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = bpcVar.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = og4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, yt5.i(y2, bpcVar.photo), yt5.i(og4.y(bpcVar.photo.sizes, 48, true, y2, false), bpcVar.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, bpcVar.min_display_duration, bpcVar.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(aje.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new lde(this, closeDrawable, (byte) 14));
        final n41 b = this.bulletinFactory.b(adLayout, bpcVar.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final pdb pdbVar = new pdb(this, b, bpcVar, (byte) 26);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        d8f d8fVar = new d8f() { // from class: t9f
            @Override // d8f
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, pdbVar, jArr, currentTimeMillis, bpcVar, (Boolean) obj);
            }
        };
        nm.i3(pdbVar, bpcVar.min_display_duration * 1000);
        n41 n41Var2 = this.bulletin;
        n41Var2.s = false;
        n41Var2.w = new pdb(this, b, new boolean[1], (byte) 27);
        adLayout.titleTextView.setRightDrawableOnClick(new de5(this, b, bpcVar, X, wieVar, adLayout, d8fVar, (byte) 1));
        n41 n41Var3 = this.bulletin;
        lde ldeVar = new lde(this, bpcVar, (byte) 15);
        s31 s31Var = n41Var3.e;
        if (s31Var != null) {
            s31Var.setOnClickListener(ldeVar);
        }
        this.bulletin.j();
        logSponsoredShown(bpcVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        lt8 lt8Var = this.premiumSheet;
        if (lt8Var != null) {
            lt8Var.dismiss();
            this.premiumSheet = null;
        }
        lt8 lt8Var2 = new lt8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return nm.X(LaunchActivity.N1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e
            public Activity getParentActivity() {
                Activity X = nm.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.N1 : X;
            }
        }, 3, true);
        this.premiumSheet = lt8Var2;
        lt8Var2.m(new g7f((Object) this, (Object) lt8Var2, (byte) 2));
        lt8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        g16 g16Var = this.currentMenu;
        if (g16Var != null && g16Var.G()) {
            return true;
        }
        lt8 lt8Var = this.premiumSheet;
        return (lt8Var == null || lt8Var.L) ? false : true;
    }

    public void logSponsoredClicked(bpc bpcVar) {
        if (bpcVar == null) {
            return;
        }
        wvd wvdVar = new wvd();
        wvdVar.random_id = bpcVar.random_id;
        wvdVar.media = false;
        wvdVar.fullscreen = false;
        boolean z = y21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(wvdVar, null);
    }

    public void logSponsoredShown(bpc bpcVar) {
        if (bpcVar == null) {
            return;
        }
        m4e m4eVar = new m4e();
        m4eVar.random_id = bpcVar.random_id;
        boolean z = y21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(m4eVar, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            nm.r(this.showRunnable);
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
        g16 g16Var = this.currentMenu;
        if (g16Var != null) {
            g16Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        nm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class AdLayout extends j31 {
        public final ImageView buttonView;
        public final cg0 imageView;
        private final LinearLayout linearLayout;
        public final kd6 subtitleTextView;
        public final hua titleTextView;

        public AdLayout(Context context, wie wieVar) {
            super(context, wieVar);
            setBackground(getThemedColor(aje.oj));
            cg0 cg0Var = new cg0(context);
            this.imageView = cg0Var;
            cg0Var.setRoundRadius(nm.M(48.0f));
            addView(cg0Var, nqh.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = aje.qj;
            getThemedColor(i);
            int i2 = aje.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, nqh.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            hua huaVar = new hua(context);
            this.titleTextView = huaVar;
            huaVar.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            cke.W(huaVar, i, wieVar);
            huaVar.setTextSize(14);
            huaVar.setTypeface(nm.o());
            linearLayout.addView(huaVar);
            kd6 kd6Var = new kd6(context, null);
            this.subtitleTextView = kd6Var;
            kd6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            cke.X(kd6Var, i, wieVar);
            cke.G(kd6Var, i2, wieVar);
            kd6Var.setTypeface(Typeface.SANS_SERIF);
            kd6Var.setTextSize(1, 13.0f);
            linearLayout.addView(kd6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = aje.xi;
            wu9 d0 = aje.d0(aje.q1(0.15f, getThemedColor(i3)), 7, -1);
            yje K = cke.K(0.15f, i3);
            imageView.setBackground(d0);
            cke.j(imageView, d0, null, K, wieVar);
            addView(imageView, nqh.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // s31
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(nqh.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // s31
        public void onShow() {
            super.onShow();
        }

        @Override // s31, tie
        public void addColorKeys(HashSet hashSet) {
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final qfe text = new qfe(ki6.M0(2131744711, null), 11.0f, nm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = h50.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = nm.P;
            rectF.set(getBounds());
            rectF.left += nm.M(4.0f);
            this.backgroundPaint.setColor(aje.q1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + nm.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - nm.M(12.99f), getBounds().centerY() - nm.M(5.665f), getBounds().right - nm.M(1.66f), nm.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return nm.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + nm.M(4.0f) + nm.M(18.0f));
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
