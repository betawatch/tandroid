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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class si5 extends FrameLayout implements tie {
    public final sd0 H;
    public ne2 I;
    public d1c J;
    public qzc K;
    public tub L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public j5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final ni5 V;
    public final ni5 W;
    public final ri5 a;
    public int a0;
    public final cg0 b;
    public final ni5 b0;
    public final hua c;
    public final ni5 c0;
    public final hua[] d;
    public boolean d0;
    public final hua e;
    public boolean e0;
    public final sa9 f;
    public boolean f0;
    public final Drawable g0;
    public final pa9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final pa9 n;
    public final an r;
    public final an s;
    public xm5 w;
    public Drawable x;
    public final oi5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [ni5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [ni5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ni5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [ni5] */
    public si5(Context context) {
        super(context);
        this.d = new hua[5];
        final byte b = 0;
        this.V = new Runnable(this) { // from class: ni5
            public final /* synthetic */ si5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                si5 si5Var = this.b;
                switch (b2) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        break;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = yv7.E1;
                        if (nextInt >= 32) {
                            int i3 = yv7.P3;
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
                        pa9Var2.L(i2);
                        pa9Var2.O(i2 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i);
                        sa9Var.d();
                        break;
                    case 2:
                        si5Var.a(true, true);
                        break;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        break;
                    default:
                        si5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.W = new Runnable(this) { // from class: ni5
            public final /* synthetic */ si5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                si5 si5Var = this.b;
                switch (b22) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        break;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = yv7.E1;
                        if (nextInt >= 32) {
                            int i3 = yv7.P3;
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
                        pa9Var2.L(i2);
                        pa9Var2.O(i2 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i);
                        sa9Var.d();
                        break;
                    case 2:
                        si5Var.a(true, true);
                        break;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        break;
                    default:
                        si5Var.a(true, true);
                        break;
                }
            }
        };
        this.a0 = aje.ah;
        final byte b3 = 2;
        this.b0 = new Runnable(this) { // from class: ni5
            public final /* synthetic */ si5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                si5 si5Var = this.b;
                switch (b22) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        break;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = yv7.E1;
                        if (nextInt >= 32) {
                            int i3 = yv7.P3;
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
                        pa9Var2.L(i2);
                        pa9Var2.O(i2 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i);
                        sa9Var.d();
                        break;
                    case 2:
                        si5Var.a(true, true);
                        break;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        break;
                    default:
                        si5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.c0 = new Runnable(this) { // from class: ni5
            public final /* synthetic */ si5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                si5 si5Var = this.b;
                switch (b22) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        break;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = yv7.E1;
                        if (nextInt >= 32) {
                            int i3 = yv7.P3;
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
                        pa9Var2.L(i2);
                        pa9Var2.O(i2 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i);
                        sa9Var.d();
                        break;
                    case 2:
                        si5Var.a(true, true);
                        break;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        break;
                    default:
                        si5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: ni5
            public final /* synthetic */ si5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                si5 si5Var = this.b;
                switch (b22) {
                    case 0:
                        si5Var.n.O(0, null);
                        pa9 pa9Var = si5Var.h;
                        pa9Var.O(0, null);
                        si5Var.f.setAnimation(pa9Var);
                        break;
                    case 1:
                        sa9 sa9Var = si5Var.f;
                        pa9 pa9Var2 = si5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = yv7.E1;
                        if (nextInt >= 32) {
                            int i3 = yv7.P3;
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
                        pa9Var2.L(i2);
                        pa9Var2.O(i2 - 1, si5Var.V);
                        sa9Var.setAnimation(pa9Var2);
                        pa9Var2.I(i);
                        sa9Var.d();
                        break;
                    case 2:
                        si5Var.a(true, true);
                        break;
                    case 3:
                        si5Var.e0 = false;
                        si5Var.a(true, true);
                        si5Var.a.c(0.0d);
                        si5Var.d0 = false;
                        break;
                    default:
                        si5Var.a(true, true);
                        break;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(aje.v0(null, aje.Pg, false));
        this.H = new sd0((wie) null);
        setClipChildren(false);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z = ki6.a0;
        addView(cg0Var, nqh.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        oi5 oi5Var = new oi5(this, context);
        this.y = oi5Var;
        oi5Var.setSize(nm.M(26.0f));
        oi5Var.setProgressColor(-1);
        oi5Var.setNoProgress(false);
        boolean z2 = ki6.a0;
        addView(oi5Var, nqh.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        nm.Y3(oi5Var, false, 1.0f, true, false);
        hua huaVar = new hua(context);
        this.c = huaVar;
        cke.W(huaVar, aje.Wg, null);
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(16);
        huaVar.setDrawablePadding(nm.M(6.0f));
        huaVar.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z3 = ki6.a0;
        addView(huaVar, nqh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new an(nm.M(20.0f), 9, huaVar, false);
        this.s = new an(nm.M(20.0f), 9, huaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.g0 = drawable;
        cke.x(this, drawable, aje.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            hua[] huaVarArr = this.d;
            if (i >= huaVarArr.length) {
                break;
            }
            huaVarArr[i] = new pi5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((ki6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                cke.W(this.d[i], aje.ah, null);
                View view = this.d[i];
                boolean z4 = ki6.a0;
                addView(view, nqh.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    cke.W(this.d[i], aje.Yg, null);
                    this.d[i].k(ki6.M0(2131748516, null));
                } else if (i == 1) {
                    cke.W(this.d[i], aje.Zg, null);
                    this.d[i].k(ki6.M0(2131744798, null));
                    this.d[i].setDrawablePadding(nm.M(2.0f));
                } else if (i == 2) {
                    cke.W(this.d[i], aje.bh, null);
                    this.d[i].k(ki6.M0(2131742802, null));
                } else if (i == 3) {
                    cke.W(this.d[i], aje.Yg, null);
                    this.d[i].k(ki6.M0(2131742296, null));
                }
                View view2 = this.d[i];
                boolean z5 = ki6.a0;
                addView(view2, nqh.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        hua huaVar2 = new hua(context);
        this.e = huaVar2;
        huaVar2.setMaxLines(3);
        huaVar2.setTextSize(15);
        cke.W(huaVar2, aje.ah, null);
        byte b6 = 8;
        huaVar2.setVisibility(8);
        addView(huaVar2, nqh.d(-1, 60.0f, (ki6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        pa9 pa9Var = new pa9(R.raw.voice_outlined2, nm.M(34.0f), nm.M(32.0f), true, null);
        this.h = pa9Var;
        this.n = new pa9(R.raw.hand_1, nm.M(34.0f), nm.M(32.0f), true, null);
        sa9 sa9Var = new sa9(context);
        this.f = sa9Var;
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        sa9Var.setAnimation(pa9Var);
        wu9 d0 = aje.d0(aje.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        sa9Var.setBackground(d0);
        sa9Var.setImportantForAccessibility(2);
        addView(sa9Var, nqh.d(48, -1.0f, (ki6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        sa9Var.setOnClickListener(new s35(this, b6));
        this.a = new ri5(nm.M(26.0f), nm.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, si5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z, boolean z2) {
        int v0;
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
        int v02;
        if (this.I == null) {
            return;
        }
        boolean z6 = true;
        boolean z7 = (c() && this.J.raise_hand_rating == 0) ? false : true;
        sa9 sa9Var = this.f;
        sa9Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        d1c d1cVar = this.J;
        boolean z8 = elapsedRealtime - d1cVar.lastVoiceUpdateTime < 500 ? d1cVar.hasVoiceDelayed : d1cVar.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.J.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.e0 || !z9 || z8) {
                this.e0 = z9;
                boolean z10 = this.d0;
                ni5 ni5Var = this.c0;
                if (z10) {
                    nm.r(ni5Var);
                    this.d0 = false;
                }
                if (this.e0) {
                    nm.i3(ni5Var, 500 - uptimeMillis);
                    this.d0 = true;
                }
            }
        }
        d1c d1cVar2 = (d1c) this.I.d.f(xa7.G1(this.J.peer));
        if (d1cVar2 != null) {
            this.J = d1cVar2;
        }
        boolean z11 = this.J.muted_by_you && !c();
        boolean z12 = !c() ? (!this.J.muted || (this.e0 && z8)) && !z11 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e0 && z8);
        if (z12) {
            boolean z13 = this.J.can_self_unmute;
        }
        boolean isEmpty = TextUtils.isEmpty(this.J.about);
        this.S = false;
        ni5 ni5Var2 = this.b0;
        nm.r(ni5Var2);
        d1c d1cVar3 = this.J;
        if ((d1cVar3.muted && !this.e0) || z11) {
            if (d1cVar3.can_self_unmute) {
                if (!z11) {
                    v0 = aje.v0(null, this.a0, false);
                    this.S = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (d1cVar3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    v02 = aje.v0(null, aje.bh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    v02 = aje.v0(null, aje.Yg, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.J.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        nm.i3(ni5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = v02;
                z3 = z5;
                v0 = i3;
                c = c();
                hua[] huaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                hua huaVar = this.e;
                if (!c2) {
                }
                animatorSet = this.h0;
                if (animatorSet == null) {
                }
                if (z) {
                }
                animatorSet.cancel();
                this.h0 = null;
                if (z) {
                }
                if (!z) {
                }
            }
            z5 = false;
            if (z5) {
            }
            int i32 = v02;
            z3 = z5;
            v0 = i32;
            c = c();
            hua[] huaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            hua huaVar2 = this.e;
            if (!c2) {
            }
            animatorSet = this.h0;
            if (animatorSet == null) {
            }
            if (z) {
            }
            animatorSet.cancel();
            this.h0 = null;
            if (z) {
            }
            if (!z) {
            }
        } else {
            if (this.e0 && z8) {
                v0 = aje.v0(null, aje.Zg, false);
                b2 = 1;
                z3 = false;
                c = c();
                hua[] huaVarArr22 = this.d;
                if (!c) {
                    cke.W(huaVarArr22[4], this.a0, null);
                }
                c2 = c();
                hua huaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.f0;
                    if (isEmpty) {
                        qzc qzcVar = this.K;
                        if (z14) {
                            if (qzcVar != null) {
                                huaVarArr22[4].k(ki6.M0(2131743715, null));
                            } else {
                                huaVarArr22[4].k(ki6.M0(2131743714, null));
                            }
                            cke.W(huaVarArr22[4], this.a0, null);
                        } else {
                            if (qzcVar != null) {
                                huaVarArr22[4].k(ki6.M0(2131743712, null));
                            } else {
                                huaVarArr22[4].k(ki6.M0(2131743711, null));
                            }
                            cke.W(huaVarArr22[4], this.a0, null);
                        }
                    } else if (z14) {
                        huaVarArr22[4].k(ki6.M0(2131743592, null));
                        cke.W(huaVarArr22[4], aje.Yg, null);
                    } else {
                        huaVarArr22[4].k(ki6.M0(2131743713, null));
                        cke.W(huaVarArr22[4], this.a0, null);
                    }
                    if (isEmpty) {
                        huaVar22.l(huaVarArr22[b2].getText(), false);
                        this.j0 = b2;
                        huaVar22.setTag(R.id.theme_bind, null);
                        huaVar22.setTextColor(huaVarArr22[b2].getTextColor());
                    } else {
                        huaVar22.l(nm.O2(this.J.about), false);
                        this.j0 = -1;
                        cke.W(huaVar22, aje.ah, null);
                    }
                } else if (isEmpty) {
                    huaVarArr22[4].k("");
                    huaVar22.l("", false);
                } else {
                    huaVarArr22[4].k(nm.O2(this.J.about));
                    huaVar22.l("", false);
                }
                animatorSet = this.h0;
                boolean z15 = animatorSet == null && !(b2 == this.T && this.P == v0);
                if ((z || z15) && animatorSet != null) {
                    animatorSet.cancel();
                    this.h0 = null;
                }
                if (z || this.P != v0 || z15) {
                    if (!z) {
                        arrayList = new ArrayList();
                        int i4 = this.P;
                        this.P = v0;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new po(this, i4, v0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = pe2.H(this.J);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                huaVarArr22[1].setLeftDrawable(this.g0);
                                hua huaVar3 = huaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                huaVar3.k(ki6.a0("SpeakingWithVolume", null, 2131744797, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                huaVarArr22[1].setLeftDrawable((Drawable) null);
                                huaVarArr22[1].k(ki6.M0(2131744798, null));
                            }
                        } else {
                            i = 0;
                        }
                        if (!c()) {
                            b(4);
                        } else if (!z || b2 != this.T || z15) {
                            if (z) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Property property = View.ALPHA;
                                float f = -2.0f;
                                Property property2 = View.TRANSLATION_Y;
                                if (b2 == 0) {
                                    int i6 = i;
                                    while (i6 < huaVarArr22.length) {
                                        hua huaVar4 = huaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : nm.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(huaVar4, (Property<hua, Float>) property2, fArr));
                                        hua huaVar5 = huaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(huaVar5, (Property<hua, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < huaVarArr22.length) {
                                        hua huaVar6 = huaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = nm.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(huaVar6, (Property<hua, Float>) property2, fArr3));
                                        hua huaVar7 = huaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(huaVar7, (Property<hua, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.T = b2;
                        }
                        ri5 ri5Var = this.a;
                        ri5Var.i = b2;
                        if (!z) {
                            ri5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.h0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.h0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.h0 = animatorSet3;
                            animatorSet3.addListener(new ox1(this, b2, (byte) 2));
                            this.h0.playTogether(arrayList);
                            this.h0.setDuration(180L);
                            this.h0.start();
                        }
                        if (!z && this.N == z12 && this.O == z3) {
                            z4 = i;
                        } else {
                            pa9 pa9Var = this.h;
                            if (z3) {
                                sa9Var.setAnimation(pa9Var);
                                pa9Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.O) {
                                    L = pa9Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = pa9Var.L(i2);
                            } else {
                                L = pa9Var.L(84);
                                if (z) {
                                    pa9Var.O(83, this.W);
                                } else {
                                    pa9Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                pa9Var.J(pa9Var.f - 1, false, true);
                                sa9Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        pa9Var.I(63);
                                    } else if (z12 && this.O && !z3) {
                                        pa9Var.I(0);
                                    } else if (z12) {
                                        pa9Var.I(43);
                                    } else {
                                        pa9Var.I(21);
                                    }
                                }
                                sa9Var.d();
                                r11 = 0;
                            }
                            this.N = z12;
                            this.O = z3;
                            z4 = r11;
                        }
                        if (!this.e0) {
                            ri5Var.c(0.0d);
                        }
                        ri5Var.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.P = v0;
                    sa9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                    aje.G1(sa9Var.getDrawable(), v0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                ri5 ri5Var2 = this.a;
                ri5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                pa9 pa9Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.N = z12;
                this.O = z3;
                z4 = r11;
                if (!this.e0) {
                }
                ri5Var2.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                return;
            }
            v0 = aje.v0(null, this.a0, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.S = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        hua[] huaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        hua huaVar222 = this.e;
        if (!c2) {
        }
        animatorSet = this.h0;
        if (animatorSet == null) {
        }
        if (z) {
        }
        animatorSet.cancel();
        this.h0 = null;
        if (z) {
        }
        if (!z) {
        }
    }

    public final void b(int i) {
        hua[] huaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            huaVarArr = this.d;
            if (i3 >= huaVarArr.length) {
                break;
            }
            huaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < huaVarArr.length) {
                huaVarArr[i2].setTranslationY(i2 == i ? 0.0f : nm.M(-2.0f));
                huaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < huaVarArr.length) {
            hua huaVar = huaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = nm.M(i2 == 0 ? 2.0f : -2.0f);
            }
            huaVar.setTranslationY(M);
            huaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
            i2++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            qzc qzcVar = this.K;
            return qzcVar != null && qzcVar.id == j;
        }
        tub tubVar = this.L;
        return tubVar != null && tubVar.id == (-j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.R) {
            Paint paint = this.M;
            int alpha = paint.getAlpha();
            float f = this.i0;
            if (f != 0.0f) {
                paint.setAlpha((int) ((1.0f - f) * alpha));
            } else {
                paint.setAlpha((int) ((1.0f - this.d[4].getFullAlpha()) * alpha));
            }
            float M = ki6.a0 ? 0.0f : nm.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        cg0 cg0Var = this.b;
        int measuredWidth = (cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft();
        int measuredHeight = (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop();
        ri5 ri5Var = this.a;
        ri5Var.f();
        if (this.i0 == 0.0f) {
            ri5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        cg0Var.setScaleX(ri5Var.b());
        cg0Var.setScaleY(ri5Var.b());
        float b = ri5Var.b();
        oi5 oi5Var = this.y;
        oi5Var.setScaleX(b);
        oi5Var.setScaleY(ri5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(j5 j5Var, d1c d1cVar, ne2 ne2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.I = ne2Var;
        this.Q = j5Var;
        this.U = j;
        this.J = d1cVar;
        long G1 = xa7.G1(d1cVar.peer);
        j5 j5Var2 = this.Q;
        hua huaVar = this.c;
        cg0 cg0Var = this.b;
        sd0 sd0Var = this.H;
        an anVar = this.s;
        if (G1 > 0) {
            qzc b2 = gj7.w1(j5Var2.a).b2(Long.valueOf(G1));
            this.K = b2;
            this.L = null;
            int i = this.Q.a;
            sd0Var.p(b2);
            huaVar.l(n6f.r(this.K), false);
            c = fj3.c(this.K);
            qzc qzcVar = this.K;
            if (qzcVar != null) {
                if (qzcVar.verified) {
                    xm5 xm5Var = this.w;
                    if (xm5Var == null) {
                        xm5Var = new xm5(getContext());
                    }
                    this.w = xm5Var;
                    anVar.g(xm5Var, z);
                } else if (fj3.f(qzcVar.emoji_status) != 0) {
                    anVar.j(fj3.f(this.K.emoji_status), z);
                }
                anVar.k(Integer.valueOf(aje.v0(null, aje.uk, false)));
                huaVar.i(anVar);
                ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                int i2 = j5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.f0 = true;
                    cg0Var.m(yt5.e(fileLocation), "50_50", sd0Var, null);
                } else {
                    yt5 l = yt5.l(i2, 1, this.K);
                    this.f0 = l != null;
                    cg0Var.m(l, "50_50", sd0Var, this.K);
                }
            }
            qzc qzcVar2 = this.K;
            if (qzcVar2 == null || !qzcVar2.premium) {
                anVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new qi5(nm.M(14.0f), nm.M(14.0f), this.x);
                }
                anVar.g(this.x, z);
            }
            anVar.k(Integer.valueOf(aje.v0(null, aje.uk, false)));
            huaVar.i(anVar);
            ImageReceiver imageReceiver2 = cg0Var.getImageReceiver();
            int i22 = j5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            tub O0 = gj7.w1(j5Var2.a).O0(Long.valueOf(-G1));
            this.L = O0;
            this.K = null;
            int i3 = this.Q.a;
            sd0Var.o(O0);
            c = fj3.c(this.L);
            tub tubVar = this.L;
            if (tubVar != null) {
                huaVar.l(tubVar.title, false);
                tub tubVar2 = this.L;
                if (tubVar2.verified) {
                    xm5 xm5Var2 = this.w;
                    if (xm5Var2 == null) {
                        xm5Var2 = new xm5(getContext());
                    }
                    this.w = xm5Var2;
                    anVar.g(xm5Var2, z);
                } else if (fj3.f(tubVar2.emoji_status) != 0) {
                    anVar.j(fj3.f(this.L.emoji_status), z);
                } else {
                    anVar.g(null, z);
                }
                cg0Var.getImageReceiver().d = j5Var.a;
                if (fileLocation != null) {
                    this.f0 = true;
                    cg0Var.m(yt5.e(fileLocation), "50_50", sd0Var, null);
                } else {
                    yt5 a = yt5.a(1, this.L);
                    this.f0 = a != null;
                    cg0Var.m(a, "50_50", sd0Var, this.L);
                }
            }
        }
        an anVar2 = this.r;
        if (c != 0) {
            anVar2.j(c, z);
            huaVar.setLeftDrawable(anVar2);
            anVar2.k(Integer.valueOf(aje.v0(null, aje.uk, false)));
        } else {
            anVar2.g(null, z);
            huaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = aje.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            sa9 sa9Var = this.f;
            sa9Var.setColorFilter(porterDuffColorFilter);
            aje.G1(sa9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public cg0 getAvatarImageView() {
        return this.b;
    }

    public ri5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        hua huaVar = this.e;
        if (TextUtils.isEmpty(huaVar.getText()) || !this.f0) {
            huaVar = this.d[4];
        }
        if (huaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return nm.M(8.0f) + huaVar.getTop() + huaVar.getTextHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public d1c getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        d1c d1cVar = this.J;
        if (d1cVar == null) {
            return 0L;
        }
        return xa7.G1(d1cVar.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        an anVar = this.s;
        if (anVar != null) {
            anVar.a();
        }
        an anVar2 = this.r;
        if (anVar2 != null) {
            anVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            nm.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        an anVar = this.s;
        if (anVar != null) {
            anVar.b();
        }
        an anVar2 = this.r;
        if (anVar2 != null) {
            anVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            d1c d1cVar = this.J;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0((!d1cVar.muted || d1cVar.can_self_unmute) ? 2131742738 : 2131742675, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        hua[] huaVarArr = this.d;
        if (z) {
            huaVarArr[4].setTranslationY(0.0f);
        } else {
            huaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        ri5 ri5Var = this.a;
        if (d <= 1.5d) {
            ri5Var.c(0.0d);
            return;
        }
        boolean z = this.d0;
        ni5 ni5Var = this.c0;
        if (z) {
            nm.r(ni5Var);
        }
        if (!this.e0) {
            this.e0 = true;
            a(true, false);
        }
        ri5Var.c(d);
        nm.i3(ni5Var, 500L);
        this.d0 = true;
    }

    public void setDrawAvatar(boolean z) {
        cg0 cg0Var = this.b;
        if (cg0Var.getImageReceiver().U0 != z) {
            cg0Var.getImageReceiver().t0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.i0 = f;
        this.c.setTranslationX((ki6.a0 ? nm.M(53.0f) : -nm.M(53.0f)) * f);
        boolean c = c();
        hua huaVar = this.e;
        hua[] huaVarArr = this.d;
        if (!c || f <= 0.0f) {
            huaVar.setVisibility(8);
            for (int i = 0; i < huaVarArr.length; i++) {
                if (TextUtils.isEmpty(huaVarArr[4].getText()) || huaVarArr[4].getLineCount() <= 1) {
                    huaVarArr[i].setTranslationX((ki6.a0 ? nm.M(53.0f) : -nm.M(53.0f)) * f);
                    huaVarArr[i].h(0, 0);
                } else {
                    huaVarArr[i].h(nm.M(92.0f), ki6.a0 ? nm.M(48.0f) : nm.M(53.0f));
                    huaVarArr[i].setFullAlpha(f);
                    huaVarArr[i].setTranslationX(0.0f);
                    huaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            huaVar.setTranslationX((ki6.a0 ? -nm.M(53.0f) : nm.M(53.0f)) * f2);
            huaVar.setVisibility(0);
            huaVar.setAlpha(f);
            huaVarArr[4].setAlpha(f2);
            hua huaVar2 = huaVarArr[4];
            boolean z = ki6.a0;
            int M = nm.M(53.0f);
            if (!z) {
                M = -M;
            }
            huaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.e0 && f == 0.0f);
        float f3 = 1.0f - f;
        sa9 sa9Var = this.f;
        sa9Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        sa9Var.setScaleX(f4);
        sa9Var.setScaleY(f4);
        invalidate();
    }

    @Override // tie
    public final void updateColors() {
        hua huaVar;
        hua[] huaVarArr;
        hua huaVar2;
        try {
            this.M.setColor(aje.v0(null, aje.Pg, false));
            int i = this.j0;
            if (i >= 0 && (huaVar = this.e) != null && (huaVarArr = this.d) != null && i < huaVarArr.length && (huaVar2 = huaVarArr[i]) != null) {
                cke.a0(huaVar2);
                huaVar.setTextColor(huaVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(si5 si5Var) {
    }
}
