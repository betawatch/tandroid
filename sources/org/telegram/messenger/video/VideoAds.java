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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private w41 bulletin;
    private d51 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private y56 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private m09 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new pxc(this, 1);

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final hn showCrossAnimated;
        private final hn showTimerAnimated;
        private final long startTime;
        private final jo timer;
        private final hn timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            jo joVar = new jo(false, true, true);
            this.timer = joVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = v18.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            joVar.setCallback(view);
            joVar.b = 17;
            joVar.w(cm.M(12.0f));
            joVar.x(cm.q1("fonts/num.otf"));
            joVar.N = cm.q.x;
            joVar.u(-1);
            i83 i83Var = i83.h;
            this.showCrossAnimated = new hn(view, 0L, 420L, i83Var);
            this.showTimerAnimated = new hn(view, 0L, 420L, i83Var);
            this.timerScaleAnimated = new hn(view, 0L, 420L, i83Var);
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
            jo joVar = this.timer;
            joVar.C = (int) (this.alpha * d);
            joVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(cm.M(2.0f));
            RectF rectF = cm.P;
            rectF.set(centerX - cm.M(9.0f), centerY - cm.M(9.0f), cm.M(9.0f) + centerX, cm.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float d2 = this.showCrossAnimated.d((1.0f - f) * 360.0f > 75.0f);
            float U1 = cm.U1(centerX, cm.M(8.0f) + centerX, d);
            float U12 = cm.U1(centerY, centerY - cm.M(8.0f), d);
            float U13 = cm.U1(0.35f, 1.0f, d2) * cm.X1(d, cm.M(5.0f), cm.M(3.0f));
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
            return cm.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return cm.M(24.0f);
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

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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

    private VideoAds(int i, long j, int i2, d51 d51Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(d51Var);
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

    private void init(d51 d51Var) {
        this.bulletinFactory = d51Var;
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
                ep7.s1(this.currentAccount).k4(tL_messages_sponsoredMessages.users, false);
                ep7.s1(this.currentAccount).d4(tL_messages_sponsoredMessages.chats, false);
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
        cm.f3(new nic((Object) this, (Object) tLObject, (byte) 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        cm.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(y56 y56Var) {
        if (!ztc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        y56Var.v();
        w41 w41Var = this.bulletin;
        if (w41Var != null) {
            w41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(on6.M0(2131754481, null)).j();
        ep7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, y56 y56Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        d51 d51Var = this.bulletinFactory;
        x93 x93Var = new x93();
        pxc pxcVar = new pxc(this, (byte) 0);
        Objects.requireNonNull(y56Var);
        aq1 aq1Var = new aq1(y56Var, (byte) 8);
        int i2 = or9.u1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new cc5(context, x93Var, j, bArr, aq1Var, d51Var, pxcVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(y56 y56Var) {
        if (!ztc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        y56Var.v();
        w41 w41Var = this.bulletin;
        if (w41Var != null) {
            w41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(on6.M0(2131754481, null)).j();
        ep7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(yvc yvcVar) {
        yvcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + ep7.s1(r21.currentAccount).S2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(w41 w41Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, f6c f6cVar, AdLayout adLayout, yvc yvcVar, View view) {
        ViewGroup viewGroup;
        x93 x93Var;
        Context context2;
        int i;
        w41 w41Var2 = this.bulletin;
        if (w41Var2 == null || w41Var2 != w41Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) w41Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        x93 x93Var2 = new x93();
        final y56 y56Var = new y56(viewGroup, x93Var2, this.bulletin.e, true, false, false);
        y56Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = y56Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        y56Var.P = true;
        y56Var.s = (short) 0;
        y56Var.t = false;
        y56Var.Q = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            x93Var = x93Var2;
            if (!ztc.h(this.currentAccount).p() && !ep7.s1(this.currentAccount).N3() && !tL_sponsoredMessage.can_report) {
                final byte b = 1;
                y56Var.b(R.drawable.msg_block2, on6.M0(2131749008, null), new Runnable(this) { // from class: oxc
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        y56 y56Var2 = y56Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$15(y56Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(y56Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                y56Var.b(R.drawable.msg_info, on6.M0(2131754939, null), new nic((Object) context2, (Object) x93Var, (byte) 27), false);
                String M0 = on6.M0(2131745838, null);
                r9b r9bVar = new r9b((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) y56Var, (byte) 25);
                y56Var = y56Var;
                y56Var.b(R.drawable.msg_block2, M0, r9bVar, false);
                if (!ep7.s1(this.currentAccount).N3()) {
                    y56Var.k();
                    final byte b2 = 0;
                    y56Var.b(R.drawable.msg_cancel, on6.M0(2131745926, null), new Runnable(this) { // from class: oxc
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            y56 y56Var2 = y56Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$15(y56Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(y56Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (y56Var.A() <= 0) {
                this.currentMenu = y56Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                yvcVar.a(Boolean.TRUE);
                y56Var.p = new nic((Object) this, (Object) yvcVar, (byte) 26);
                y56Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        y56 M = y56Var.M();
        x93Var = x93Var2;
        c8 c8Var = new c8(0, x93Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(on6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(on6.a0 ? 0 : cm.M(40.0f), 0, on6.a0 ? cm.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new lp1(y56Var, (byte) 3));
        M.r(c8Var, zdf.o(-1, -2));
        M.r(new l8(context2, x93Var), zdf.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(cm.K0(str2, false), ep7.s1(this.currentAccount).S2)) {
            TextView textView = new TextView(context2);
            m7c.X(textView, j6c.Rc, x93Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(cm.M(18.0f), cm.M(10.0f), cm.M(18.0f), cm.M(10.0f));
            textView.setMaxWidth(cm.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(l21.x(parse, null, null, l21.a(parse.getHost()), null));
            int i2 = j6c.C5;
            w2a V = j6c.V(j6c.u0(i2, x93Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            i7c M2 = m7c.M(i2);
            textView.setBackground(V);
            m7c.j(textView, V, null, M2, x93Var);
            textView.setOnClickListener(new xg((Object) this, (Object) y56Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 18));
            textView.setOnLongClickListener(new au(tL_sponsoredMessage, (byte) 20));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            m7c.X(textView2, j6c.y8, x93Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(cm.M(18.0f), cm.M(10.0f), cm.M(18.0f), cm.M(10.0f));
            textView2.setMaxWidth(cm.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = j6c.C5;
            w2a V2 = j6c.V(j6c.u0(i3, x93Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            i7c M3 = m7c.M(i3);
            textView2.setBackground(V2);
            m7c.j(textView2, V2, null, M3, x93Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: rxc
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
            m7c.X(textView3, j6c.y8, x93Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(cm.M(18.0f), cm.M(10.0f), cm.M(18.0f), cm.M(10.0f));
            textView3.setMaxWidth(cm.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = j6c.C5;
            w2a V3 = j6c.V(j6c.u0(i4, f6cVar), 0, 6);
            i7c M4 = m7c.M(i4);
            textView3.setBackground(V3);
            m7c.j(textView3, V3, null, M4, f6cVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: rxc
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
                m7c.h(j6c.X6, x93Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = zdf.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, zdf.o(i, -2));
        }
        y56Var.b(R.drawable.msg_channel, on6.M0(2131744772, null), new t20(y56Var, M, (byte) 13), false);
        if (!ztc.h(this.currentAccount).p()) {
            final byte b5 = 1;
            y56Var.b(R.drawable.msg_block2, on6.M0(2131749008, null), new Runnable(this) { // from class: oxc
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    y56 y56Var2 = y56Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$15(y56Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(y56Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (y56Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        l21.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, ep7.s1(ztc.w0).q4.K2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            w41 w41Var = this.bulletin;
            if (w41Var != null) {
                w41Var.b();
                return;
            }
            return;
        }
        if (!ztc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        w41 w41Var2 = this.bulletin;
        if (w41Var2 != null) {
            w41Var2.b();
            this.bulletin = null;
        }
        ep7.s1(this.currentAccount).n0(true);
        this.bulletinFactory.c(on6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(w41 w41Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        w41 w41Var2 = this.bulletin;
        if (w41Var2 == null || w41Var2 != w41Var) {
            return;
        }
        w41Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
        w41Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(w41 w41Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        w41 w41Var2 = this.bulletin;
        if (w41Var2 == null || w41Var2 != w41Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            cm.r(runnable);
            return;
        }
        cm.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            w41 w41Var3 = this.bulletin;
            if (w41Var3 != null) {
                w41Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            cm.g3(runnable, j2);
            return;
        }
        w41 w41Var4 = this.bulletin;
        w41Var4.j = (int) j3;
        w41Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(w41 w41Var, boolean[] zArr) {
        w41 w41Var2 = this.bulletin;
        if (w41Var2 == null || w41Var2 != w41Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        y56 y56Var = this.currentMenu;
        if (y56Var != null) {
            y56Var.v();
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
    public void lambda$show$7(y56 y56Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        y56Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        l21.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, ep7.s1(this.currentAccount).q4.K2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        cm.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        cm.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(m09 m09Var) {
        if (m09Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (ztc.h(this.currentAccount).p() && ep7.s1(this.currentAccount).J2()) {
            return;
        }
        this.loading = true;
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = ep7.s1(this.currentAccount).j1(this.dialogId);
        tL_messages_getSponsoredMessages.flags |= 1;
        tL_messages_getSponsoredMessages.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new u2a(this, (byte) 26));
    }

    public static VideoAds make(int i, long j, int i2, d51 d51Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, d51Var, videoAdsCache);
    }

    private void schedule() {
        cm.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        cm.g3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        w41 w41Var = this.bulletin;
        if (w41Var != null) {
            w41Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        f6c f6cVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, f6cVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // a41
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, a41, c6c
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        t3b t3bVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = j6c.xi;
        t3bVar.i(new AdOptionsDrawable(X2, j6c.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, qy5.b(tL_sponsoredMessage.media.document), qy5.c(kj4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = kj4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, qy5.i(x, tL_sponsoredMessage.media.photo), qy5.i(kj4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = kj4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, qy5.i(x2, tL_sponsoredMessage.photo), qy5.i(kj4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(j6c.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new n0c(this, closeDrawable, (byte) 14));
        final w41 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final hsb hsbVar = new hsb(this, b, tL_sponsoredMessage, (byte) 21);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        yvc yvcVar = new yvc() { // from class: qxc
            @Override // yvc
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, hsbVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        cm.g3(hsbVar, tL_sponsoredMessage.min_display_duration * 1000);
        w41 w41Var2 = this.bulletin;
        w41Var2.s = false;
        w41Var2.w = new hsb(this, b, new boolean[1], (byte) 22);
        adLayout.titleTextView.setRightDrawableOnClick(new ih5(this, b, tL_sponsoredMessage, X, f6cVar, adLayout, yvcVar, (byte) 1));
        w41 w41Var3 = this.bulletin;
        n0c n0cVar = new n0c(this, tL_sponsoredMessage, (byte) 15);
        a41 a41Var = w41Var3.e;
        if (a41Var != null) {
            a41Var.setOnClickListener(n0cVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        m09 m09Var = this.premiumSheet;
        if (m09Var != null) {
            m09Var.dismiss();
            this.premiumSheet = null;
        }
        m09 m09Var2 = new m09(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return cm.X(LaunchActivity.L1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e, n26
            public Activity getParentActivity() {
                Activity X = cm.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.L1 : X;
            }
        }, 3, true);
        this.premiumSheet = m09Var2;
        m09Var2.m(new nic((Object) this, (Object) m09Var2, (byte) 24));
        m09Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        y56 y56Var = this.currentMenu;
        if (y56Var != null && y56Var.G()) {
            return true;
        }
        m09 m09Var = this.premiumSheet;
        return (m09Var == null || m09Var.L) ? false : true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
        tL_messages_clickSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        tL_messages_clickSponsoredMessage.media = false;
        tL_messages_clickSponsoredMessage.fullscreen = false;
        boolean z = g31.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = g31.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            cm.r(this.showRunnable);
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
        y56 y56Var = this.currentMenu;
        if (y56Var != null) {
            y56Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        cm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class AdLayout extends r31 {
        public final ImageView buttonView;
        public final xf0 imageView;
        private final LinearLayout linearLayout;
        public final mi6 subtitleTextView;
        public final t3b titleTextView;

        public AdLayout(Context context, f6c f6cVar) {
            super(context, f6cVar);
            setBackground(getThemedColor(j6c.oj));
            xf0 xf0Var = new xf0(context);
            this.imageView = xf0Var;
            xf0Var.setRoundRadius(cm.M(48.0f));
            addView(xf0Var, zdf.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = j6c.qj;
            getThemedColor(i);
            int i2 = j6c.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, zdf.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            t3b t3bVar = new t3b(context);
            this.titleTextView = t3bVar;
            t3bVar.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            m7c.W(t3bVar, i, f6cVar);
            t3bVar.setTextSize(14);
            t3bVar.setTypeface(cm.o());
            linearLayout.addView(t3bVar);
            mi6 mi6Var = new mi6(context, null);
            this.subtitleTextView = mi6Var;
            mi6Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            m7c.X(mi6Var, i, f6cVar);
            m7c.G(mi6Var, i2, f6cVar);
            mi6Var.setTypeface(Typeface.SANS_SERIF);
            mi6Var.setTextSize(1, 13.0f);
            linearLayout.addView(mi6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = j6c.xi;
            w2a c0 = j6c.c0(j6c.p1(0.15f, getThemedColor(i3)), 7, -1);
            i7c K = m7c.K(0.15f, i3);
            imageView.setBackground(c0);
            m7c.j(imageView, c0, null, K, f6cVar);
            addView(imageView, zdf.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // a41
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(zdf.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // a41
        public void onShow() {
            super.onShow();
        }

        @Override // a41, c6c
        public void addColorKeys(HashSet hashSet) {
        }
    }

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final y2c text = new y2c(on6.M0(2131744782, null), 11.0f, cm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = y40.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = cm.P;
            rectF.set(getBounds());
            rectF.left += cm.M(4.0f);
            this.backgroundPaint.setColor(j6c.p1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + cm.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - cm.M(12.99f), getBounds().centerY() - cm.M(5.665f), getBounds().right - cm.M(1.66f), cm.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return cm.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + cm.M(4.0f) + cm.M(18.0f));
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
