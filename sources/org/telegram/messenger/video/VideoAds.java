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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private h31 bulletin;
    private p31 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private ix5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private np8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new hjc(this, 1);

    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        private final lm showCrossAnimated;
        private final lm showTimerAnimated;
        private final long startTime;
        private final gn timer;
        private final lm timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            gn gnVar = new gn(false, true, true);
            this.timer = gnVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = nr7.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            gnVar.setCallback(view);
            gnVar.b = 17;
            gnVar.w(gl.M(12.0f));
            gnVar.x(gl.o1("fonts/num.otf"));
            gnVar.N = gl.q.x;
            gnVar.u(-1);
            q53 q53Var = q53.h;
            this.showCrossAnimated = new lm(view, 0L, 420L, q53Var);
            this.showTimerAnimated = new lm(view, 0L, 420L, q53Var);
            this.timerScaleAnimated = new lm(view, 0L, 420L, q53Var);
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
            gn gnVar = this.timer;
            gnVar.C = (int) (this.alpha * d);
            gnVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(gl.M(2.0f));
            RectF rectF = gl.P;
            rectF.set(centerX - gl.M(9.0f), centerY - gl.M(9.0f), gl.M(9.0f) + centerX, gl.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float d2 = this.showCrossAnimated.d((1.0f - f) * 360.0f > 75.0f);
            float S1 = gl.S1(centerX, gl.M(8.0f) + centerX, d);
            float S12 = gl.S1(centerY, centerY - gl.M(8.0f), d);
            float S13 = gl.S1(0.35f, 1.0f, d2) * gl.V1(d, gl.M(5.0f), gl.M(3.0f));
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
            return gl.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return gl.M(24.0f);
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

    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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

    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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

    private VideoAds(int i, long j, int i2, p31 p31Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(p31Var);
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

    private void init(p31 p31Var) {
        this.bulletinFactory = p31Var;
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
                fg7.s1(this.currentAccount).j4(tL_messages_sponsoredMessages.users, false);
                fg7.s1(this.currentAccount).c4(tL_messages_sponsoredMessages.chats, false);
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
        gl.d3(new xbc(this, tLObject, (byte) 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        gl.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(ix5 ix5Var) {
        if (!bgc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        ix5Var.v();
        h31 h31Var = this.bulletin;
        if (h31Var != null) {
            h31Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(ve6.M0(2131754481, null)).j();
        fg7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, ix5 ix5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        p31 p31Var = this.bulletinFactory;
        c73 c73Var = new c73();
        hjc hjcVar = new hjc(this, (byte) 0);
        Objects.requireNonNull(ix5Var);
        jo1 jo1Var = new jo1(ix5Var, (byte) 12);
        int i2 = ig9.r1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new g45(context, c73Var, j, bArr, jo1Var, p31Var, hjcVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(ix5 ix5Var) {
        if (!bgc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        ix5Var.v();
        h31 h31Var = this.bulletin;
        if (h31Var != null) {
            h31Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(ve6.M0(2131754481, null)).j();
        fg7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(shc shcVar) {
        shcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
    
        if (r4.startsWith("https://" + fg7.s1(r21.currentAccount).N2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(h31 h31Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, ysb ysbVar, AdLayout adLayout, shc shcVar, View view) {
        ViewGroup viewGroup;
        c73 c73Var;
        Context context2;
        byte b;
        int i;
        h31 h31Var2 = this.bulletin;
        if (h31Var2 == null || h31Var2 != h31Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) h31Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        c73 c73Var2 = new c73();
        final ix5 ix5Var = new ix5(viewGroup, c73Var2, this.bulletin.e, true, false, false);
        ix5Var.M = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ix5Var.I;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        ix5Var.N = true;
        ix5Var.s = (short) 0;
        ix5Var.t = false;
        ix5Var.O = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            b = 13;
            c73Var = c73Var2;
            if (!bgc.h(this.currentAccount).p() && !fg7.s1(this.currentAccount).M3() && !tL_sponsoredMessage.can_report) {
                final byte b2 = 1;
                ix5Var.b(R.drawable.msg_block2, ve6.M0(2131749069, null), new Runnable(this) { // from class: gjc
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ix5 ix5Var2 = ix5Var;
                        VideoAds videoAds = this.b;
                        switch (b3) {
                            case 0:
                                videoAds.lambda$show$15(ix5Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(ix5Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                ix5Var.b(R.drawable.msg_info, ve6.M0(2131754939, null), new xbc(context2, c73Var, (byte) 14), false);
                String M0 = ve6.M0(2131745953, null);
                gxa gxaVar = new gxa((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) ix5Var, (byte) 24);
                ix5Var = ix5Var;
                ix5Var.b(R.drawable.msg_block2, M0, gxaVar, false);
                if (!fg7.s1(this.currentAccount).M3()) {
                    ix5Var.k();
                    final byte b3 = 0;
                    ix5Var.b(R.drawable.msg_cancel, ve6.M0(2131746039, null), new Runnable(this) { // from class: gjc
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            ix5 ix5Var2 = ix5Var;
                            VideoAds videoAds = this.b;
                            switch (b32) {
                                case 0:
                                    videoAds.lambda$show$15(ix5Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(ix5Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (ix5Var.A() <= 0) {
                this.currentMenu = ix5Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                shcVar.a(Boolean.TRUE);
                ix5Var.p = new xbc(this, shcVar, b);
                ix5Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        ix5 M = ix5Var.M();
        c73Var = c73Var2;
        a8 a8Var = new a8(0, c73Var, context, true, false);
        context2 = context;
        a8Var.setItemHeight(44);
        a8Var.j(ve6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
        a8Var.getTextView().setPadding(ve6.a0 ? 0 : gl.M(40.0f), 0, ve6.a0 ? gl.M(40.0f) : 0, 0);
        a8Var.setOnClickListener(new eo1(ix5Var, (byte) 3));
        M.r(a8Var, uxe.o(-1, -2));
        M.r(new j8(context2, c73Var), uxe.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(gl.K0(str2, false), fg7.s1(this.currentAccount).N2)) {
            TextView textView = new TextView(context2);
            aub.X(textView, ctb.Xc, c73Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
            textView.setMaxWidth(gl.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(y01.x(parse, null, null, y01.a(parse.getHost()), null));
            int i2 = ctb.I5;
            rf0 Y = ctb.Y(ctb.v0(i2, c73Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            wtb M2 = aub.M(i2);
            textView.setBackground(Y);
            aub.j(textView, Y, null, M2, c73Var);
            textView.setOnClickListener(new bg((Object) this, (Object) ix5Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 17));
            textView.setOnLongClickListener(new xs(tL_sponsoredMessage, (byte) 19));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            aub.X(textView2, ctb.E8, c73Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
            textView2.setMaxWidth(gl.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = ctb.I5;
            rf0 Y2 = ctb.Y(ctb.v0(i3, c73Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            wtb M3 = aub.M(i3);
            textView2.setBackground(Y2);
            aub.j(textView2, Y2, null, M3, c73Var);
            final byte b4 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: jjc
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
            aub.X(textView3, ctb.E8, c73Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(10.0f));
            textView3.setMaxWidth(gl.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = ctb.I5;
            rf0 Y3 = ctb.Y(ctb.v0(i4, ysbVar), 0, 6);
            wtb M4 = aub.M(i4);
            textView3.setBackground(Y3);
            aub.j(textView3, Y3, null, M4, ysbVar);
            final byte b5 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: jjc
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
                aub.h(ctb.d7, c73Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = uxe.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, uxe.o(i, -2));
        }
        b = 13;
        ix5Var.b(R.drawable.msg_channel, ve6.M0(2131744897, null), new m10(ix5Var, M, b), false);
        if (!bgc.h(this.currentAccount).p()) {
            final byte b22 = 1;
            ix5Var.b(R.drawable.msg_block2, ve6.M0(2131749069, null), new Runnable(this) { // from class: gjc
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b22;
                    ix5 ix5Var2 = ix5Var;
                    VideoAds videoAds = this.b;
                    switch (b32) {
                        case 0:
                            videoAds.lambda$show$15(ix5Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(ix5Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (ix5Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        y01.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, fg7.s1(bgc.t0).l4.J2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            h31 h31Var = this.bulletin;
            if (h31Var != null) {
                h31Var.b();
                return;
            }
            return;
        }
        if (!bgc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        h31 h31Var2 = this.bulletin;
        if (h31Var2 != null) {
            h31Var2.b();
            this.bulletin = null;
        }
        fg7.s1(this.currentAccount).n0(true);
        this.bulletinFactory.c(ve6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(h31 h31Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        h31 h31Var2 = this.bulletin;
        if (h31Var2 == null || h31Var2 != h31Var) {
            return;
        }
        h31Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
        h31Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(h31 h31Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        h31 h31Var2 = this.bulletin;
        if (h31Var2 == null || h31Var2 != h31Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            gl.r(runnable);
            return;
        }
        gl.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            h31 h31Var3 = this.bulletin;
            if (h31Var3 != null) {
                h31Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            gl.e3(runnable, j2);
            return;
        }
        h31 h31Var4 = this.bulletin;
        h31Var4.j = (int) j3;
        h31Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(h31 h31Var, boolean[] zArr) {
        h31 h31Var2 = this.bulletin;
        if (h31Var2 == null || h31Var2 != h31Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        ix5 ix5Var = this.currentMenu;
        if (ix5Var != null) {
            ix5Var.v();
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
    public void lambda$show$7(ix5 ix5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        ix5Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        y01.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, fg7.s1(this.currentAccount).l4.J2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        gl.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        gl.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(np8 np8Var) {
        if (np8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (bgc.h(this.currentAccount).p() && fg7.s1(this.currentAccount).J2()) {
            return;
        }
        this.loading = true;
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = fg7.s1(this.currentAccount).j1(this.dialogId);
        tL_messages_getSponsoredMessages.flags |= 1;
        tL_messages_getSponsoredMessages.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new ru9(this, (byte) 23));
    }

    public static VideoAds make(int i, long j, int i2, p31 p31Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, p31Var, videoAdsCache);
    }

    private void schedule() {
        gl.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        gl.e3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        h31 h31Var = this.bulletin;
        if (h31Var != null) {
            h31Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        ysb ysbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, ysbVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // l21
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, l21, vsb
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        dra draVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = ctb.Fi;
        draVar.i(new AdOptionsDrawable(X2, ctb.v0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, jq5.b(tL_sponsoredMessage.media.document), jq5.c(vd4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = vd4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, jq5.i(x, tL_sponsoredMessage.media.photo), jq5.i(vd4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = vd4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, jq5.i(x2, tL_sponsoredMessage.photo), jq5.i(vd4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(ctb.v0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new gnb(this, closeDrawable, (byte) 13));
        final h31 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final jyb jybVar = new jyb(this, b, tL_sponsoredMessage, (byte) 10);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        shc shcVar = new shc() { // from class: ijc
            @Override // shc
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, jybVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        gl.e3(jybVar, tL_sponsoredMessage.min_display_duration * 1000);
        h31 h31Var2 = this.bulletin;
        h31Var2.s = false;
        h31Var2.w = new jyb(this, b, new boolean[1], (byte) 11);
        adLayout.titleTextView.setRightDrawableOnClick(new z85(this, b, tL_sponsoredMessage, X, ysbVar, adLayout, shcVar, (byte) 1));
        h31 h31Var3 = this.bulletin;
        gnb gnbVar = new gnb(this, tL_sponsoredMessage, (byte) 14);
        l21 l21Var = h31Var3.e;
        if (l21Var != null) {
            l21Var.setOnClickListener(gnbVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        np8 np8Var = this.premiumSheet;
        if (np8Var != null) {
            np8Var.dismiss();
            this.premiumSheet = null;
        }
        np8 np8Var2 = new np8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return gl.X(LaunchActivity.H1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e
            public Activity getParentActivity() {
                Activity X = gl.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.H1 : X;
            }
        }, 3, true);
        this.premiumSheet = np8Var2;
        np8Var2.n(new xbc(this, np8Var2, (byte) 11));
        np8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        ix5 ix5Var = this.currentMenu;
        if (ix5Var != null && ix5Var.G()) {
            return true;
        }
        np8 np8Var = this.premiumSheet;
        return (np8Var == null || np8Var.I) ? false : true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
        tL_messages_clickSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        tL_messages_clickSponsoredMessage.media = false;
        tL_messages_clickSponsoredMessage.fullscreen = false;
        boolean z = r11.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = r11.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            gl.r(this.showRunnable);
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
        ix5 ix5Var = this.currentMenu;
        if (ix5Var != null) {
            ix5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        gl.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
    public static class AdLayout extends c21 {
        public final ImageView buttonView;
        public final ne0 imageView;
        private final LinearLayout linearLayout;
        public final t96 subtitleTextView;
        public final dra titleTextView;

        public AdLayout(Context context, ysb ysbVar) {
            super(context, ysbVar);
            setBackground(getThemedColor(ctb.wj));
            ne0 ne0Var = new ne0(context);
            this.imageView = ne0Var;
            ne0Var.setRoundRadius(gl.M(48.0f));
            addView(ne0Var, uxe.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = ctb.yj;
            getThemedColor(i);
            int i2 = ctb.xj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, uxe.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            dra draVar = new dra(context);
            this.titleTextView = draVar;
            draVar.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            aub.W(draVar, i, ysbVar);
            draVar.setTextSize(14);
            draVar.setTypeface(gl.o());
            linearLayout.addView(draVar);
            t96 t96Var = new t96(context, null);
            this.subtitleTextView = t96Var;
            t96Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            aub.X(t96Var, i, ysbVar);
            aub.G(t96Var, i2, ysbVar);
            t96Var.setTypeface(Typeface.SANS_SERIF);
            t96Var.setTextSize(1, 13.0f);
            linearLayout.addView(t96Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = ctb.Fi;
            rf0 f0 = ctb.f0(ctb.p1(0.15f, getThemedColor(i3)), 7, -1);
            wtb K = aub.K(0.15f, i3);
            imageView.setBackground(f0);
            aub.j(imageView, f0, null, K, ysbVar);
            addView(imageView, uxe.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // l21
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(uxe.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // l21
        public void onShow() {
            super.onShow();
        }

        @Override // l21, vsb
        public void addColorKeys(HashSet hashSet) {
        }
    }

    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
    /* loaded from: classes.dex */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final spb text = new spb(ve6.M0(2131744907, null), 11.0f, gl.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = m00.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = gl.P;
            rectF.set(getBounds());
            rectF.left += gl.M(4.0f);
            this.backgroundPaint.setColor(ctb.p1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + gl.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - gl.M(12.99f), getBounds().centerY() - gl.M(5.665f), getBounds().right - gl.M(1.66f), gl.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return gl.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + gl.M(4.0f) + gl.M(18.0f));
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
