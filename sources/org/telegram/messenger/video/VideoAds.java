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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
    private wz5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private ys8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new umc(this, 1);

    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final gn showCrossAnimated;
        private final gn showTimerAnimated;
        private final long startTime;
        private final ho timer;
        private final gn timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            ho hoVar = new ho(false, true, true);
            this.timer = hoVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = dv7.d4;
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
            hoVar.w(bm.M(12.0f));
            hoVar.x(bm.q1("fonts/num.otf"));
            hoVar.N = bm.q.x;
            hoVar.u(-1);
            t63 t63Var = t63.h;
            this.showCrossAnimated = new gn(view, 0L, 420L, t63Var);
            this.showTimerAnimated = new gn(view, 0L, 420L, t63Var);
            this.timerScaleAnimated = new gn(view, 0L, 420L, t63Var);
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
            this.paint.setStrokeWidth(bm.M(2.0f));
            RectF rectF = bm.P;
            rectF.set(centerX - bm.M(9.0f), centerY - bm.M(9.0f), bm.M(9.0f) + centerX, bm.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f * (-360.0f), false, this.paint);
            float d2 = this.showCrossAnimated.d((1.0f - f) * 360.0f > 75.0f);
            float U1 = bm.U1(centerX, bm.M(8.0f) + centerX, d);
            float U12 = bm.U1(centerY, centerY - bm.M(8.0f), d);
            float U13 = bm.U1(0.35f, 1.0f, d2) * bm.X1(d, bm.M(5.0f), bm.M(3.0f));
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
            return bm.M(24.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return bm.M(24.0f);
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

    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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

    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                xi7.s1(this.currentAccount).k4(tL_messages_sponsoredMessages.users, false);
                xi7.s1(this.currentAccount).d4(tL_messages_sponsoredMessages.chats, false);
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
        bm.f3(new rjc(this, tLObject, (byte) 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.additional_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$12(wz5 wz5Var) {
        if (!njc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        wz5Var.v();
        e41 e41Var = this.bulletin;
        if (e41Var != null) {
            e41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(kh6.M0(2131754481, null)).j();
        xi7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, wz5 wz5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        m41 m41Var = this.bulletinFactory;
        f83 f83Var = new f83();
        umc umcVar = new umc(this, (byte) 0);
        Objects.requireNonNull(wz5Var);
        zo1 zo1Var = new zo1(wz5Var, (byte) 8);
        int i2 = tj9.r1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new t65(context, f83Var, j, bArr, zo1Var, m41Var, umcVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$15(wz5 wz5Var) {
        if (!njc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        wz5Var.v();
        e41 e41Var = this.bulletin;
        if (e41Var != null) {
            e41Var.i(true);
            this.bulletin.b();
        }
        this.bulletinFactory.c(kh6.M0(2131754481, null)).j();
        xi7.s1(this.currentAccount).n0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$16(glc glcVar) {
        glcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (r4.startsWith("https://" + xi7.s1(r21.currentAccount).P2) != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$show$17(e41 e41Var, final TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, iwb iwbVar, AdLayout adLayout, glc glcVar, View view) {
        ViewGroup viewGroup;
        f83 f83Var;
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
        f83 f83Var2 = new f83();
        final wz5 wz5Var = new wz5(viewGroup, f83Var2, this.bulletin.e, true, false, false);
        wz5Var.O = true;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = wz5Var.K;
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
        wz5Var.P = true;
        wz5Var.s = (short) 0;
        wz5Var.t = false;
        wz5Var.Q = false;
        if (tL_sponsoredMessage.sponsor_info == null && tL_sponsoredMessage.additional_info == null) {
            String str = tL_sponsoredMessage.url;
            if (str != null) {
            }
            context2 = context;
            f83Var = f83Var2;
            if (!njc.h(this.currentAccount).p() && !xi7.s1(this.currentAccount).N3() && !tL_sponsoredMessage.can_report) {
                final byte b = 1;
                wz5Var.b(R.drawable.msg_block2, kh6.M0(2131749061, null), new Runnable(this) { // from class: tmc
                    public final /* synthetic */ VideoAds b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        wz5 wz5Var2 = wz5Var;
                        VideoAds videoAds = this.b;
                        switch (b2) {
                            case 0:
                                videoAds.lambda$show$15(wz5Var2);
                                break;
                            default:
                                videoAds.lambda$show$12(wz5Var2);
                                break;
                        }
                    }
                }, false);
            }
            if (tL_sponsoredMessage.can_report) {
                wz5Var.b(R.drawable.msg_info, kh6.M0(2131754939, null), new rjc(context2, f83Var, (byte) 6), false);
                String M0 = kh6.M0(2131745898, null);
                x0b x0bVar = new x0b((Object) this, (Object) context2, (Object) tL_sponsoredMessage, (Object) wz5Var, (byte) 24);
                wz5Var = wz5Var;
                wz5Var.b(R.drawable.msg_block2, M0, x0bVar, false);
                if (!xi7.s1(this.currentAccount).N3()) {
                    wz5Var.k();
                    final byte b2 = 0;
                    wz5Var.b(R.drawable.msg_cancel, kh6.M0(2131745986, null), new Runnable(this) { // from class: tmc
                        public final /* synthetic */ VideoAds b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            wz5 wz5Var2 = wz5Var;
                            VideoAds videoAds = this.b;
                            switch (b22) {
                                case 0:
                                    videoAds.lambda$show$15(wz5Var2);
                                    break;
                                default:
                                    videoAds.lambda$show$12(wz5Var2);
                                    break;
                            }
                        }
                    }, false);
                }
            }
            if (wz5Var.A() <= 0) {
                this.currentMenu = wz5Var;
                this.currentMenuTranslationY = adLayout.getTranslationY();
                glcVar.a(Boolean.TRUE);
                wz5Var.p = new rjc(this, glcVar, (byte) 5);
                wz5Var.c0();
                checkPopupShownCallback();
                return;
            }
            return;
        }
        wz5 M = wz5Var.M();
        f83Var = f83Var2;
        c8 c8Var = new c8(0, f83Var, context, true, false);
        context2 = context;
        c8Var.setItemHeight(44);
        c8Var.k(kh6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
        c8Var.getTextView().setPadding(kh6.a0 ? 0 : bm.M(40.0f), 0, kh6.a0 ? bm.M(40.0f) : 0, 0);
        c8Var.setOnClickListener(new uo1(wz5Var, (byte) 3));
        M.r(c8Var, k1f.o(-1, -2));
        M.r(new l8(context2, f83Var), k1f.o(-1, 8));
        ArrayList arrayList = new ArrayList();
        String str2 = tL_sponsoredMessage.url;
        if (str2 != null && !TextUtils.equals(bm.K0(str2, false), xi7.s1(this.currentAccount).P2)) {
            TextView textView = new TextView(context2);
            lxb.X(textView, nwb.Xc, f83Var);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
            textView.setMaxWidth(bm.M(300.0f));
            Uri parse = Uri.parse(tL_sponsoredMessage.url);
            textView.setText(v11.x(parse, null, null, v11.a(parse.getHost()), null));
            int i2 = nwb.I5;
            pg0 Y = nwb.Y(nwb.w0(i2, f83Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            hxb M2 = lxb.M(i2);
            textView.setBackground(Y);
            lxb.j(textView, Y, null, M2, f83Var);
            textView.setOnClickListener(new wg((Object) this, (Object) wz5Var, (Object) tL_sponsoredMessage, (Object) context2, (byte) 18));
            textView.setOnLongClickListener(new xt(tL_sponsoredMessage, (byte) 19));
            arrayList.add(textView);
        }
        if (tL_sponsoredMessage.sponsor_info != null) {
            TextView textView2 = new TextView(context2);
            lxb.X(textView2, nwb.E8, f83Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
            textView2.setMaxWidth(bm.M(300.0f));
            textView2.setText(tL_sponsoredMessage.sponsor_info);
            int i3 = nwb.I5;
            pg0 Y2 = nwb.Y(nwb.w0(i3, f83Var), 0, tL_sponsoredMessage.additional_info == null ? 6 : 0);
            hxb M3 = lxb.M(i3);
            textView2.setBackground(Y2);
            lxb.j(textView2, Y2, null, M3, f83Var);
            final byte b3 = 0;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: wmc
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
            lxb.X(textView3, nwb.E8, f83Var);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(10.0f));
            textView3.setMaxWidth(bm.M(300.0f));
            textView3.setText(tL_sponsoredMessage.additional_info);
            int i4 = nwb.I5;
            pg0 Y3 = nwb.Y(nwb.w0(i4, iwbVar), 0, 6);
            hxb M4 = lxb.M(i4);
            textView3.setBackground(Y3);
            lxb.j(textView3, Y3, null, M4, iwbVar);
            final byte b4 = 1;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: wmc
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
                lxb.h(nwb.d7, f83Var, frameLayout);
                i = -1;
                LinearLayout.LayoutParams o = k1f.o(-1, 1);
                o.height = 1;
                M.r(frameLayout, o);
            } else {
                i = -1;
            }
            M.r(view2, k1f.o(i, -2));
        }
        wz5Var.b(R.drawable.msg_channel, kh6.M0(2131744838, null), new k20(wz5Var, M, (byte) 13), false);
        if (!njc.h(this.currentAccount).p()) {
            final byte b5 = 1;
            wz5Var.b(R.drawable.msg_block2, kh6.M0(2131749061, null), new Runnable(this) { // from class: tmc
                public final /* synthetic */ VideoAds b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b5;
                    wz5 wz5Var2 = wz5Var;
                    VideoAds videoAds = this.b;
                    switch (b22) {
                        case 0:
                            videoAds.lambda$show$15(wz5Var2);
                            break;
                        default:
                            videoAds.lambda$show$12(wz5Var2);
                            break;
                    }
                }
            }, false);
        }
        if (tL_sponsoredMessage.can_report) {
        }
        if (wz5Var.A() <= 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        v11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, xi7.s1(njc.t0).n4.L2.f, false, false);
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
        if (!njc.h(this.currentAccount).p()) {
            showPremium();
            return;
        }
        e41 e41Var2 = this.bulletin;
        if (e41Var2 != null) {
            e41Var2.b();
            this.bulletin = null;
        }
        xi7.s1(this.currentAccount).n0(true);
        this.bulletinFactory.c(kh6.M0(2131754481, null)).j();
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
            bm.r(runnable);
            return;
        }
        bm.r(runnable);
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
            bm.g3(runnable, j2);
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
        wz5 wz5Var = this.currentMenu;
        if (wz5Var != null) {
            wz5Var.v();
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
    public void lambda$show$7(wz5 wz5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        wz5Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        v11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, xi7.s1(this.currentAccount).n4.L2.f, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.url);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.sponsor_info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPremium$19(ys8 ys8Var) {
        if (ys8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (this.loading || this.loaded) {
            return;
        }
        if (njc.h(this.currentAccount).p() && xi7.s1(this.currentAccount).J2()) {
            return;
        }
        this.loading = true;
        TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
        tL_messages_getSponsoredMessages.peer = xi7.s1(this.currentAccount).j1(this.dialogId);
        tL_messages_getSponsoredMessages.flags |= 1;
        tL_messages_getSponsoredMessages.msg_id = this.msg_id;
        this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new uu9(this, (byte) 24));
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
        bm.r(this.showRunnable);
        if (!this.loaded || this.ads.isEmpty()) {
            return;
        }
        bm.g3(this.showRunnable, Math.max(0L, ((this.first ? this.start_delay : this.between_delay) * 1000) - (System.currentTimeMillis() - this.lastTime)));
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
        iwb iwbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, iwbVar) { // from class: org.telegram.messenger.video.VideoAds.1
            @Override // i31
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override // org.telegram.messenger.video.VideoAds.AdLayout, i31, fwb
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        qua quaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = nwb.Di;
        quaVar.i(new AdOptionsDrawable(X2, nwb.w0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, ws5.b(tL_sponsoredMessage.media.document), ws5.c(hf4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = hf4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, ws5.i(x, tL_sponsoredMessage.media.photo), ws5.i(hf4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = hf4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, ws5.i(x2, tL_sponsoredMessage.photo), ws5.i(hf4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(nwb.w0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new ahb(this, closeDrawable, (byte) 16));
        final e41 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final izb izbVar = new izb((Object) this, (Object) b, (Object) tL_sponsoredMessage, (byte) 13);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        glc glcVar = new glc() { // from class: vmc
            @Override // glc
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, izbVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        bm.g3(izbVar, tL_sponsoredMessage.min_display_duration * 1000);
        e41 e41Var2 = this.bulletin;
        e41Var2.s = false;
        e41Var2.w = new izb((Object) this, (Object) b, (Object) new boolean[1], (byte) 14);
        adLayout.titleTextView.setRightDrawableOnClick(new nb5(this, b, tL_sponsoredMessage, X, iwbVar, adLayout, glcVar, (byte) 1));
        e41 e41Var3 = this.bulletin;
        ahb ahbVar = new ahb(this, tL_sponsoredMessage, (byte) 17);
        i31 i31Var = e41Var3.e;
        if (i31Var != null) {
            i31Var.setOnClickListener(ahbVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPremium() {
        ys8 ys8Var = this.premiumSheet;
        if (ys8Var != null) {
            ys8Var.dismiss();
            this.premiumSheet = null;
        }
        ys8 ys8Var2 = new ys8(new e() { // from class: org.telegram.messenger.video.VideoAds.2
            @Override // org.telegram.ui.ActionBar.e
            public Context getContext() {
                return bm.X(LaunchActivity.H1);
            }

            @Override // org.telegram.ui.ActionBar.e
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override // org.telegram.ui.ActionBar.e, lw5
            public Activity getParentActivity() {
                Activity X = bm.X(org.telegram.messenger.a.b);
                return X == null ? LaunchActivity.H1 : X;
            }
        }, 3, true);
        this.premiumSheet = ys8Var2;
        ys8Var2.n(new rjc(this, ys8Var2, (byte) 3));
        ys8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        wz5 wz5Var = this.currentMenu;
        if (wz5Var != null && wz5Var.G()) {
            return true;
        }
        ys8 ys8Var = this.premiumSheet;
        return (ys8Var == null || ys8Var.I) ? false : true;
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
            bm.r(this.showRunnable);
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
        wz5 wz5Var = this.currentMenu;
        if (wz5Var != null) {
            wz5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        bm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
    public static class AdLayout extends z21 {
        public final ImageView buttonView;
        public final lf0 imageView;
        private final LinearLayout linearLayout;
        public final ic6 subtitleTextView;
        public final qua titleTextView;

        public AdLayout(Context context, iwb iwbVar) {
            super(context, iwbVar);
            setBackground(getThemedColor(nwb.uj));
            lf0 lf0Var = new lf0(context);
            this.imageView = lf0Var;
            lf0Var.setRoundRadius(bm.M(48.0f));
            addView(lf0Var, k1f.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = nwb.wj;
            getThemedColor(i);
            int i2 = nwb.vj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, k1f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            qua quaVar = new qua(context);
            this.titleTextView = quaVar;
            quaVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            lxb.W(quaVar, i, iwbVar);
            quaVar.setTextSize(14);
            quaVar.setTypeface(bm.o());
            linearLayout.addView(quaVar);
            ic6 ic6Var = new ic6(context, null);
            this.subtitleTextView = ic6Var;
            ic6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            lxb.X(ic6Var, i, iwbVar);
            lxb.G(ic6Var, i2, iwbVar);
            ic6Var.setTypeface(Typeface.SANS_SERIF);
            ic6Var.setTextSize(1, 13.0f);
            linearLayout.addView(ic6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = nwb.Di;
            pg0 f0 = nwb.f0(nwb.r1(0.15f, getThemedColor(i3)), 7, -1);
            hxb K = lxb.K(0.15f, i3);
            imageView.setBackground(f0);
            lxb.j(imageView, f0, null, K, iwbVar);
            addView(imageView, k1f.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override // i31
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(k1f.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override // i31
        public void onShow() {
            super.onShow();
        }

        @Override // i31, fwb
        public void addColorKeys(HashSet hashSet) {
        }
    }

    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final dtb text = new dtb(kh6.M0(2131744848, null), 11.0f, bm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = k10.e(context, R.drawable.ic_ab_other);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = bm.P;
            rectF.set(getBounds());
            rectF.left += bm.M(4.0f);
            this.backgroundPaint.setColor(nwb.r1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + bm.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - bm.M(12.99f), getBounds().centerY() - bm.M(5.665f), getBounds().right - bm.M(1.66f), bm.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return bm.M(16.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + bm.M(4.0f) + bm.M(18.0f));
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
