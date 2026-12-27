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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private q51 bulletin;
    private x51 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private y66 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private w19 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new hje(this, 1);

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
            this.alpha = e38.d4;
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
            d93 d93Var = d93.h;
            this.showCrossAnimated = new go(view, 0L, 420L, d93Var);
            this.showTimerAnimated = new go(view, 0L, 420L, d93Var);
            this.timerScaleAnimated = new go(view, 0L, 420L, d93Var);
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

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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

    private VideoAds(int i, long j, int i2, x51 x51Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(x51Var);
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

    private void init(x51 x51Var) {
        this.bulletinFactory = x51Var;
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
                kq7.w1(this.currentAccount).q4(tL_messages_sponsoredMessages.users, false);
                kq7.w1(this.currentAccount).j4(tL_messages_sponsoredMessages.chats, false);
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
        an.h3(new mge(this, tLObject, (byte) 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        an.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(y66 y66Var) {
        if (!mfe.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        y66Var.v();
        q51 q51Var = this.bulletin;
        if (q51Var != null) {
            q51Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(qo6.M0(2131754481, null)).j();
        kq7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, y66 y66Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        x51 x51Var = this.bulletinFactory;
        ta3 ta3Var = new ta3();
        hje hjeVar = new hje(this, (byte) 0);
        Objects.requireNonNull(y66Var);
        sq1 sq1Var = new sq1(y66Var, (byte) 9);
        int i2 = zs9.u1;
        if (context == null) {
            return;
        }
        dad dadVar = new dad();
        byte[] bArr = tL_sponsoredMessage.random_id;
        dadVar.random_id = bArr;
        dadVar.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(dadVar, new gd5(context, ta3Var, j, bArr, sq1Var, x51Var, hjeVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(y66 y66Var) {
        if (!mfe.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        y66Var.v();
        q51 q51Var = this.bulletin;
        if (q51Var != null) {
            q51Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(qo6.M0(2131754481, null)).j();
        kq7.w1(this.currentAccount).o0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(qhe qheVar) {
        qheVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
    
        if (r4.startsWith("https://" + kq7.w1(r22.currentAccount).S2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(q51 q51Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, krd krdVar, AdLayout adLayout, qhe qheVar, View view) {
        ViewGroup viewGroup;
        ta3 ta3Var;
        Context context2;
        int i;
        q51 q51Var2 = this.bulletin;
        if (q51Var2 == null || q51Var2 != q51Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) q51Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        ta3 ta3Var2 = new ta3();
        final y66 y66Var = new y66(viewGroup, ta3Var2, this.bulletin.e, true, false, false);
        y66Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = y66Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        y66Var.P = true;
        y66Var.s = (short) 0;
        y66Var.t = false;
        y66Var.Q = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            ta3Var = ta3Var2;
            if (!mfe.h(this.currentAccount).p() && !kq7.w1(this.currentAccount).T3() && !tL_sponsoredMessage.can_report) {
                final byte b = 1;
                y66Var.b(R.drawable.msg_block2, qo6.M0(2131748965, null), new Runnable(this) { // from class: gje
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        y66 y66Var2 = y66Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$15(y66Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(y66Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                y66Var.b(R.drawable.msg_info, qo6.M0(2131754939, null), new mge(context2, ta3Var, (byte) 8), false);
                String M0 = qo6.M0(2131745796, null);
                nbb nbbVar = new nbb((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) y66Var, (byte) 26);
                y66Var = y66Var;
                y66Var.b(R.drawable.msg_block2, M0, nbbVar, false);
                if (!kq7.w1(this.currentAccount).T3()) {
                    y66Var.k();
                    final byte b2 = 0;
                    y66Var.b(R.drawable.msg_cancel, qo6.M0(2131745884, null), new Runnable(this) { // from class: gje
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            y66 y66Var2 = y66Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$15(y66Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(y66Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (y66Var.A() <= 0) {
                this.currentMenu = y66Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                qheVar.a(Boolean.TRUE);
                y66Var.p = new mge(this, qheVar, (byte) 7);
                y66Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        y66 M = y66Var.M();
        ta3Var = ta3Var2;
        c8 c8Var = new c8(0, ta3Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(qo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(qo6.a0 ? 0 : an.M(40.0f), 0, qo6.a0 ? an.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new dq1(y66Var, (byte) 3));
        M.r(c8Var, tzg.o(-1, -2));
        M.r(new l8(context2, ta3Var), tzg.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(an.L0(str2, false), kq7.w1(this.currentAccount).S2)) {
            TextView textView = new TextView(context2);
            qsd.X(textView, ord.Rc, ta3Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
            textView.setMaxWidth(an.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(g31.x(parse, null, null, g31.a(parse.getHost()), null));
            int i2 = ord.C5;
            e4a W = ord.W(ord.u0(i2, ta3Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            msd M2 = qsd.M(i2);
            textView.setBackground(W);
            qsd.j(textView, W, null, M2, ta3Var);
            textView.setOnClickListener(new wh((Object) this, (Object) y66Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 18));
            textView.setOnLongClickListener(new yu(tL_sponsoredMessage, (byte) 20));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            qsd.X(textView2, ord.y8, ta3Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
            textView2.setMaxWidth(an.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = ord.C5;
            e4a W2 = ord.W(ord.u0(i3, ta3Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            msd M3 = qsd.M(i3);
            textView2.setBackground(W2);
            qsd.j(textView2, W2, null, M3, ta3Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: jje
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
            qsd.X(textView3, ord.y8, ta3Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(10.0f));
            textView3.setMaxWidth(an.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = ord.C5;
            e4a W3 = ord.W(ord.u0(i4, krdVar), 0, 6);
            msd M4 = qsd.M(i4);
            textView3.setBackground(W3);
            qsd.j(textView3, W3, null, M4, krdVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: jje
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
                qsd.h(ord.X6, ta3Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = tzg.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, tzg.o(i, -2));
        }
        y66Var.b(R.drawable.msg_channel, qo6.M0(2131744701, null), new s30(y66Var, M, (byte) 13), false);
        if (!mfe.h(this.currentAccount).p()) {
            final byte b5 = 1;
            y66Var.b(R.drawable.msg_block2, qo6.M0(2131748965, null), new Runnable(this) { // from class: gje
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    y66 y66Var2 = y66Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$15(y66Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(y66Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (y66Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        g31.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, kq7.w1(mfe.w0).r4.R2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            q51 q51Var = this.bulletin;
            if (q51Var != null) {
                q51Var.b();
                return;
            }
            return;
        }
        if (!mfe.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        q51 q51Var2 = this.bulletin;
        if (q51Var2 != null) {
            q51Var2.b();
            this.bulletin = null;
        }
        kq7.w1(this.currentAccount).o0(true);
        this.bulletinFactory.c(qo6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(q51 q51Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        q51 q51Var2 = this.bulletin;
        if (q51Var2 == null || q51Var2 != q51Var) {
            return;
        }
        q51Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
        q51Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(q51 q51Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        q51 q51Var2 = this.bulletin;
        if (q51Var2 == null || q51Var2 != q51Var || bool.booleanValue() == zArr[0]) {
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
            q51 q51Var3 = this.bulletin;
            if (q51Var3 != null) {
                q51Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            an.i3(runnable, j2);
            return;
        }
        q51 q51Var4 = this.bulletin;
        q51Var4.j = (int) j3;
        q51Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(q51 q51Var, boolean[] zArr) {
        q51 q51Var2 = this.bulletin;
        if (q51Var2 == null || q51Var2 != q51Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        y66 y66Var = this.currentMenu;
        if (y66Var != null) {
            y66Var.v();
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
    public void lambda$show$7(y66 y66Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        y66Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        g31.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, kq7.w1(this.currentAccount).r4.R2.f, false, false);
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
    public /* synthetic */ void lambda$showPremium$19(w19 w19Var) {
        if (w19Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (mfe.h(this.currentAccount).p() && kq7.w1(this.currentAccount).N2()) {
            return;
        }
        this.loading = true;
        i8d i8dVar = new i8d();
        i8dVar.peer = kq7.w1(this.currentAccount).n1(this.dialogId);
        i8dVar.flags |= 1;
        i8dVar.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(i8dVar, new sja(this, (byte) 23));
    }

    public static VideoAds make(int i, long j, int i2, x51 x51Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, x51Var, videoAdsCache);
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
        q51 q51Var = this.bulletin;
        if (q51Var != null) {
            q51Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        krd krdVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, krdVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // u41
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, u41, hrd
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        i5b i5bVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = ord.xi;
        i5bVar.i(new AdOptionsDrawable(X2, ord.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, oz5.b(tL_sponsoredMessage.media.document), oz5.c(hk4.y(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = hk4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, oz5.i(y, tL_sponsoredMessage.media.photo), oz5.i(hk4.y(tL_sponsoredMessage.media.photo.sizes, 48, true, y, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = hk4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, oz5.i(y2, tL_sponsoredMessage.photo), oz5.i(hk4.y(tL_sponsoredMessage.photo.sizes, 48, true, y2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(ord.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new tld(this, closeDrawable, (byte) 14));
        final q51 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final yob yobVar = new yob((Object) this, (Object) b, (Object) tL_sponsoredMessage, (byte) 27);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        qhe qheVar = new qhe() { // from class: ije
            @Override // qhe
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, yobVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        an.i3(yobVar, tL_sponsoredMessage.min_display_duration * 1000);
        q51 q51Var2 = this.bulletin;
        q51Var2.s = false;
        q51Var2.w = new yob((Object) this, (Object) b, (Object) new boolean[1], (byte) 28);
        adLayout.titleTextView.setRightDrawableOnClick(new gi5(this, b, tL_sponsoredMessage, X, krdVar, adLayout, qheVar, (byte) 1));
        q51 q51Var3 = this.bulletin;
        tld tldVar = new tld(this, tL_sponsoredMessage, (byte) 15);
        u41 u41Var = q51Var3.e;
        if (u41Var != null) {
            u41Var.setOnClickListener(tldVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        w19 w19Var = this.premiumSheet;
        if (w19Var != null) {
            w19Var.dismiss();
            this.premiumSheet = null;
        }
        w19 w19Var2 = new w19(new e() { // from class: org.telegram.messenger.video.VideoAds.2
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
        this.premiumSheet = w19Var2;
        w19Var2.m(new mge(this, w19Var2, (byte) 5));
        w19Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        y66 y66Var = this.currentMenu;
        if (y66Var != null && y66Var.G()) {
            return true;
        }
        w19 w19Var = this.premiumSheet;
        return (w19Var == null || w19Var.L) ? false : true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        u3d u3dVar = new u3d();
        u3dVar.random_id = tL_sponsoredMessage.random_id;
        u3dVar.media = false;
        u3dVar.fullscreen = false;
        boolean z = a41.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(u3dVar, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        ocd ocdVar = new ocd();
        ocdVar.random_id = tL_sponsoredMessage.random_id;
        boolean z = a41.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ocdVar, null);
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
        y66 y66Var = this.currentMenu;
        if (y66Var != null) {
            y66Var.v();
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

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final eod text = new eod(qo6.M0(2131744711, null), 11.0f, an.o());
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
            this.backgroundPaint.setColor(ord.q1(this.alpha * 0.2f, this.color));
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

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    /* loaded from: classes3.dex */
    public static class AdLayout extends l41 {
        public final ImageView buttonView;
        public final vg0 imageView;
        private final LinearLayout linearLayout;
        public final pj6 subtitleTextView;
        public final i5b titleTextView;

        public AdLayout(Context context, krd krdVar) {
            super(context, krdVar);
            setBackground(getThemedColor(ord.oj));
            vg0 vg0Var = new vg0(context);
            this.imageView = vg0Var;
            vg0Var.setRoundRadius(an.M(48.0f));
            addView(vg0Var, tzg.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = ord.qj;
            getThemedColor(i);
            int i2 = ord.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, tzg.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            i5b i5bVar = new i5b(context);
            this.titleTextView = i5bVar;
            i5bVar.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            qsd.W(i5bVar, i, krdVar);
            i5bVar.setTextSize(14);
            i5bVar.setTypeface(an.o());
            linearLayout.addView(i5bVar);
            pj6 pj6Var = new pj6(context, null);
            this.subtitleTextView = pj6Var;
            pj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            qsd.X(pj6Var, i, krdVar);
            qsd.G(pj6Var, i2, krdVar);
            pj6Var.setTypeface(Typeface.SANS_SERIF);
            pj6Var.setTextSize(1, 13.0f);
            linearLayout.addView(pj6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = ord.xi;
            e4a d0 = ord.d0(ord.q1(0.15f, getThemedColor(i3)), 7, -1);
            msd K = qsd.K(0.15f, i3);
            imageView.setBackground(d0);
            qsd.j(imageView, d0, null, K, krdVar);
            addView(imageView, tzg.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // u41
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(tzg.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // u41
        public void onShow() {
            super.onShow();
        }

        @Override // u41, hrd
        public void addColorKeys(HashSet hashSet) {
        }
    }
}
