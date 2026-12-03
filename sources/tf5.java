// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class tf5 extends FrameLayout implements otb {
    public final oc0 E;
    public le2 F;
    public TLRPC.GroupCallParticipant G;
    public TLRPC.User H;
    public TLRPC.Chat I;
    public final Paint J;
    public boolean K;
    public boolean L;
    public int M;
    public k5 N;
    public boolean O;
    public boolean P;
    public byte Q;
    public long R;
    public final of5 S;
    public final of5 T;
    public int U;
    public final of5 V;
    public final of5 W;
    public final sf5 a;
    public boolean a0;
    public final af0 b;
    public boolean b0;
    public final tra c;
    public boolean c0;
    public final tra[] d;
    public final Drawable d0;
    public final tra e;
    public AnimatorSet e0;
    public final n79 f;
    public float f0;
    public int g0;
    public final k79 h;
    public final k79 n;
    public final bm r;
    public final bm s;
    public dk5 w;
    public Drawable x;
    public final pf5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [of5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [of5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [of5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [of5] */
    public tf5(Context context) {
        super(context);
        this.d = new tra[5];
        final byte b = 0;
        this.S = new Runnable(this) { // from class: of5
            public final /* synthetic */ tf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                tf5 tf5Var = this.b;
                switch (b2) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        break;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ds7.E1;
                        if (nextInt >= 32) {
                            int i3 = ds7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        k79Var2.L(i2);
                        k79Var2.O(i2 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i);
                        n79Var.d();
                        break;
                    case 2:
                        tf5Var.a(true, true);
                        break;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        break;
                    default:
                        tf5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.T = new Runnable(this) { // from class: of5
            public final /* synthetic */ tf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                tf5 tf5Var = this.b;
                switch (b22) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        break;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ds7.E1;
                        if (nextInt >= 32) {
                            int i3 = ds7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        k79Var2.L(i2);
                        k79Var2.O(i2 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i);
                        n79Var.d();
                        break;
                    case 2:
                        tf5Var.a(true, true);
                        break;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        break;
                    default:
                        tf5Var.a(true, true);
                        break;
                }
            }
        };
        this.U = wtb.ih;
        final byte b3 = 2;
        this.V = new Runnable(this) { // from class: of5
            public final /* synthetic */ tf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                tf5 tf5Var = this.b;
                switch (b22) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        break;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ds7.E1;
                        if (nextInt >= 32) {
                            int i3 = ds7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        k79Var2.L(i2);
                        k79Var2.O(i2 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i);
                        n79Var.d();
                        break;
                    case 2:
                        tf5Var.a(true, true);
                        break;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        break;
                    default:
                        tf5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.W = new Runnable(this) { // from class: of5
            public final /* synthetic */ tf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                tf5 tf5Var = this.b;
                switch (b22) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        break;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ds7.E1;
                        if (nextInt >= 32) {
                            int i3 = ds7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        k79Var2.L(i2);
                        k79Var2.O(i2 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i);
                        n79Var.d();
                        break;
                    case 2:
                        tf5Var.a(true, true);
                        break;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        break;
                    default:
                        tf5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: of5
            public final /* synthetic */ tf5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                tf5 tf5Var = this.b;
                switch (b22) {
                    case 0:
                        tf5Var.n.O(0, null);
                        k79 k79Var = tf5Var.h;
                        k79Var.O(0, null);
                        tf5Var.f.setAnimation(k79Var);
                        break;
                    case 1:
                        n79 n79Var = tf5Var.f;
                        k79 k79Var2 = tf5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ds7.E1;
                        if (nextInt >= 32) {
                            int i3 = ds7.O3;
                            if (nextInt >= 64) {
                                if (nextInt >= 97) {
                                    i3 = 540;
                                    i2 = nextInt != 98 ? 720 : 420;
                                }
                                i = i3;
                            }
                            i = i2;
                            i2 = i3;
                        }
                        k79Var2.L(i2);
                        k79Var2.O(i2 - 1, tf5Var.S);
                        n79Var.setAnimation(k79Var2);
                        k79Var2.I(i);
                        n79Var.d();
                        break;
                    case 2:
                        tf5Var.a(true, true);
                        break;
                    case 3:
                        tf5Var.b0 = false;
                        tf5Var.a(true, true);
                        tf5Var.a.c(0.0d);
                        tf5Var.a0 = false;
                        break;
                    default:
                        tf5Var.a(true, true);
                        break;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(wtb.w0(null, wtb.Xg, false));
        this.E = new oc0((rtb) null);
        setClipChildren(false);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(24.0f));
        boolean z = of6.a0;
        addView(af0Var, sye.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        pf5 pf5Var = new pf5(this, context);
        this.y = pf5Var;
        pf5Var.setSize(ol.M(26.0f));
        pf5Var.setProgressColor(-1);
        pf5Var.setNoProgress(false);
        boolean z2 = of6.a0;
        addView(pf5Var, sye.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        ol.U3(pf5Var, false, 1.0f, true, false);
        tra traVar = new tra(context);
        this.c = traVar;
        uub.W(traVar, wtb.eh, null);
        traVar.setTypeface(ol.o());
        traVar.setTextSize(16);
        traVar.setDrawablePadding(ol.M(6.0f));
        traVar.setGravity((of6.a0 ? 5 : 3) | 48);
        boolean z3 = of6.a0;
        addView(traVar, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new bm(ol.M(20.0f), 9, traVar, false);
        this.s = new bm(ol.M(20.0f), 9, traVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        uub.x(this, drawable, wtb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            tra[] traVarArr = this.d;
            if (i >= traVarArr.length) {
                break;
            }
            traVarArr[i] = new qf5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((of6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                uub.W(this.d[i], wtb.ih, null);
                View view = this.d[i];
                boolean z4 = of6.a0;
                addView(view, sye.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    uub.W(this.d[i], wtb.gh, null);
                    this.d[i].k(of6.M0(2131748620, null));
                } else if (i == 1) {
                    uub.W(this.d[i], wtb.hh, null);
                    this.d[i].k(of6.M0(2131744986, null));
                    this.d[i].setDrawablePadding(ol.M(2.0f));
                } else if (i == 2) {
                    uub.W(this.d[i], wtb.jh, null);
                    this.d[i].k(of6.M0(2131742995, null));
                } else if (i == 3) {
                    uub.W(this.d[i], wtb.gh, null);
                    this.d[i].k(of6.M0(2131742494, null));
                }
                View view2 = this.d[i];
                boolean z5 = of6.a0;
                addView(view2, sye.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        tra traVar2 = new tra(context);
        this.e = traVar2;
        traVar2.setMaxLines(3);
        traVar2.setTextSize(15);
        uub.W(traVar2, wtb.ih, null);
        traVar2.setVisibility(8);
        addView(traVar2, sye.d(-1, 60.0f, (of6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        k79 k79Var = new k79(R.raw.voice_outlined2, ol.M(34.0f), ol.M(32.0f), true, null);
        this.h = k79Var;
        this.n = new k79(R.raw.hand_1, ol.M(34.0f), ol.M(32.0f), true, null);
        n79 n79Var = new n79(context);
        this.f = n79Var;
        n79Var.setScaleType(ImageView.ScaleType.CENTER);
        n79Var.setAnimation(k79Var);
        eg0 f0 = wtb.f0(wtb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        n79Var.setBackground(f0);
        n79Var.setImportantForAccessibility(2);
        addView(n79Var, sye.d(48, -1.0f, (of6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        n79Var.setOnClickListener(new me5(this, b4));
        this.a = new sf5(ol.M(26.0f), ol.M(29.0f));
        setWillNotDraw(false);
        setFocusable(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x0121, code lost:
    
        if (r9 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0132, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0130, code lost:
    
        r7 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x012e, code lost:
    
        if (r9 == false) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0242 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02da  */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, tf5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z, boolean z2) {
        int w0;
        byte b;
        byte b2;
        boolean z3;
        boolean c;
        boolean c2;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        float M;
        int i2;
        boolean L;
        ?? r11;
        boolean z4;
        boolean z5;
        int w02;
        if (this.F == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.G.raise_hand_rating == 0) ? false : true;
        n79 n79Var = this.f;
        n79Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.G.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.b0 || !z9 || z8) {
                this.b0 = z9;
                boolean z10 = this.a0;
                of5 of5Var = this.W;
                if (z10) {
                    ol.r(of5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    ol.e3(of5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(s87.B1(this.G.peer));
        if (groupCallParticipant2 != null) {
            this.G = groupCallParticipant2;
        }
        boolean z11 = this.G.muted_by_you && !c();
        boolean z12 = !c() ? (!this.G.muted || (this.b0 && z8)) && !z11 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.b0 && z8);
        if (z12) {
            boolean z13 = this.G.can_self_unmute;
        }
        boolean isEmpty = TextUtils.isEmpty(this.G.about);
        this.P = false;
        of5 of5Var2 = this.V;
        ol.r(of5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    w0 = wtb.w0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    w02 = wtb.w0(null, wtb.jh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    w02 = wtb.w0(null, wtb.gh, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        ol.e3(of5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = w02;
                z3 = z5;
                w0 = i3;
                c = c();
                tra[] traVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                tra traVar = this.e;
                if (!c2) {
                }
                animatorSet = this.e0;
                if (animatorSet == null) {
                }
                if (z) {
                }
                animatorSet.cancel();
                this.e0 = null;
                if (z) {
                }
                if (!z) {
                }
            }
            z5 = false;
            if (z5) {
            }
            int i32 = w02;
            z3 = z5;
            w0 = i32;
            c = c();
            tra[] traVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            tra traVar2 = this.e;
            if (!c2) {
            }
            animatorSet = this.e0;
            if (animatorSet == null) {
            }
            if (z) {
            }
            animatorSet.cancel();
            this.e0 = null;
            if (z) {
            }
            if (!z) {
            }
        } else {
            if (this.b0 && z8) {
                w0 = wtb.w0(null, wtb.hh, false);
                b2 = 1;
                z3 = false;
                c = c();
                tra[] traVarArr22 = this.d;
                if (!c) {
                    uub.W(traVarArr22[4], this.U, null);
                }
                c2 = c();
                tra traVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                traVarArr22[4].k(of6.M0(2131743905, null));
                            } else {
                                traVarArr22[4].k(of6.M0(2131743904, null));
                            }
                            uub.W(traVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                traVarArr22[4].k(of6.M0(2131743902, null));
                            } else {
                                traVarArr22[4].k(of6.M0(2131743901, null));
                            }
                            uub.W(traVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        traVarArr22[4].k(of6.M0(2131743782, null));
                        uub.W(traVarArr22[4], wtb.gh, null);
                    } else {
                        traVarArr22[4].k(of6.M0(2131743903, null));
                        uub.W(traVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        traVar22.l(traVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        traVar22.setTag(R.id.theme_bind, null);
                        traVar22.setTextColor(traVarArr22[b2].getTextColor());
                    } else {
                        traVar22.l(ol.K2(this.G.about), false);
                        this.g0 = -1;
                        uub.W(traVar22, wtb.ih, null);
                    }
                } else if (isEmpty) {
                    traVarArr22[4].k("");
                    traVar22.l("", false);
                } else {
                    traVarArr22[4].k(ol.K2(this.G.about));
                    traVar22.l("", false);
                }
                animatorSet = this.e0;
                boolean z15 = animatorSet == null && !(b2 == this.Q && this.M == w0);
                if ((z || z15) && animatorSet != null) {
                    animatorSet.cancel();
                    this.e0 = null;
                }
                if (z || this.M != w0 || z15) {
                    if (!z) {
                        arrayList = new ArrayList();
                        int i4 = this.M;
                        this.M = w0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new on(this, i4, w0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = ne2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                traVarArr22[1].setLeftDrawable(this.d0);
                                tra traVar3 = traVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                traVar3.k(of6.a0("SpeakingWithVolume", null, 2131744985, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                traVarArr22[1].setLeftDrawable((Drawable) null);
                                traVarArr22[1].k(of6.M0(2131744986, null));
                            }
                        } else {
                            i = 0;
                        }
                        if (!c()) {
                            b(4);
                        } else if (!z || b2 != this.Q || z15) {
                            if (z) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Property property = View.ALPHA;
                                float f = -2.0f;
                                Property property2 = View.TRANSLATION_Y;
                                if (b2 == 0) {
                                    int i6 = i;
                                    while (i6 < traVarArr22.length) {
                                        tra traVar4 = traVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : ol.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(traVar4, (Property<tra, Float>) property2, fArr));
                                        tra traVar5 = traVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(traVar5, (Property<tra, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < traVarArr22.length) {
                                        tra traVar6 = traVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = ol.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(traVar6, (Property<tra, Float>) property2, fArr3));
                                        tra traVar7 = traVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(traVar7, (Property<tra, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.Q = b2;
                        }
                        sf5 sf5Var = this.a;
                        sf5Var.i = b2;
                        if (!z) {
                            sf5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.e0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.e0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.e0 = animatorSet3;
                            animatorSet3.addListener(new tz1(this, b2, (byte) 2));
                            this.e0.playTogether(arrayList);
                            this.e0.setDuration(180L);
                            this.e0.start();
                        }
                        if (!z && this.K == z12 && this.L == z3) {
                            z4 = i;
                        } else {
                            k79 k79Var = this.h;
                            if (z3) {
                                n79Var.setAnimation(k79Var);
                                k79Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    L = k79Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = k79Var.L(i2);
                            } else {
                                L = k79Var.L(84);
                                if (z) {
                                    k79Var.O(83, this.T);
                                } else {
                                    k79Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                k79Var.J(k79Var.f - 1, false, true);
                                n79Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        k79Var.I(63);
                                    } else if (z12 && this.L && !z3) {
                                        k79Var.I(0);
                                    } else if (z12) {
                                        k79Var.I(43);
                                    } else {
                                        k79Var.I(21);
                                    }
                                }
                                n79Var.d();
                                r11 = 0;
                            }
                            this.K = z12;
                            this.L = z3;
                            z4 = r11;
                        }
                        if (!this.b0) {
                            sf5Var.c(0.0d);
                        }
                        sf5Var.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.M = w0;
                    n79Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                    wtb.F1(n79Var.getDrawable(), w0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                sf5 sf5Var2 = this.a;
                sf5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                k79 k79Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.K = z12;
                this.L = z3;
                z4 = r11;
                if (!this.b0) {
                }
                sf5Var2.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                return;
            }
            w0 = wtb.w0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        tra[] traVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        tra traVar222 = this.e;
        if (!c2) {
        }
        animatorSet = this.e0;
        if (animatorSet == null) {
        }
        if (z) {
        }
        animatorSet.cancel();
        this.e0 = null;
        if (z) {
        }
        if (!z) {
        }
    }

    public final void b(int i) {
        tra[] traVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            traVarArr = this.d;
            if (i3 >= traVarArr.length) {
                break;
            }
            traVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < traVarArr.length) {
                traVarArr[i2].setTranslationY(i2 == i ? 0.0f : ol.M(-2.0f));
                traVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < traVarArr.length) {
            tra traVar = traVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = ol.M(i2 == 0 ? 2.0f : -2.0f);
            }
            traVar.setTranslationY(M);
            traVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
            i2++;
        }
    }

    public final boolean c() {
        long j = this.R;
        if (j > 0) {
            TLRPC.User user = this.H;
            return user != null && user.id == j;
        }
        TLRPC.Chat chat = this.I;
        return chat != null && chat.id == (-j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.O) {
            Paint paint = this.J;
            int alpha = paint.getAlpha();
            float f = this.f0;
            if (f != 0.0f) {
                paint.setAlpha((int) ((1.0f - f) * alpha));
            } else {
                paint.setAlpha((int) ((1.0f - this.d[4].getFullAlpha()) * alpha));
            }
            float M = of6.a0 ? 0.0f : ol.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        af0 af0Var = this.b;
        int measuredWidth = (af0Var.getMeasuredWidth() / 2) + af0Var.getLeft();
        int measuredHeight = (af0Var.getMeasuredHeight() / 2) + af0Var.getTop();
        sf5 sf5Var = this.a;
        sf5Var.f();
        if (this.f0 == 0.0f) {
            sf5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        af0Var.setScaleX(sf5Var.b());
        af0Var.setScaleY(sf5Var.b());
        float b = sf5Var.b();
        pf5 pf5Var = this.y;
        pf5Var.setScaleX(b);
        pf5Var.setScaleY(sf5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, le2 le2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = le2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long B1 = s87.B1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        tra traVar = this.c;
        af0 af0Var = this.b;
        oc0 oc0Var = this.E;
        bm bmVar = this.s;
        if (B1 > 0) {
            TLRPC.User X1 = yg7.s1(k5Var2.a).X1(Long.valueOf(B1));
            this.H = X1;
            this.I = null;
            int i = this.N.a;
            oc0Var.q(X1);
            traVar.l(lhc.r(this.H), false);
            c = uh3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    dk5 dk5Var = this.w;
                    if (dk5Var == null) {
                        dk5Var = new dk5(getContext());
                    }
                    this.w = dk5Var;
                    bmVar.g(dk5Var, z);
                } else if (uh3.f(user.emoji_status) != 0) {
                    bmVar.j(uh3.f(this.H.emoji_status), z);
                }
                bmVar.k(Integer.valueOf(wtb.w0(null, wtb.Ck, false)));
                traVar.i(bmVar);
                ImageReceiver imageReceiver = af0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    af0Var.n(cr5.e(fileLocation), "50_50", oc0Var, null);
                } else {
                    cr5 l = cr5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    af0Var.n(l, "50_50", oc0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                bmVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new rf5(ol.M(14.0f), ol.M(14.0f), this.x);
                }
                bmVar.g(this.x, z);
            }
            bmVar.k(Integer.valueOf(wtb.w0(null, wtb.Ck, false)));
            traVar.i(bmVar);
            ImageReceiver imageReceiver2 = af0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat M0 = yg7.s1(k5Var2.a).M0(Long.valueOf(-B1));
            this.I = M0;
            this.H = null;
            int i3 = this.N.a;
            oc0Var.p(M0);
            c = uh3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                traVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    dk5 dk5Var2 = this.w;
                    if (dk5Var2 == null) {
                        dk5Var2 = new dk5(getContext());
                    }
                    this.w = dk5Var2;
                    bmVar.g(dk5Var2, z);
                } else if (uh3.f(chat2.emoji_status) != 0) {
                    bmVar.j(uh3.f(this.I.emoji_status), z);
                } else {
                    bmVar.g(null, z);
                }
                af0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    af0Var.n(cr5.e(fileLocation), "50_50", oc0Var, null);
                } else {
                    cr5 a = cr5.a(1, this.I);
                    this.c0 = a != null;
                    af0Var.n(a, "50_50", oc0Var, this.I);
                }
            }
        }
        bm bmVar2 = this.r;
        if (c != 0) {
            bmVar2.j(c, z);
            traVar.setLeftDrawable(bmVar2);
            bmVar2.k(Integer.valueOf(wtb.w0(null, wtb.Ck, false)));
        } else {
            bmVar2.g(null, z);
            traVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = wtb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            n79 n79Var = this.f;
            n79Var.setColorFilter(porterDuffColorFilter);
            wtb.F1(n79Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public af0 getAvatarImageView() {
        return this.b;
    }

    public sf5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        tra traVar = this.e;
        if (TextUtils.isEmpty(traVar.getText()) || !this.c0) {
            traVar = this.d[4];
        }
        if (traVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return ol.M(8.0f) + traVar.getTop() + traVar.getTextHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.G;
    }

    public long getPeerId() {
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        if (groupCallParticipant == null) {
            return 0L;
        }
        return s87.B1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        bm bmVar = this.s;
        if (bmVar != null) {
            bmVar.a();
        }
        bm bmVar2 = this.r;
        if (bmVar2 != null) {
            bmVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            ol.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        bm bmVar = this.s;
        if (bmVar != null) {
            bmVar.b();
        }
        bm bmVar2 = this.r;
        if (bmVar2 != null) {
            bmVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, of6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742931 : 2131742868, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        tra[] traVarArr = this.d;
        if (z) {
            traVarArr[4].setTranslationY(0.0f);
        } else {
            traVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        sf5 sf5Var = this.a;
        if (d <= 1.5d) {
            sf5Var.c(0.0d);
            return;
        }
        boolean z = this.a0;
        of5 of5Var = this.W;
        if (z) {
            ol.r(of5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        sf5Var.c(d);
        ol.e3(of5Var, 500L);
        this.a0 = true;
    }

    public void setDrawAvatar(boolean z) {
        af0 af0Var = this.b;
        if (af0Var.getImageReceiver().R0 != z) {
            af0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.f0 = f;
        this.c.setTranslationX((of6.a0 ? ol.M(53.0f) : -ol.M(53.0f)) * f);
        boolean c = c();
        tra traVar = this.e;
        tra[] traVarArr = this.d;
        if (!c || f <= 0.0f) {
            traVar.setVisibility(8);
            for (int i = 0; i < traVarArr.length; i++) {
                if (TextUtils.isEmpty(traVarArr[4].getText()) || traVarArr[4].getLineCount() <= 1) {
                    traVarArr[i].setTranslationX((of6.a0 ? ol.M(53.0f) : -ol.M(53.0f)) * f);
                    traVarArr[i].h(0, 0);
                } else {
                    traVarArr[i].h(ol.M(92.0f), of6.a0 ? ol.M(48.0f) : ol.M(53.0f));
                    traVarArr[i].setFullAlpha(f);
                    traVarArr[i].setTranslationX(0.0f);
                    traVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            traVar.setTranslationX((of6.a0 ? -ol.M(53.0f) : ol.M(53.0f)) * f2);
            traVar.setVisibility(0);
            traVar.setAlpha(f);
            traVarArr[4].setAlpha(f2);
            tra traVar2 = traVarArr[4];
            boolean z = of6.a0;
            int M = ol.M(53.0f);
            if (!z) {
                M = -M;
            }
            traVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        n79 n79Var = this.f;
        n79Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        n79Var.setScaleX(f4);
        n79Var.setScaleY(f4);
        invalidate();
    }

    @Override // otb
    public final void updateColors() {
        tra traVar;
        tra[] traVarArr;
        tra traVar2;
        try {
            this.J.setColor(wtb.w0(null, wtb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (traVar = this.e) != null && (traVarArr = this.d) != null && i < traVarArr.length && (traVar2 = traVarArr[i]) != null) {
                uub.a0(traVar2);
                traVar.setTextColor(traVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(tf5 tf5Var) {
    }
}
