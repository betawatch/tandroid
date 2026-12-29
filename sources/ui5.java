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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ui5 extends FrameLayout implements rle {
    public final sd0 H;
    public oe2 I;
    public u3c J;
    public k2d K;
    public bxb L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public j5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final pi5 V;
    public final pi5 W;
    public final ti5 a;
    public int a0;
    public final cg0 b;
    public final pi5 b0;
    public final bwa c;
    public final pi5 c0;
    public final bwa[] d;
    public boolean d0;
    public final bwa e;
    public boolean e0;
    public final lc9 f;
    public boolean f0;
    public final Drawable g0;
    public final ic9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final ic9 n;
    public final an r;
    public final an s;
    public zm5 w;
    public Drawable x;
    public final qi5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [pi5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [pi5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [pi5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [pi5] */
    public ui5(Context context) {
        super(context);
        this.d = new bwa[5];
        final byte b = 0;
        this.V = new Runnable(this) { // from class: pi5
            public final /* synthetic */ ui5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                ui5 ui5Var = this.b;
                switch (b2) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        break;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ex7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        ic9Var2.L(i2);
                        ic9Var2.O(i2 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i);
                        lc9Var.d();
                        break;
                    case 2:
                        ui5Var.a(true, true);
                        break;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        break;
                    default:
                        ui5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.W = new Runnable(this) { // from class: pi5
            public final /* synthetic */ ui5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                ui5 ui5Var = this.b;
                switch (b22) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        break;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ex7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        ic9Var2.L(i2);
                        ic9Var2.O(i2 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i);
                        lc9Var.d();
                        break;
                    case 2:
                        ui5Var.a(true, true);
                        break;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        break;
                    default:
                        ui5Var.a(true, true);
                        break;
                }
            }
        };
        this.a0 = yle.ah;
        final byte b3 = 2;
        this.b0 = new Runnable(this) { // from class: pi5
            public final /* synthetic */ ui5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                ui5 ui5Var = this.b;
                switch (b22) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        break;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ex7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        ic9Var2.L(i2);
                        ic9Var2.O(i2 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i);
                        lc9Var.d();
                        break;
                    case 2:
                        ui5Var.a(true, true);
                        break;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        break;
                    default:
                        ui5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.c0 = new Runnable(this) { // from class: pi5
            public final /* synthetic */ ui5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                ui5 ui5Var = this.b;
                switch (b22) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        break;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ex7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        ic9Var2.L(i2);
                        ic9Var2.O(i2 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i);
                        lc9Var.d();
                        break;
                    case 2:
                        ui5Var.a(true, true);
                        break;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        break;
                    default:
                        ui5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: pi5
            public final /* synthetic */ ui5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                ui5 ui5Var = this.b;
                switch (b22) {
                    case 0:
                        ui5Var.n.O(0, null);
                        ic9 ic9Var = ui5Var.h;
                        ic9Var.O(0, null);
                        ui5Var.f.setAnimation(ic9Var);
                        break;
                    case 1:
                        lc9 lc9Var = ui5Var.f;
                        ic9 ic9Var2 = ui5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = ex7.E1;
                        if (nextInt >= 32) {
                            int i3 = 240;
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
                        ic9Var2.L(i2);
                        ic9Var2.O(i2 - 1, ui5Var.V);
                        lc9Var.setAnimation(ic9Var2);
                        ic9Var2.I(i);
                        lc9Var.d();
                        break;
                    case 2:
                        ui5Var.a(true, true);
                        break;
                    case 3:
                        ui5Var.e0 = false;
                        ui5Var.a(true, true);
                        ui5Var.a.c(0.0d);
                        ui5Var.d0 = false;
                        break;
                    default:
                        ui5Var.a(true, true);
                        break;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(yle.v0(null, yle.Pg, false));
        this.H = new sd0((ule) null);
        setClipChildren(false);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z = fj6.a0;
        addView(cg0Var, euh.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        qi5 qi5Var = new qi5(this, context);
        this.y = qi5Var;
        qi5Var.setSize(nm.M(26.0f));
        qi5Var.setProgressColor(-1);
        qi5Var.setNoProgress(false);
        boolean z2 = fj6.a0;
        addView(qi5Var, euh.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        nm.Y3(qi5Var, false, 1.0f, true, false);
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        ane.W(bwaVar, yle.Wg, null);
        bwaVar.setTypeface(nm.o());
        bwaVar.setTextSize(16);
        bwaVar.setDrawablePadding(nm.M(6.0f));
        bwaVar.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z3 = fj6.a0;
        addView(bwaVar, euh.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new an(nm.M(20.0f), 9, bwaVar, false);
        this.s = new an(nm.M(20.0f), 9, bwaVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.g0 = drawable;
        ane.x(this, drawable, yle.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            bwa[] bwaVarArr = this.d;
            if (i >= bwaVarArr.length) {
                break;
            }
            bwaVarArr[i] = new ri5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((fj6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                ane.W(this.d[i], yle.ah, null);
                View view = this.d[i];
                boolean z4 = fj6.a0;
                addView(view, euh.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    ane.W(this.d[i], yle.Yg, null);
                    this.d[i].k(fj6.M0(2131748513, null));
                } else if (i == 1) {
                    ane.W(this.d[i], yle.Zg, null);
                    this.d[i].k(fj6.M0(2131744765, null));
                    this.d[i].setDrawablePadding(nm.M(2.0f));
                } else if (i == 2) {
                    ane.W(this.d[i], yle.bh, null);
                    this.d[i].k(fj6.M0(2131742767, null));
                } else if (i == 3) {
                    ane.W(this.d[i], yle.Yg, null);
                    this.d[i].k(fj6.M0(2131742261, null));
                }
                View view2 = this.d[i];
                boolean z5 = fj6.a0;
                addView(view2, euh.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        bwa bwaVar2 = new bwa(context);
        this.e = bwaVar2;
        bwaVar2.setMaxLines(3);
        bwaVar2.setTextSize(15);
        ane.W(bwaVar2, yle.ah, null);
        byte b6 = 8;
        bwaVar2.setVisibility(8);
        addView(bwaVar2, euh.d(-1, 60.0f, (fj6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        ic9 ic9Var = new ic9(R.raw.voice_outlined2, nm.M(34.0f), nm.M(32.0f), true, null);
        this.h = ic9Var;
        this.n = new ic9(R.raw.hand_1, nm.M(34.0f), nm.M(32.0f), true, null);
        lc9 lc9Var = new lc9(context);
        this.f = lc9Var;
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        lc9Var.setAnimation(ic9Var);
        qw9 d0 = yle.d0(yle.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        lc9Var.setBackground(d0);
        lc9Var.setImportantForAccessibility(2);
        addView(lc9Var, euh.d(48, -1.0f, (fj6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        lc9Var.setOnClickListener(new t35(this, b6));
        this.a = new ti5(nm.M(26.0f), nm.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, ui5] */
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
        lc9 lc9Var = this.f;
        lc9Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        u3c u3cVar = this.J;
        boolean z8 = elapsedRealtime - u3cVar.lastVoiceUpdateTime < 500 ? u3cVar.hasVoiceDelayed : u3cVar.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.J.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.e0 || !z9 || z8) {
                this.e0 = z9;
                boolean z10 = this.d0;
                pi5 pi5Var = this.c0;
                if (z10) {
                    nm.r(pi5Var);
                    this.d0 = false;
                }
                if (this.e0) {
                    nm.i3(pi5Var, 500 - uptimeMillis);
                    this.d0 = true;
                }
            }
        }
        u3c u3cVar2 = (u3c) this.I.d.f(dc7.G1(this.J.peer));
        if (u3cVar2 != null) {
            this.J = u3cVar2;
        }
        boolean z11 = this.J.muted_by_you && !c();
        boolean z12 = !c() ? (!this.J.muted || (this.e0 && z8)) && !z11 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e0 && z8);
        if (z12) {
            boolean z13 = this.J.can_self_unmute;
        }
        boolean isEmpty = TextUtils.isEmpty(this.J.about);
        this.S = false;
        pi5 pi5Var2 = this.b0;
        nm.r(pi5Var2);
        u3c u3cVar3 = this.J;
        if ((u3cVar3.muted && !this.e0) || z11) {
            if (u3cVar3.can_self_unmute) {
                if (!z11) {
                    v0 = yle.v0(null, this.a0, false);
                    this.S = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (u3cVar3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    v02 = yle.v0(null, yle.bh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    v02 = yle.v0(null, yle.Yg, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.J.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        nm.i3(pi5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = v02;
                z3 = z5;
                v0 = i3;
                c = c();
                bwa[] bwaVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                bwa bwaVar = this.e;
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
            bwa[] bwaVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            bwa bwaVar2 = this.e;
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
                v0 = yle.v0(null, yle.Zg, false);
                b2 = 1;
                z3 = false;
                c = c();
                bwa[] bwaVarArr22 = this.d;
                if (!c) {
                    ane.W(bwaVarArr22[4], this.a0, null);
                }
                c2 = c();
                bwa bwaVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.f0;
                    if (isEmpty) {
                        k2d k2dVar = this.K;
                        if (z14) {
                            if (k2dVar != null) {
                                bwaVarArr22[4].k(fj6.M0(2131743681, null));
                            } else {
                                bwaVarArr22[4].k(fj6.M0(2131743680, null));
                            }
                            ane.W(bwaVarArr22[4], this.a0, null);
                        } else {
                            if (k2dVar != null) {
                                bwaVarArr22[4].k(fj6.M0(2131743678, null));
                            } else {
                                bwaVarArr22[4].k(fj6.M0(2131743677, null));
                            }
                            ane.W(bwaVarArr22[4], this.a0, null);
                        }
                    } else if (z14) {
                        bwaVarArr22[4].k(fj6.M0(2131743558, null));
                        ane.W(bwaVarArr22[4], yle.Yg, null);
                    } else {
                        bwaVarArr22[4].k(fj6.M0(2131743679, null));
                        ane.W(bwaVarArr22[4], this.a0, null);
                    }
                    if (isEmpty) {
                        bwaVar22.l(bwaVarArr22[b2].getText(), false);
                        this.j0 = b2;
                        bwaVar22.setTag(R.id.theme_bind, null);
                        bwaVar22.setTextColor(bwaVarArr22[b2].getTextColor());
                    } else {
                        bwaVar22.l(nm.O2(this.J.about), false);
                        this.j0 = -1;
                        ane.W(bwaVar22, yle.ah, null);
                    }
                } else if (isEmpty) {
                    bwaVarArr22[4].k("");
                    bwaVar22.l("", false);
                } else {
                    bwaVarArr22[4].k(nm.O2(this.J.about));
                    bwaVar22.l("", false);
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
                            int H = qe2.H(this.J);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                bwaVarArr22[1].setLeftDrawable(this.g0);
                                bwa bwaVar3 = bwaVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                bwaVar3.k(fj6.a0("SpeakingWithVolume", null, 2131744764, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                bwaVarArr22[1].setLeftDrawable((Drawable) null);
                                bwaVarArr22[1].k(fj6.M0(2131744765, null));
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
                                    while (i6 < bwaVarArr22.length) {
                                        bwa bwaVar4 = bwaVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : nm.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(bwaVar4, (Property<bwa, Float>) property2, fArr));
                                        bwa bwaVar5 = bwaVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(bwaVar5, (Property<bwa, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < bwaVarArr22.length) {
                                        bwa bwaVar6 = bwaVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = nm.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(bwaVar6, (Property<bwa, Float>) property2, fArr3));
                                        bwa bwaVar7 = bwaVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(bwaVar7, (Property<bwa, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.T = b2;
                        }
                        ti5 ti5Var = this.a;
                        ti5Var.i = b2;
                        if (!z) {
                            ti5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.h0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.h0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.h0 = animatorSet3;
                            animatorSet3.addListener(new px1(this, b2, (byte) 2));
                            this.h0.playTogether(arrayList);
                            this.h0.setDuration(180L);
                            this.h0.start();
                        }
                        if (!z && this.N == z12 && this.O == z3) {
                            z4 = i;
                        } else {
                            ic9 ic9Var = this.h;
                            if (z3) {
                                lc9Var.setAnimation(ic9Var);
                                ic9Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.O) {
                                    L = ic9Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = ic9Var.L(i2);
                            } else {
                                L = ic9Var.L(84);
                                if (z) {
                                    ic9Var.O(83, this.W);
                                } else {
                                    ic9Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                ic9Var.J(ic9Var.f - 1, false, true);
                                lc9Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        ic9Var.I(63);
                                    } else if (z12 && this.O && !z3) {
                                        ic9Var.I(0);
                                    } else if (z12) {
                                        ic9Var.I(43);
                                    } else {
                                        ic9Var.I(21);
                                    }
                                }
                                lc9Var.d();
                                r11 = 0;
                            }
                            this.N = z12;
                            this.O = z3;
                            z4 = r11;
                        }
                        if (!this.e0) {
                            ti5Var.c(0.0d);
                        }
                        ti5Var.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.P = v0;
                    lc9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                    yle.G1(lc9Var.getDrawable(), v0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                ti5 ti5Var2 = this.a;
                ti5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                ic9 ic9Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.N = z12;
                this.O = z3;
                z4 = r11;
                if (!this.e0) {
                }
                ti5Var2.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                return;
            }
            v0 = yle.v0(null, this.a0, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.S = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        bwa[] bwaVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        bwa bwaVar222 = this.e;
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
        bwa[] bwaVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            bwaVarArr = this.d;
            if (i3 >= bwaVarArr.length) {
                break;
            }
            bwaVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < bwaVarArr.length) {
                bwaVarArr[i2].setTranslationY(i2 == i ? 0.0f : nm.M(-2.0f));
                bwaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < bwaVarArr.length) {
            bwa bwaVar = bwaVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = nm.M(i2 == 0 ? 2.0f : -2.0f);
            }
            bwaVar.setTranslationY(M);
            bwaVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
            i2++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            k2d k2dVar = this.K;
            return k2dVar != null && k2dVar.id == j;
        }
        bxb bxbVar = this.L;
        return bxbVar != null && bxbVar.id == (-j);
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
            float M = fj6.a0 ? 0.0f : nm.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        cg0 cg0Var = this.b;
        int measuredWidth = (cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft();
        int measuredHeight = (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop();
        ti5 ti5Var = this.a;
        ti5Var.f();
        if (this.i0 == 0.0f) {
            ti5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        cg0Var.setScaleX(ti5Var.b());
        cg0Var.setScaleY(ti5Var.b());
        float b = ti5Var.b();
        qi5 qi5Var = this.y;
        qi5Var.setScaleX(b);
        qi5Var.setScaleY(ti5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(j5 j5Var, u3c u3cVar, oe2 oe2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.I = oe2Var;
        this.Q = j5Var;
        this.U = j;
        this.J = u3cVar;
        long G1 = dc7.G1(u3cVar.peer);
        j5 j5Var2 = this.Q;
        bwa bwaVar = this.c;
        cg0 cg0Var = this.b;
        sd0 sd0Var = this.H;
        an anVar = this.s;
        if (G1 > 0) {
            k2d b2 = mk7.w1(j5Var2.a).b2(Long.valueOf(G1));
            this.K = b2;
            this.L = null;
            int i = this.Q.a;
            sd0Var.p(b2);
            bwaVar.l(faf.r(this.K), false);
            c = gj3.c(this.K);
            k2d k2dVar = this.K;
            if (k2dVar != null) {
                if (k2dVar.verified) {
                    zm5 zm5Var = this.w;
                    if (zm5Var == null) {
                        zm5Var = new zm5(getContext());
                    }
                    this.w = zm5Var;
                    anVar.g(zm5Var, z);
                } else if (gj3.f(k2dVar.emoji_status) != 0) {
                    anVar.j(gj3.f(this.K.emoji_status), z);
                }
                anVar.k(Integer.valueOf(yle.v0(null, yle.uk, false)));
                bwaVar.i(anVar);
                ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                int i2 = j5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.f0 = true;
                    cg0Var.m(au5.e(fileLocation), "50_50", sd0Var, null);
                } else {
                    au5 l = au5.l(i2, 1, this.K);
                    this.f0 = l != null;
                    cg0Var.m(l, "50_50", sd0Var, this.K);
                }
            }
            k2d k2dVar2 = this.K;
            if (k2dVar2 == null || !k2dVar2.premium) {
                anVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new si5(nm.M(14.0f), nm.M(14.0f), this.x);
                }
                anVar.g(this.x, z);
            }
            anVar.k(Integer.valueOf(yle.v0(null, yle.uk, false)));
            bwaVar.i(anVar);
            ImageReceiver imageReceiver2 = cg0Var.getImageReceiver();
            int i22 = j5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            bxb O0 = mk7.w1(j5Var2.a).O0(Long.valueOf(-G1));
            this.L = O0;
            this.K = null;
            int i3 = this.Q.a;
            sd0Var.o(O0);
            c = gj3.c(this.L);
            bxb bxbVar = this.L;
            if (bxbVar != null) {
                bwaVar.l(bxbVar.title, false);
                bxb bxbVar2 = this.L;
                if (bxbVar2.verified) {
                    zm5 zm5Var2 = this.w;
                    if (zm5Var2 == null) {
                        zm5Var2 = new zm5(getContext());
                    }
                    this.w = zm5Var2;
                    anVar.g(zm5Var2, z);
                } else if (gj3.f(bxbVar2.emoji_status) != 0) {
                    anVar.j(gj3.f(this.L.emoji_status), z);
                } else {
                    anVar.g(null, z);
                }
                cg0Var.getImageReceiver().d = j5Var.a;
                if (fileLocation != null) {
                    this.f0 = true;
                    cg0Var.m(au5.e(fileLocation), "50_50", sd0Var, null);
                } else {
                    au5 a = au5.a(1, this.L);
                    this.f0 = a != null;
                    cg0Var.m(a, "50_50", sd0Var, this.L);
                }
            }
        }
        an anVar2 = this.r;
        if (c != 0) {
            anVar2.j(c, z);
            bwaVar.setLeftDrawable(anVar2);
            anVar2.k(Integer.valueOf(yle.v0(null, yle.uk, false)));
        } else {
            anVar2.g(null, z);
            bwaVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = yle.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            lc9 lc9Var = this.f;
            lc9Var.setColorFilter(porterDuffColorFilter);
            yle.G1(lc9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public cg0 getAvatarImageView() {
        return this.b;
    }

    public ti5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        bwa bwaVar = this.e;
        if (TextUtils.isEmpty(bwaVar.getText()) || !this.f0) {
            bwaVar = this.d[4];
        }
        if (bwaVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return nm.M(8.0f) + bwaVar.getTop() + bwaVar.getTextHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public u3c getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        u3c u3cVar = this.J;
        if (u3cVar == null) {
            return 0L;
        }
        return dc7.G1(u3cVar.peer);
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
            u3c u3cVar = this.J;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fj6.M0((!u3cVar.muted || u3cVar.can_self_unmute) ? 2131742703 : 2131742640, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        bwa[] bwaVarArr = this.d;
        if (z) {
            bwaVarArr[4].setTranslationY(0.0f);
        } else {
            bwaVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        ti5 ti5Var = this.a;
        if (d <= 1.5d) {
            ti5Var.c(0.0d);
            return;
        }
        boolean z = this.d0;
        pi5 pi5Var = this.c0;
        if (z) {
            nm.r(pi5Var);
        }
        if (!this.e0) {
            this.e0 = true;
            a(true, false);
        }
        ti5Var.c(d);
        nm.i3(pi5Var, 500L);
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
        this.c.setTranslationX((fj6.a0 ? nm.M(53.0f) : -nm.M(53.0f)) * f);
        boolean c = c();
        bwa bwaVar = this.e;
        bwa[] bwaVarArr = this.d;
        if (!c || f <= 0.0f) {
            bwaVar.setVisibility(8);
            for (int i = 0; i < bwaVarArr.length; i++) {
                if (TextUtils.isEmpty(bwaVarArr[4].getText()) || bwaVarArr[4].getLineCount() <= 1) {
                    bwaVarArr[i].setTranslationX((fj6.a0 ? nm.M(53.0f) : -nm.M(53.0f)) * f);
                    bwaVarArr[i].h(0, 0);
                } else {
                    bwaVarArr[i].h(nm.M(92.0f), fj6.a0 ? nm.M(48.0f) : nm.M(53.0f));
                    bwaVarArr[i].setFullAlpha(f);
                    bwaVarArr[i].setTranslationX(0.0f);
                    bwaVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            bwaVar.setTranslationX((fj6.a0 ? -nm.M(53.0f) : nm.M(53.0f)) * f2);
            bwaVar.setVisibility(0);
            bwaVar.setAlpha(f);
            bwaVarArr[4].setAlpha(f2);
            bwa bwaVar2 = bwaVarArr[4];
            boolean z = fj6.a0;
            int M = nm.M(53.0f);
            if (!z) {
                M = -M;
            }
            bwaVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.e0 && f == 0.0f);
        float f3 = 1.0f - f;
        lc9 lc9Var = this.f;
        lc9Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        lc9Var.setScaleX(f4);
        lc9Var.setScaleY(f4);
        invalidate();
    }

    @Override // rle
    public final void updateColors() {
        bwa bwaVar;
        bwa[] bwaVarArr;
        bwa bwaVar2;
        try {
            this.M.setColor(yle.v0(null, yle.Pg, false));
            int i = this.j0;
            if (i >= 0 && (bwaVar = this.e) != null && (bwaVarArr = this.d) != null && i < bwaVarArr.length && (bwaVar2 = bwaVarArr[i]) != null) {
                ane.a0(bwaVar2);
                bwaVar.setTextColor(bwaVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(ui5 ui5Var) {
    }
}
