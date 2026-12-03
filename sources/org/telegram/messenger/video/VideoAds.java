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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private t31 bulletin;
    private b41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private cy5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private dq8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new ekc(this, 1);

    /* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        private final tm showCrossAnimated;
        private final tm showTimerAnimated;
        private final long startTime;
        private final tn timer;
        private final tm timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            tn tnVar = new tn(false, true, true);
            this.timer = tnVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = es7.d4;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            tnVar.setCallback(view);
            tnVar.b = 17;
            tnVar.w(ol.M(12.0f));
            tnVar.x(ol.o1("fonts/num.otf"));
            tnVar.N = ol.q.x;
            tnVar.u(-1);
            j63 j63Var = j63.h;
            this.showCrossAnimated = new tm(view, 0L, 420L, j63Var);
            this.showTimerAnimated = new tm(view, 0L, 420L, j63Var);
            this.timerScaleAnimated = new tm(view, 0L, 420L, j63Var);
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
            tn tnVar = this.timer;
            tnVar.C = (int) (this.alpha * d);
            tnVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(ol.M(2.0f));
            RectF rectF = ol.P;
            rectF.set(centerX - ol.M(9.0f), centerY - ol.M(9.0f), ol.M(9.0f) + centerX, ol.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float d2 = this.showCrossAnimated.d((1.0f - f) * 360.0f > 75.0f);
            float S1 = ol.S1(centerX, ol.M(8.0f) + centerX, d);
            float S12 = ol.S1(centerY, centerY - ol.M(8.0f), d);
            float S13 = ol.S1(0.35f, 1.0f, d2) * ol.V1(d, ol.M(5.0f), ol.M(3.0f));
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
            return ol.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return ol.M(24.0f);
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

    /* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

    /* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

    private VideoAds(int i, long j, int i2, b41 b41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(b41Var);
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

    private void init(b41 b41Var) {
        this.bulletinFactory = b41Var;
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
                zg7.s1(this.currentAccount).i4(tL_messages_sponsoredMessages.users, false);
                zg7.s1(this.currentAccount).b4(tL_messages_sponsoredMessages.chats, false);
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
        ol.d3(new cac(this, tLObject, (byte) 13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        ol.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(cy5 cy5Var) {
        if (!ygc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        cy5Var.v();
        t31 t31Var = this.bulletin;
        if (t31Var != null) {
            t31Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(pf6.M0(2131754481, null)).j();
        zg7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, cy5 cy5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        b41 b41Var = this.bulletinFactory;
        v73 v73Var = new v73();
        ekc ekcVar = new ekc(this, (byte) 0);
        Objects.requireNonNull(cy5Var);
        wo1 wo1Var = new wo1(cy5Var, (byte) 12);
        int i2 = yg9.r1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new a55(context, v73Var, j, bArr, wo1Var, b41Var, ekcVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(cy5 cy5Var) {
        if (!ygc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        cy5Var.v();
        t31 t31Var = this.bulletin;
        if (t31Var != null) {
            t31Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(pf6.M0(2131754481, null)).j();
        zg7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(qic qicVar) {
        qicVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + zg7.s1(r21.currentAccount).N2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(t31 t31Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, stb stbVar, AdLayout adLayout, qic qicVar, View view) {
        ViewGroup viewGroup;
        v73 v73Var;
        Context context2;
        int i;
        t31 t31Var2 = this.bulletin;
        if (t31Var2 == null || t31Var2 != t31Var) {
            return;
        }
        try {
            viewGroup = (ViewGroup) t31Var2.e.getParent().getParent();
        } catch (Exception unused) {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return;
        }
        v73 v73Var2 = new v73();
        final cy5 cy5Var = new cy5(viewGroup, v73Var2, this.bulletin.e, true, false, false);
        cy5Var.M = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = cy5Var.I;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        cy5Var.N = true;
        cy5Var.s = (short) 0;
        cy5Var.t = false;
        cy5Var.O = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            v73Var = v73Var2;
            if (!ygc.h(this.currentAccount).p() && !zg7.s1(this.currentAccount).L3() && !tL_sponsoredMessage.can_report) {
                final byte b = 1;
                cy5Var.b(R.drawable.msg_block2, pf6.M0(2131749069, null), new Runnable(this) { // from class: dkc
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        cy5 cy5Var2 = cy5Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$15(cy5Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(cy5Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                cy5Var.b(R.drawable.msg_info, pf6.M0(2131754939, null), new cac(context2, v73Var, (byte) 15), false);
                String M0 = pf6.M0(2131745948, null);
                aya ayaVar = new aya((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) cy5Var, (byte) 24);
                cy5Var = cy5Var;
                cy5Var.b(R.drawable.msg_block2, M0, ayaVar, false);
                if (!zg7.s1(this.currentAccount).L3()) {
                    cy5Var.k();
                    final byte b2 = 0;
                    cy5Var.b(R.drawable.msg_cancel, pf6.M0(2131746034, null), new Runnable(this) { // from class: dkc
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            cy5 cy5Var2 = cy5Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$15(cy5Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(cy5Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (cy5Var.A() <= 0) {
                this.currentMenu = cy5Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                qicVar.a(Boolean.TRUE);
                cy5Var.p = new cac(this, qicVar, (byte) 14);
                cy5Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        cy5 M = cy5Var.M();
        v73Var = v73Var2;
        a8 a8Var = new a8(0, v73Var, context, true, false);
        context2 = context;
        a8Var.setItemHeight(44);
        a8Var.j(pf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
        a8Var.getTextView().setPadding(pf6.a0 ? 0 : ol.M(40.0f), 0, pf6.a0 ? ol.M(40.0f) : 0, 0);
        a8Var.setOnClickListener(new ro1(cy5Var, (byte) 3));
        M.r(a8Var, tye.o(-1, -2));
        M.r(new j8(context2, v73Var), tye.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(ol.K0(str2, false), zg7.s1(this.currentAccount).N2)) {
            TextView textView = new TextView(context2);
            vub.X(textView, xtb.Xc, v73Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(ol.M(18.0f), ol.M(10.0f), ol.M(18.0f), ol.M(10.0f));
            textView.setMaxWidth(ol.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(k11.x(parse, null, null, k11.a(parse.getHost()), null));
            int i2 = xtb.I5;
            eg0 Y = xtb.Y(xtb.v0(i2, v73Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            rub M2 = vub.M(i2);
            textView.setBackground(Y);
            vub.j(textView, Y, null, M2, v73Var);
            textView.setOnClickListener(new jg((Object) this, (Object) cy5Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 17));
            textView.setOnLongClickListener(new lt(tL_sponsoredMessage, (byte) 19));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            vub.X(textView2, xtb.E8, v73Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(ol.M(18.0f), ol.M(10.0f), ol.M(18.0f), ol.M(10.0f));
            textView2.setMaxWidth(ol.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = xtb.I5;
            eg0 Y2 = xtb.Y(xtb.v0(i3, v73Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            rub M3 = vub.M(i3);
            textView2.setBackground(Y2);
            vub.j(textView2, Y2, null, M3, v73Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: gkc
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
            vub.X(textView3, xtb.E8, v73Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(ol.M(18.0f), ol.M(10.0f), ol.M(18.0f), ol.M(10.0f));
            textView3.setMaxWidth(ol.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = xtb.I5;
            eg0 Y3 = xtb.Y(xtb.v0(i4, stbVar), 0, 6);
            rub M4 = vub.M(i4);
            textView3.setBackground(Y3);
            vub.j(textView3, Y3, null, M4, stbVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: gkc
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
                vub.h(xtb.d7, v73Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = tye.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, tye.o(i, -2));
        }
        cy5Var.b(R.drawable.msg_channel, pf6.M0(2131744891, null), new z10(cy5Var, M, (byte) 13), false);
        if (!ygc.h(this.currentAccount).p()) {
            final byte b5 = 1;
            cy5Var.b(R.drawable.msg_block2, pf6.M0(2131749069, null), new Runnable(this) { // from class: dkc
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    cy5 cy5Var2 = cy5Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$15(cy5Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(cy5Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (cy5Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        k11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, zg7.s1(ygc.t0).l4.J2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            t31 t31Var = this.bulletin;
            if (t31Var != null) {
                t31Var.b();
                return;
            }
            return;
        }
        if (!ygc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        t31 t31Var2 = this.bulletin;
        if (t31Var2 != null) {
            t31Var2.b();
            this.bulletin = null;
        }
        zg7.s1(this.currentAccount).n0(true);
        this.bulletinFactory.c(pf6.M0(2131754481, null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(t31 t31Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        t31 t31Var2 = this.bulletin;
        if (t31Var2 == null || t31Var2 != t31Var) {
            return;
        }
        t31Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
        t31Var2.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$4(t31 t31Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        t31 t31Var2 = this.bulletin;
        if (t31Var2 == null || t31Var2 != t31Var || bool.booleanValue() == zArr[0]) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        zArr[0] = booleanValue;
        closeDrawable.setPaused(booleanValue);
        if (zArr[0]) {
            this.bulletin.i(false);
            jArr[0] = System.currentTimeMillis();
            ol.r(runnable);
            return;
        }
        ol.r(runnable);
        jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
        long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
        long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
        long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
        if (j3 <= 0) {
            t31 t31Var3 = this.bulletin;
            if (t31Var3 != null) {
                t31Var3.b();
                this.bulletin = null;
                return;
            }
            return;
        }
        if (j2 > 0) {
            ol.e3(runnable, j2);
            return;
        }
        t31 t31Var4 = this.bulletin;
        t31Var4.j = (int) j3;
        t31Var4.i(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$5(t31 t31Var, boolean[] zArr) {
        t31 t31Var2 = this.bulletin;
        if (t31Var2 == null || t31Var2 != t31Var || zArr[0]) {
            return;
        }
        zArr[0] = true;
        cy5 cy5Var = this.currentMenu;
        if (cy5Var != null) {
            cy5Var.v();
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
    public void lambda$show$7(cy5 cy5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        cy5Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        k11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, zg7.s1(this.currentAccount).l4.J2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        ol.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        ol.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(dq8 dq8Var) {
        if (dq8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (ygc.h(this.currentAccount).p() && zg7.s1(this.currentAccount).I2()) {
            return;
        }
        this.loading = true;
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = zg7.s1(this.currentAccount).j1(this.dialogId);
        tL_messages_getSponsoredMessages.flags |= 1;
        tL_messages_getSponsoredMessages.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new iv9(this, (byte) 23));
    }

    public static VideoAds make(int i, long j, int i2, b41 b41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, b41Var, videoAdsCache);
    }

    private void schedule() {
        ol.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        ol.e3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        t31 t31Var = this.bulletin;
        if (t31Var != null) {
            t31Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        stb stbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, stbVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // x21
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, x21, ptb
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        ura uraVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = xtb.Fi;
        uraVar.i(new AdOptionsDrawable(X2, xtb.v0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, dr5.b(tL_sponsoredMessage.media.document), dr5.c(qe4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = qe4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, dr5.i(x, tL_sponsoredMessage.media.photo), dr5.i(qe4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = qe4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, dr5.i(x2, tL_sponsoredMessage.photo), dr5.i(qe4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(xtb.v0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new aob(this, closeDrawable, (byte) 13));
        final t31 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final uyb uybVar = new uyb((Object) this, (Object) b, (Object) tL_sponsoredMessage, (byte) 11);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        qic qicVar = new qic() { // from class: fkc
            @Override // qic
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, uybVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        ol.e3(uybVar, tL_sponsoredMessage.min_display_duration * 1000);
        t31 t31Var2 = this.bulletin;
        t31Var2.s = false;
        t31Var2.w = new uyb((Object) this, (Object) b, (Object) new boolean[1], (byte) 12);
        adLayout.titleTextView.setRightDrawableOnClick(new t95(this, b, tL_sponsoredMessage, X, stbVar, adLayout, qicVar, (byte) 1));
        t31 t31Var3 = this.bulletin;
        aob aobVar = new aob(this, tL_sponsoredMessage, (byte) 14);
        x21 x21Var = t31Var3.e;
        if (x21Var != null) {
            x21Var.setOnClickListener(aobVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        dq8 dq8Var = this.premiumSheet;
        if (dq8Var != null) {
            dq8Var.dismiss();
            this.premiumSheet = null;
        }
        dq8 dq8Var2 = new dq8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return ol.X(LaunchActivity.H1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e, tu5
            public Activity getParentActivity() {
                Activity X = ol.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.H1 : X;
            }
        }, 3, true);
        this.premiumSheet = dq8Var2;
        dq8Var2.n(new cac(this, dq8Var2, (byte) 12));
        dq8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        cy5 cy5Var = this.currentMenu;
        if (cy5Var != null && cy5Var.G()) {
            return true;
        }
        dq8 dq8Var = this.premiumSheet;
        return (dq8Var == null || dq8Var.I) ? false : true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
        tL_messages_clickSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        tL_messages_clickSponsoredMessage.media = false;
        tL_messages_clickSponsoredMessage.fullscreen = false;
        boolean z = d21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = d21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            ol.r(this.showRunnable);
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
        cy5 cy5Var = this.currentMenu;
        if (cy5Var != null) {
            cy5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        ol.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
    public static class AdLayout extends o21 {
        public final ImageView buttonView;
        public final af0 imageView;
        private final LinearLayout linearLayout;
        public final na6 subtitleTextView;
        public final ura titleTextView;

        public AdLayout(Context context, stb stbVar) {
            super(context, stbVar);
            setBackground(getThemedColor(xtb.wj));
            af0 af0Var = new af0(context);
            this.imageView = af0Var;
            af0Var.setRoundRadius(ol.M(48.0f));
            addView(af0Var, tye.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = xtb.yj;
            getThemedColor(i);
            int i2 = xtb.xj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, tye.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            ura uraVar = new ura(context);
            this.titleTextView = uraVar;
            uraVar.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            vub.W(uraVar, i, stbVar);
            uraVar.setTextSize(14);
            uraVar.setTypeface(ol.o());
            linearLayout.addView(uraVar);
            na6 na6Var = new na6(context, null);
            this.subtitleTextView = na6Var;
            na6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
            vub.X(na6Var, i, stbVar);
            vub.G(na6Var, i2, stbVar);
            na6Var.setTypeface(Typeface.SANS_SERIF);
            na6Var.setTextSize(1, 13.0f);
            linearLayout.addView(na6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = xtb.Fi;
            eg0 f0 = xtb.f0(xtb.p1(0.15f, getThemedColor(i3)), 7, -1);
            rub K = vub.K(0.15f, i3);
            imageView.setBackground(f0);
            vub.j(imageView, f0, null, K, stbVar);
            addView(imageView, tye.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // x21
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(tye.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // x21
        public void onShow() {
            super.onShow();
        }

        @Override // x21, ptb
        public void addColorKeys(HashSet hashSet) {
        }
    }

    /* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
    /* loaded from: classes3.dex */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final nqb text = new nqb(pf6.M0(2131744901, null), 11.0f, ol.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = z00.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = ol.P;
            rectF.set(getBounds());
            rectF.left += ol.M(4.0f);
            this.backgroundPaint.setColor(xtb.p1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + ol.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - ol.M(12.99f), getBounds().centerY() - ol.M(5.665f), getBounds().right - ol.M(1.66f), ol.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return ol.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + ol.M(4.0f) + ol.M(18.0f));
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
