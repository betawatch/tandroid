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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class td5 extends FrameLayout implements tqb {
    public final rc0 E;
    public be2 F;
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
    public final od5 S;
    public final od5 T;
    public int U;
    public final od5 V;
    public final od5 W;
    public final sd5 a;
    public boolean a0;
    public final df0 b;
    public boolean b0;
    public final yoa c;
    public boolean c0;
    public final yoa[] d;
    public final Drawable d0;
    public final yoa e;
    public AnimatorSet e0;
    public final t49 f;
    public float f0;
    public int g0;
    public final q49 h;
    public final q49 n;
    public final um r;
    public final um s;
    public di5 w;
    public Drawable x;
    public final pd5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [od5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [od5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [od5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [od5] */
    public td5(Context context) {
        super(context);
        this.d = new yoa[5];
        final byte b = 0;
        this.S = new Runnable(this) { // from class: od5
            public final /* synthetic */ td5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                td5 td5Var = this.b;
                switch (b2) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        break;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = op7.E1;
                        if (nextInt >= 32) {
                            int i3 = op7.O3;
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
                        q49Var2.K(i2);
                        q49Var2.N(i2 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i);
                        t49Var.d();
                        break;
                    case 2:
                        td5Var.a(true, true);
                        break;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        break;
                    default:
                        td5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.T = new Runnable(this) { // from class: od5
            public final /* synthetic */ td5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                td5 td5Var = this.b;
                switch (b22) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        break;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = op7.E1;
                        if (nextInt >= 32) {
                            int i3 = op7.O3;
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
                        q49Var2.K(i2);
                        q49Var2.N(i2 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i);
                        t49Var.d();
                        break;
                    case 2:
                        td5Var.a(true, true);
                        break;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        break;
                    default:
                        td5Var.a(true, true);
                        break;
                }
            }
        };
        this.U = brb.ih;
        final byte b3 = 2;
        this.V = new Runnable(this) { // from class: od5
            public final /* synthetic */ td5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                td5 td5Var = this.b;
                switch (b22) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        break;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = op7.E1;
                        if (nextInt >= 32) {
                            int i3 = op7.O3;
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
                        q49Var2.K(i2);
                        q49Var2.N(i2 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i);
                        t49Var.d();
                        break;
                    case 2:
                        td5Var.a(true, true);
                        break;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        break;
                    default:
                        td5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.W = new Runnable(this) { // from class: od5
            public final /* synthetic */ td5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                td5 td5Var = this.b;
                switch (b22) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        break;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = op7.E1;
                        if (nextInt >= 32) {
                            int i3 = op7.O3;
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
                        q49Var2.K(i2);
                        q49Var2.N(i2 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i);
                        t49Var.d();
                        break;
                    case 2:
                        td5Var.a(true, true);
                        break;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        break;
                    default:
                        td5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: od5
            public final /* synthetic */ td5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                td5 td5Var = this.b;
                switch (b22) {
                    case 0:
                        td5Var.n.N(0, null);
                        q49 q49Var = td5Var.h;
                        q49Var.N(0, null);
                        td5Var.f.setAnimation(q49Var);
                        break;
                    case 1:
                        t49 t49Var = td5Var.f;
                        q49 q49Var2 = td5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = op7.E1;
                        if (nextInt >= 32) {
                            int i3 = op7.O3;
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
                        q49Var2.K(i2);
                        q49Var2.N(i2 - 1, td5Var.S);
                        t49Var.setAnimation(q49Var2);
                        q49Var2.H(i);
                        t49Var.d();
                        break;
                    case 2:
                        td5Var.a(true, true);
                        break;
                    case 3:
                        td5Var.b0 = false;
                        td5Var.a(true, true);
                        td5Var.a.c(0.0d);
                        td5Var.a0 = false;
                        break;
                    default:
                        td5Var.a(true, true);
                        break;
                }
            }
        };
        this.g0 = -1;
        Paint paint = new Paint();
        this.J = paint;
        paint.setColor(brb.w0(null, brb.Xg, false));
        this.E = new rc0((wqb) null);
        setClipChildren(false);
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(24.0f));
        boolean z = nd6.a0;
        addView(df0Var, dve.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        pd5 pd5Var = new pd5(this, context);
        this.y = pd5Var;
        pd5Var.setSize(hm.L(26.0f));
        pd5Var.setProgressColor(-1);
        pd5Var.setNoProgress(false);
        boolean z2 = nd6.a0;
        addView(pd5Var, dve.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        hm.T3(pd5Var, false, 1.0f, true, false);
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        asb.W(yoaVar, brb.eh, null);
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(16);
        yoaVar.setDrawablePadding(hm.L(6.0f));
        yoaVar.setGravity((nd6.a0 ? 5 : 3) | 48);
        boolean z3 = nd6.a0;
        addView(yoaVar, dve.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new um(hm.L(20.0f), 9, yoaVar, false);
        this.s = new um(hm.L(20.0f), 9, yoaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.d0 = drawable;
        asb.x(this, drawable, brb.hh, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            yoa[] yoaVarArr = this.d;
            if (i >= yoaVarArr.length) {
                break;
            }
            yoaVarArr[i] = new qd5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((nd6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                asb.W(this.d[i], brb.ih, null);
                View view = this.d[i];
                boolean z4 = nd6.a0;
                addView(view, dve.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    asb.W(this.d[i], brb.gh, null);
                    this.d[i].k(nd6.M0(2131748599, null));
                } else if (i == 1) {
                    asb.W(this.d[i], brb.hh, null);
                    this.d[i].k(nd6.M0(2131744967, null));
                    this.d[i].setDrawablePadding(hm.L(2.0f));
                } else if (i == 2) {
                    asb.W(this.d[i], brb.jh, null);
                    this.d[i].k(nd6.M0(2131742977, null));
                } else if (i == 3) {
                    asb.W(this.d[i], brb.gh, null);
                    this.d[i].k(nd6.M0(2131742549, null));
                }
                View view2 = this.d[i];
                boolean z5 = nd6.a0;
                addView(view2, dve.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        yoa yoaVar2 = new yoa(context);
        this.e = yoaVar2;
        yoaVar2.setMaxLines(3);
        yoaVar2.setTextSize(15);
        asb.W(yoaVar2, brb.ih, null);
        yoaVar2.setVisibility(8);
        addView(yoaVar2, dve.d(-1, 60.0f, (nd6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        q49 q49Var = new q49(R.raw.voice_outlined2, hm.L(34.0f), hm.L(32.0f), true, null);
        this.h = q49Var;
        this.n = new q49(R.raw.hand_1, hm.L(34.0f), hm.L(32.0f), true, null);
        t49 t49Var = new t49(context);
        this.f = t49Var;
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        t49Var.setAnimation(q49Var);
        hg0 f0 = brb.f0(brb.w0(null, this.U, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(f0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        t49Var.setBackground(f0);
        t49Var.setImportantForAccessibility(2);
        addView(t49Var, dve.d(48, -1.0f, (nd6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        t49Var.setOnClickListener(new fc5(this, b5));
        this.a = new sd5(hm.L(26.0f), hm.L(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, td5] */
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
        float L;
        int i2;
        boolean K;
        ?? r11;
        boolean z4;
        boolean z5;
        int w02;
        if (this.F == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.G.raise_hand_rating == 0) ? false : true;
        t49 t49Var = this.f;
        t49Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.G;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.G.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.b0 || !z9 || z8) {
                this.b0 = z9;
                boolean z10 = this.a0;
                od5 od5Var = this.W;
                if (z10) {
                    hm.r(od5Var);
                    this.a0 = false;
                }
                if (this.b0) {
                    hm.d3(od5Var, 500 - uptimeMillis);
                    this.a0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.F.d.f(s67.B1(this.G.peer));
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
        od5 od5Var2 = this.V;
        hm.r(od5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.G;
        if ((groupCallParticipant3.muted && !this.b0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    w0 = brb.w0(null, this.U, false);
                    this.P = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    w02 = brb.w0(null, brb.jh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    w02 = brb.w0(null, brb.gh, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.G.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        hm.d3(od5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = w02;
                z3 = z5;
                w0 = i3;
                c = c();
                yoa[] yoaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                yoa yoaVar = this.e;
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
            yoa[] yoaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            yoa yoaVar2 = this.e;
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
                w0 = brb.w0(null, brb.hh, false);
                b2 = 1;
                z3 = false;
                c = c();
                yoa[] yoaVarArr22 = this.d;
                if (!c) {
                    asb.W(yoaVarArr22[4], this.U, null);
                }
                c2 = c();
                yoa yoaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.c0;
                    if (isEmpty) {
                        TLRPC.User user = this.H;
                        if (z14) {
                            if (user != null) {
                                yoaVarArr22[4].k(nd6.M0(2131743887, null));
                            } else {
                                yoaVarArr22[4].k(nd6.M0(2131743886, null));
                            }
                            asb.W(yoaVarArr22[4], this.U, null);
                        } else {
                            if (user != null) {
                                yoaVarArr22[4].k(nd6.M0(2131743884, null));
                            } else {
                                yoaVarArr22[4].k(nd6.M0(2131743883, null));
                            }
                            asb.W(yoaVarArr22[4], this.U, null);
                        }
                    } else if (z14) {
                        yoaVarArr22[4].k(nd6.M0(2131743764, null));
                        asb.W(yoaVarArr22[4], brb.gh, null);
                    } else {
                        yoaVarArr22[4].k(nd6.M0(2131743885, null));
                        asb.W(yoaVarArr22[4], this.U, null);
                    }
                    if (isEmpty) {
                        yoaVar22.l(yoaVarArr22[b2].getText(), false);
                        this.g0 = b2;
                        yoaVar22.setTag(R.id.theme_bind, null);
                        yoaVar22.setTextColor(yoaVarArr22[b2].getTextColor());
                    } else {
                        yoaVar22.l(hm.J2(this.G.about), false);
                        this.g0 = -1;
                        asb.W(yoaVar22, brb.ih, null);
                    }
                } else if (isEmpty) {
                    yoaVarArr22[4].k("");
                    yoaVar22.l("", false);
                } else {
                    yoaVarArr22[4].k(hm.J2(this.G.about));
                    yoaVar22.l("", false);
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
                        ofFloat.addUpdateListener(new co(this, i4, w0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = de2.H(this.G);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                yoaVarArr22[1].setLeftDrawable(this.d0);
                                yoa yoaVar3 = yoaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                yoaVar3.k(nd6.a0("SpeakingWithVolume", null, 2131744966, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                yoaVarArr22[1].setLeftDrawable((Drawable) null);
                                yoaVarArr22[1].k(nd6.M0(2131744967, null));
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
                                    while (i6 < yoaVarArr22.length) {
                                        yoa yoaVar4 = yoaVarArr22[i6];
                                        float L2 = i6 == b2 ? 0.0f : hm.L(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = L2;
                                        arrayList.add(ObjectAnimator.ofFloat(yoaVar4, (Property<yoa, Float>) property2, fArr));
                                        yoa yoaVar5 = yoaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(yoaVar5, (Property<yoa, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < yoaVarArr22.length) {
                                        yoa yoaVar6 = yoaVarArr22[i7];
                                        if (i7 == b2) {
                                            L = 0.0f;
                                        } else {
                                            L = hm.L(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = L;
                                        arrayList.add(ObjectAnimator.ofFloat(yoaVar6, (Property<yoa, Float>) property2, fArr3));
                                        yoa yoaVar7 = yoaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(yoaVar7, (Property<yoa, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.Q = b2;
                        }
                        sd5 sd5Var = this.a;
                        sd5Var.i = b2;
                        if (!z) {
                            sd5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.e0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.e0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.e0 = animatorSet3;
                            animatorSet3.addListener(new rz1(this, b2, (byte) 2));
                            this.e0.playTogether(arrayList);
                            this.e0.setDuration(180L);
                            this.e0.start();
                        }
                        if (!z && this.K == z12 && this.L == z3) {
                            z4 = i;
                        } else {
                            q49 q49Var = this.h;
                            if (z3) {
                                t49Var.setAnimation(q49Var);
                                q49Var.N(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.L) {
                                    K = q49Var.K(21);
                                } else {
                                    i2 = 64;
                                }
                                K = q49Var.K(i2);
                            } else {
                                K = q49Var.K(84);
                                if (z) {
                                    q49Var.N(83, this.T);
                                } else {
                                    q49Var.N(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                q49Var.I(q49Var.f - 1, false, true);
                                t49Var.invalidate();
                            } else {
                                if (K) {
                                    if (b2 == 3) {
                                        q49Var.H(63);
                                    } else if (z12 && this.L && !z3) {
                                        q49Var.H(0);
                                    } else if (z12) {
                                        q49Var.H(43);
                                    } else {
                                        q49Var.H(21);
                                    }
                                }
                                t49Var.d();
                                r11 = 0;
                            }
                            this.K = z12;
                            this.L = z3;
                            z4 = r11;
                        }
                        if (!this.b0) {
                            sd5Var.c(0.0d);
                        }
                        sd5Var.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.M = w0;
                    t49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                    brb.F1(t49Var.getDrawable(), w0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                sd5 sd5Var2 = this.a;
                sd5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                q49 q49Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.K = z12;
                this.L = z3;
                z4 = r11;
                if (!this.b0) {
                }
                sd5Var2.e(this, (this.b0 || this.f0 != 0.0f) ? z4 : true);
                return;
            }
            w0 = brb.w0(null, this.U, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.P = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        yoa[] yoaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        yoa yoaVar222 = this.e;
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
        yoa[] yoaVarArr;
        float L;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            yoaVarArr = this.d;
            if (i3 >= yoaVarArr.length) {
                break;
            }
            yoaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < yoaVarArr.length) {
                yoaVarArr[i2].setTranslationY(i2 == i ? 0.0f : hm.L(-2.0f));
                yoaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < yoaVarArr.length) {
            yoa yoaVar = yoaVarArr[i2];
            if (i2 == i) {
                L = 0.0f;
            } else {
                L = hm.L(i2 == 0 ? 2.0f : -2.0f);
            }
            yoaVar.setTranslationY(L);
            yoaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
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
            float L = nd6.a0 ? 0.0f : hm.L(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(L, getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        df0 df0Var = this.b;
        int measuredWidth = (df0Var.getMeasuredWidth() / 2) + df0Var.getLeft();
        int measuredHeight = (df0Var.getMeasuredHeight() / 2) + df0Var.getTop();
        sd5 sd5Var = this.a;
        sd5Var.f();
        if (this.f0 == 0.0f) {
            sd5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        df0Var.setScaleX(sd5Var.b());
        df0Var.setScaleY(sd5Var.b());
        float b = sd5Var.b();
        pd5 pd5Var = this.y;
        pd5Var.setScaleX(b);
        pd5Var.setScaleY(sd5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, be2 be2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.F = be2Var;
        this.N = k5Var;
        this.R = j;
        this.G = groupCallParticipant;
        long B1 = s67.B1(groupCallParticipant.peer);
        k5 k5Var2 = this.N;
        yoa yoaVar = this.c;
        df0 df0Var = this.b;
        rc0 rc0Var = this.E;
        um umVar = this.s;
        if (B1 > 0) {
            TLRPC.User Y1 = ye7.t1(k5Var2.a).Y1(Long.valueOf(B1));
            this.H = Y1;
            this.I = null;
            int i = this.N.a;
            rc0Var.q(Y1);
            yoaVar.l(nec.r(this.H), false);
            c = fh3.c(this.H);
            TLRPC.User user = this.H;
            if (user != null) {
                if (user.verified) {
                    di5 di5Var = this.w;
                    if (di5Var == null) {
                        di5Var = new di5(getContext());
                    }
                    this.w = di5Var;
                    umVar.g(di5Var, z);
                } else if (fh3.f(user.emoji_status) != 0) {
                    umVar.j(fh3.f(this.H.emoji_status), z);
                }
                umVar.k(Integer.valueOf(brb.w0(null, brb.Ck, false)));
                yoaVar.i(umVar);
                ImageReceiver imageReceiver = df0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.c0 = true;
                    df0Var.n(ep5.e(fileLocation), "50_50", rc0Var, null);
                } else {
                    ep5 l = ep5.l(i2, 1, this.H);
                    this.c0 = l != null;
                    df0Var.n(l, "50_50", rc0Var, this.H);
                }
            }
            TLRPC.User user2 = this.H;
            if (user2 == null || !user2.premium) {
                umVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new rd5(hm.L(14.0f), hm.L(14.0f), this.x);
                }
                umVar.g(this.x, z);
            }
            umVar.k(Integer.valueOf(brb.w0(null, brb.Ck, false)));
            yoaVar.i(umVar);
            ImageReceiver imageReceiver2 = df0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat N0 = ye7.t1(k5Var2.a).N0(Long.valueOf(-B1));
            this.I = N0;
            this.H = null;
            int i3 = this.N.a;
            rc0Var.p(N0);
            c = fh3.c(this.I);
            TLRPC.Chat chat = this.I;
            if (chat != null) {
                yoaVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.I;
                if (chat2.verified) {
                    di5 di5Var2 = this.w;
                    if (di5Var2 == null) {
                        di5Var2 = new di5(getContext());
                    }
                    this.w = di5Var2;
                    umVar.g(di5Var2, z);
                } else if (fh3.f(chat2.emoji_status) != 0) {
                    umVar.j(fh3.f(this.I.emoji_status), z);
                } else {
                    umVar.g(null, z);
                }
                df0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.c0 = true;
                    df0Var.n(ep5.e(fileLocation), "50_50", rc0Var, null);
                } else {
                    ep5 a = ep5.a(1, this.I);
                    this.c0 = a != null;
                    df0Var.n(a, "50_50", rc0Var, this.I);
                }
            }
        }
        um umVar2 = this.r;
        if (c != 0) {
            umVar2.j(c, z);
            yoaVar.setLeftDrawable(umVar2);
            umVar2.k(Integer.valueOf(brb.w0(null, brb.Ck, false)));
        } else {
            umVar2.g(null, z);
            yoaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.U != i) {
            if (this.P) {
                this.M = brb.w0(null, i, false);
            }
            this.U = i;
        }
        if (this.P) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            t49 t49Var = this.f;
            t49Var.setColorFilter(porterDuffColorFilter);
            brb.F1(t49Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public df0 getAvatarImageView() {
        return this.b;
    }

    public sd5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        yoa yoaVar = this.e;
        if (TextUtils.isEmpty(yoaVar.getText()) || !this.c0) {
            yoaVar = this.d[4];
        }
        if (yoaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return hm.L(8.0f) + yoaVar.getTop() + yoaVar.getTextHeight();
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
        return s67.B1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        um umVar = this.s;
        if (umVar != null) {
            umVar.a();
        }
        um umVar2 = this.r;
        if (umVar2 != null) {
            umVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.a0) {
            hm.r(this.W);
            this.a0 = false;
        }
        AnimatorSet animatorSet = this.e0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        um umVar = this.s;
        if (umVar != null) {
            umVar.b();
        }
        um umVar2 = this.r;
        if (umVar2 != null) {
            umVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.G;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, nd6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742913 : 2131742850, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        yoa[] yoaVarArr = this.d;
        if (z) {
            yoaVarArr[4].setTranslationY(0.0f);
        } else {
            yoaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        sd5 sd5Var = this.a;
        if (d <= 1.5d) {
            sd5Var.c(0.0d);
            return;
        }
        boolean z = this.a0;
        od5 od5Var = this.W;
        if (z) {
            hm.r(od5Var);
        }
        if (!this.b0) {
            this.b0 = true;
            a(true, false);
        }
        sd5Var.c(d);
        hm.d3(od5Var, 500L);
        this.a0 = true;
    }

    public void setDrawAvatar(boolean z) {
        df0 df0Var = this.b;
        if (df0Var.getImageReceiver().R0 != z) {
            df0Var.getImageReceiver().v0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.f0 = f;
        this.c.setTranslationX((nd6.a0 ? hm.L(53.0f) : -hm.L(53.0f)) * f);
        boolean c = c();
        yoa yoaVar = this.e;
        yoa[] yoaVarArr = this.d;
        if (!c || f <= 0.0f) {
            yoaVar.setVisibility(8);
            for (int i = 0; i < yoaVarArr.length; i++) {
                if (TextUtils.isEmpty(yoaVarArr[4].getText()) || yoaVarArr[4].getLineCount() <= 1) {
                    yoaVarArr[i].setTranslationX((nd6.a0 ? hm.L(53.0f) : -hm.L(53.0f)) * f);
                    yoaVarArr[i].h(0, 0);
                } else {
                    yoaVarArr[i].h(hm.L(92.0f), nd6.a0 ? hm.L(48.0f) : hm.L(53.0f));
                    yoaVarArr[i].setFullAlpha(f);
                    yoaVarArr[i].setTranslationX(0.0f);
                    yoaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            yoaVar.setTranslationX((nd6.a0 ? -hm.L(53.0f) : hm.L(53.0f)) * f2);
            yoaVar.setVisibility(0);
            yoaVar.setAlpha(f);
            yoaVarArr[4].setAlpha(f2);
            yoa yoaVar2 = yoaVarArr[4];
            boolean z = nd6.a0;
            int L = hm.L(53.0f);
            if (!z) {
                L = -L;
            }
            yoaVar2.setTranslationX(L * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.b0 && f == 0.0f);
        float f3 = 1.0f - f;
        t49 t49Var = this.f;
        t49Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        t49Var.setScaleX(f4);
        t49Var.setScaleY(f4);
        invalidate();
    }

    @Override // tqb
    public final void updateColors() {
        yoa yoaVar;
        yoa[] yoaVarArr;
        yoa yoaVar2;
        try {
            this.J.setColor(brb.w0(null, brb.Xg, false));
            int i = this.g0;
            if (i >= 0 && (yoaVar = this.e) != null && (yoaVarArr = this.d) != null && i < yoaVarArr.length && (yoaVar2 = yoaVarArr[i]) != null) {
                asb.a0(yoaVar2);
                yoaVar.setTextColor(yoaVarArr[this.g0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(td5 td5Var) {
    }
}
