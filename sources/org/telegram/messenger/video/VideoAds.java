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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private p51 bulletin;
    private w51 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private w66 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private w09 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new she(this, 1);

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final go showCrossAnimated;
        private final go showTimerAnimated;
        private final long startTime;
        private final hp timer;
        private final go timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            hp hpVar = new hp(false, true, true);
            this.timer = hpVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = q28.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            hpVar.setCallback(view);
            hpVar.b = 17;
            hpVar.w(an.M(12.0f));
            hpVar.x(an.r1("fonts/num.otf"));
            hpVar.N = an.q.x;
            hpVar.u(-1);
            c93 c93Var = c93.h;
            this.showCrossAnimated = new go(view, 0L, 420L, c93Var);
            this.showTimerAnimated = new go(view, 0L, 420L, c93Var);
            this.timerScaleAnimated = new go(view, 0L, 420L, c93Var);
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
            hp hpVar = this.timer;
            hpVar.C = (int) (this.alpha * e);
            hpVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * e));
            this.paint.setStrokeWidth(an.M(2.0f));
            RectF rectF = an.P;
            rectF.set(centerX - an.M(9.0f), centerY - an.M(9.0f), an.M(9.0f) + centerX, an.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float e2 = this.showCrossAnimated.e((1.0f - f) * 360.0f > 75.0f);
            float V1 = an.V1(centerX, an.M(8.0f) + centerX, e);
            float V12 = an.V1(centerY, centerY - an.M(8.0f), e);
            float V13 = an.V1(0.35f, 1.0f, e2) * an.Y1(e, an.M(5.0f), an.M(3.0f));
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
            return an.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return an.M(24.0f);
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

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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

    private VideoAds(int i, long j, int i2, w51 w51Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(w51Var);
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

    private void init(w51 w51Var) {
        this.bulletinFactory = w51Var;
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
                wp7.w1(this.currentAccount).q4(tL_messages_sponsoredMessages.users, false);
                wp7.w1(this.currentAccount).j4(tL_messages_sponsoredMessages.chats, false);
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
        an.h3(new hfe((Object) this, (Object) tLObject, (byte) 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        an.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(w66 w66Var) {
        if (!aee.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        w66Var.v();
        p51 p51Var = this.bulletin;
        if (p51Var != null) {
            p51Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(oo6.M0(2131754481, null)).j();
        wp7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, w66 w66Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        w51 w51Var = this.bulletinFactory;
        sa3 sa3Var = new sa3();
        she sheVar = new she(this, (byte) 0);
        Objects.requireNonNull(w66Var);
        rq1 rq1Var = new rq1(w66Var, (byte) 9);
        int i2 = as9.u1;
        if (context == null) {
            return;
        }
        t8d t8dVar = new t8d();
        byte[] bArr = tL_sponsoredMessage.random_id;
        t8dVar.random_id = bArr;
        t8dVar.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(t8dVar, new fd5(context, sa3Var, j, bArr, rq1Var, w51Var, sheVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(w66 w66Var) {
        if (!aee.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        w66Var.v();
        p51 p51Var = this.bulletin;
        if (p51Var != null) {
            p51Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(oo6.M0(2131754481, null)).j();
        wp7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(ege egeVar) {
        egeVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + wp7.w1(r21.currentAccount).S2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(p51 p51Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, bqd bqdVar, AdLayout adLayout, ege egeVar, View view) {
        ViewGroup viewGroup;
        sa3 sa3Var;
        Context context2;
        int i;
        p51 p51Var2 = this.bulletin;
        if (p51Var2 == null || p51Var2 != p51Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) p51Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        sa3 sa3Var2 = new sa3();
        final w66 w66Var = new w66(viewGroup, sa3Var2, this.bulletin.e, true, false, false);
        w66Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = w66Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        w66Var.P = true;
        w66Var.s = (short) 0;
        w66Var.t = false;
        w66Var.Q = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            sa3Var = sa3Var2;
            if (!aee.h(this.currentAccount).p() && !wp7.w1(this.currentAccount).T3() && !tL_sponsoredMessage.can_report) {
                final byte b = 1;
                w66Var.b(R.drawable.msg_block2, oo6.M0(2131748965, null), new Runnable(this) { // from class: rhe
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        w66 w66Var2 = w66Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$15(w66Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(w66Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                w66Var.b(R.drawable.msg_info, oo6.M0(2131754939, null), new hfe((Object) context2, (Object) sa3Var, (byte) 5), false);
                String M0 = oo6.M0(2131745796, null);
                nab nabVar = new nab((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) w66Var, (byte) 26);
                w66Var = w66Var;
                w66Var.b(R.drawable.msg_block2, M0, nabVar, false);
                if (!wp7.w1(this.currentAccount).T3()) {
                    w66Var.k();
                    final byte b2 = 0;
                    w66Var.b(R.drawable.msg_cancel, oo6.M0(2131745884, null), new Runnable(this) { // from class: rhe
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            w66 w66Var2 = w66Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$15(w66Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(w66Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (w66Var.A() <= 0) {
                this.currentMenu = w66Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                egeVar.a(Boolean.TRUE);
                w66Var.p = new hfe((Object) this, (Object) egeVar, (byte) 4);
                w66Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        w66 M = w66Var.M();
        sa3Var = sa3Var2;
        c8 c8Var = new c8(0, sa3Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(oo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(oo6.a0 ? 0 : an.M(40.0f), 0, oo6.a0 ? an.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new cq1(w66Var, (byte) 3));
        M.r(c8Var, hyg.o(-1, -2));
        M.r(new l8(context2, sa3Var), hyg.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(an.L0(str2, false), wp7.w1(this.currentAccount).S2)) {
            TextView textView = new TextView(context2);
            hrd.X(textView, fqd.Rc, sa3Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
            textView.setMaxWidth(an.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(f31.x(parse, null, null, f31.a(parse.getHost()), null));
            int i2 = fqd.C5;
            f3a W = fqd.W(fqd.u0(i2, sa3Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            drd M2 = hrd.M(i2);
            textView.setBackground(W);
            hrd.j(textView, W, null, M2, sa3Var);
            textView.setOnClickListener(new wh((Object) this, (Object) w66Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 18));
            textView.setOnLongClickListener(new yu(tL_sponsoredMessage, (byte) 20));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            hrd.X(textView2, fqd.y8, sa3Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
            textView2.setMaxWidth(an.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = fqd.C5;
            f3a W2 = fqd.W(fqd.u0(i3, sa3Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            drd M3 = hrd.M(i3);
            textView2.setBackground(W2);
            hrd.j(textView2, W2, null, M3, sa3Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: uhe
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
            hrd.X(textView3, fqd.y8, sa3Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
            textView3.setMaxWidth(an.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = fqd.C5;
            f3a W3 = fqd.W(fqd.u0(i4, bqdVar), 0, 6);
            drd M4 = hrd.M(i4);
            textView3.setBackground(W3);
            hrd.j(textView3, W3, null, M4, bqdVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: uhe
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
                hrd.h(fqd.X6, sa3Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = hyg.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, hyg.o(i, -2));
        }
        w66Var.b(R.drawable.msg_channel, oo6.M0(2131744701, null), new s30(w66Var, M, (byte) 13), false);
        if (!aee.h(this.currentAccount).p()) {
            final byte b5 = 1;
            w66Var.b(R.drawable.msg_block2, oo6.M0(2131748965, null), new Runnable(this) { // from class: rhe
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    w66 w66Var2 = w66Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$15(w66Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(w66Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (w66Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        f31.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, wp7.w1(aee.w0).r4.Q2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            p51 p51Var = this.bulletin;
            if (p51Var != null) {
                p51Var.b();
                return;
            }
            return;
        }
        if (!aee.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        p51 p51Var2 = this.bulletin;
        if (p51Var2 != null) {
            p51Var2.b();
            this.bulletin = null;
        }
        wp7.w1(this.currentAccount).o0(true);
        this.bulletinFactory.c(oo6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(p51 p51Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        p51 p51Var2 = this.bulletin;
        if (p51Var2 == null || p51Var2 != p51Var) {
            return;
        }
        p51Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
        p51Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(p51 p51Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        p51 p51Var2 = this.bulletin;
        if (p51Var2 == null || p51Var2 != p51Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            an.r(runnable);
            return;
        }
        an.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            p51 p51Var3 = this.bulletin;
            if (p51Var3 != null) {
                p51Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            an.i3(runnable, j2);
            return;
        }
        p51 p51Var4 = this.bulletin;
        p51Var4.j = (int) j3;
        p51Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(p51 p51Var, boolean[] zArr) {
        p51 p51Var2 = this.bulletin;
        if (p51Var2 == null || p51Var2 != p51Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        w66 w66Var = this.currentMenu;
        if (w66Var != null) {
            w66Var.v();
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
    public void lambda$show$7(w66 w66Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        w66Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        f31.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, wp7.w1(this.currentAccount).r4.Q2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        an.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        an.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(w09 w09Var) {
        if (w09Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (aee.h(this.currentAccount).p() && wp7.w1(this.currentAccount).N2()) {
            return;
        }
        this.loading = true;
        y6d y6dVar = new y6d();
        y6dVar.peer = wp7.w1(this.currentAccount).n1(this.dialogId);
        y6dVar.flags |= 1;
        y6dVar.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(y6dVar, new sia(this, (byte) 23));
    }

    public static VideoAds make(int i, long j, int i2, w51 w51Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, w51Var, videoAdsCache);
    }

    private void schedule() {
        an.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        an.i3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        p51 p51Var = this.bulletin;
        if (p51Var != null) {
            p51Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        bqd bqdVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, bqdVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // t41
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, t41, ypd
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        j4b j4bVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = fqd.xi;
        j4bVar.i(new AdOptionsDrawable(X2, fqd.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, mz5.b(tL_sponsoredMessage.media.document), mz5.c(gk4.y(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = gk4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, mz5.i(y, tL_sponsoredMessage.media.photo), mz5.i(gk4.y(tL_sponsoredMessage.media.photo.sizes, 48, true, y, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = gk4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, mz5.i(y2, tL_sponsoredMessage.photo), mz5.i(gk4.y(tL_sponsoredMessage.photo.sizes, 48, true, y2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(fqd.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new kkd(this, closeDrawable, (byte) 14));
        final p51 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final znb znbVar = new znb(this, b, tL_sponsoredMessage, (byte) 26);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        ege egeVar = new ege() { // from class: the
            @Override // ege
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, znbVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        an.i3(znbVar, tL_sponsoredMessage.min_display_duration * 1000);
        p51 p51Var2 = this.bulletin;
        p51Var2.s = false;
        p51Var2.w = new znb(this, b, new boolean[1], (byte) 27);
        adLayout.titleTextView.setRightDrawableOnClick(new ei5(this, b, tL_sponsoredMessage, X, bqdVar, adLayout, egeVar, (byte) 1));
        p51 p51Var3 = this.bulletin;
        kkd kkdVar = new kkd(this, tL_sponsoredMessage, (byte) 15);
        t41 t41Var = p51Var3.e;
        if (t41Var != null) {
            t41Var.setOnClickListener(kkdVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        w09 w09Var = this.premiumSheet;
        if (w09Var != null) {
            w09Var.dismiss();
            this.premiumSheet = null;
        }
        w09 w09Var2 = new w09(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return an.X(LaunchActivity.N1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e
            public Activity getParentActivity() {
                Activity X = an.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.N1 : X;
            }
        }, 3, true);
        this.premiumSheet = w09Var2;
        w09Var2.m(new hfe((Object) this, (Object) w09Var2, (byte) 2));
        w09Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        w66 w66Var = this.currentMenu;
        if (w66Var != null && w66Var.G()) {
            return true;
        }
        w09 w09Var = this.premiumSheet;
        return (w09Var == null || w09Var.L) ? false : true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        m2d m2dVar = new m2d();
        m2dVar.random_id = tL_sponsoredMessage.random_id;
        m2dVar.media = false;
        m2dVar.fullscreen = false;
        boolean z = z31.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(m2dVar, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        ebd ebdVar = new ebd();
        ebdVar.random_id = tL_sponsoredMessage.random_id;
        boolean z = z31.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ebdVar, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            an.r(this.showRunnable);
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
        w66 w66Var = this.currentMenu;
        if (w66Var != null) {
            w66Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        an.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final vmd text = new vmd(oo6.M0(2131744711, null), 11.0f, an.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = w50.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = an.P;
            rectF.set(getBounds());
            rectF.left += an.M(4.0f);
            this.backgroundPaint.setColor(fqd.q1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + an.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - an.M(12.99f), getBounds().centerY() - an.M(5.665f), getBounds().right - an.M(1.66f), an.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return an.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + an.M(4.0f) + an.M(18.0f));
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

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    /* loaded from: classes3.dex */
    public static class AdLayout extends k41 {
        public final ImageView buttonView;
        public final vg0 imageView;
        private final LinearLayout linearLayout;
        public final nj6 subtitleTextView;
        public final j4b titleTextView;

        public AdLayout(Context context, bqd bqdVar) {
            super(context, bqdVar);
            setBackground(getThemedColor(fqd.oj));
            vg0 vg0Var = new vg0(context);
            this.imageView = vg0Var;
            vg0Var.setRoundRadius(an.M(48.0f));
            addView(vg0Var, hyg.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = fqd.qj;
            getThemedColor(i);
            int i2 = fqd.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, hyg.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            j4b j4bVar = new j4b(context);
            this.titleTextView = j4bVar;
            j4bVar.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            hrd.W(j4bVar, i, bqdVar);
            j4bVar.setTextSize(14);
            j4bVar.setTypeface(an.o());
            linearLayout.addView(j4bVar);
            nj6 nj6Var = new nj6(context, null);
            this.subtitleTextView = nj6Var;
            nj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            hrd.X(nj6Var, i, bqdVar);
            hrd.G(nj6Var, i2, bqdVar);
            nj6Var.setTypeface(Typeface.SANS_SERIF);
            nj6Var.setTextSize(1, 13.0f);
            linearLayout.addView(nj6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = fqd.xi;
            f3a d0 = fqd.d0(fqd.q1(0.15f, getThemedColor(i3)), 7, -1);
            drd K = hrd.K(0.15f, i3);
            imageView.setBackground(d0);
            hrd.j(imageView, d0, null, K, bqdVar);
            addView(imageView, hyg.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // t41
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(hyg.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // t41
        public void onShow() {
            super.onShow();
        }

        @Override // t41, ypd
        public void addColorKeys(HashSet hashSet) {
        }
    }
}
