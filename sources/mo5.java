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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class mo5 extends FrameLayout implements e8c {
    public final le0 H;
    public fh2 I;
    public TLRPC.GroupCallParticipant J;
    public TLRPC.User K;
    public TLRPC.Chat L;
    public final Paint M;
    public boolean N;
    public boolean O;
    public int P;
    public k5 Q;
    public boolean R;
    public boolean S;
    public byte T;
    public long U;
    public final ho5 V;
    public final ho5 W;
    public final lo5 a;
    public int a0;
    public final yg0 b;
    public final ho5 b0;
    public final p5b c;
    public final ho5 c0;
    public final p5b[] d;
    public boolean d0;
    public final p5b e;
    public boolean e0;
    public final yj9 f;
    public boolean f0;
    public final Drawable g0;
    public final vj9 h;
    public AnimatorSet h0;
    public float i0;
    public int j0;
    public final vj9 n;
    public final pn r;
    public final pn s;
    public vs5 w;
    public Drawable x;
    public final io5 y;

    /* JADX WARN: Type inference failed for: r3v1, types: [ho5] */
    /* JADX WARN: Type inference failed for: r3v2, types: [ho5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ho5] */
    /* JADX WARN: Type inference failed for: r3v5, types: [ho5] */
    public mo5(Context context) {
        super(context);
        this.d = new p5b[5];
        final byte b = 0;
        this.V = new Runnable(this) { // from class: ho5
            public final /* synthetic */ mo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                mo5 mo5Var = this.b;
                switch (b2) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        break;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = j38.E1;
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
                        vj9Var2.L(i2);
                        vj9Var2.O(i2 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i);
                        yj9Var.d();
                        break;
                    case 2:
                        mo5Var.a(true, true);
                        break;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        break;
                    default:
                        mo5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.W = new Runnable(this) { // from class: ho5
            public final /* synthetic */ mo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                mo5 mo5Var = this.b;
                switch (b22) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        break;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = j38.E1;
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
                        vj9Var2.L(i2);
                        vj9Var2.O(i2 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i);
                        yj9Var.d();
                        break;
                    case 2:
                        mo5Var.a(true, true);
                        break;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        break;
                    default:
                        mo5Var.a(true, true);
                        break;
                }
            }
        };
        this.a0 = l8c.ah;
        final byte b3 = 2;
        this.b0 = new Runnable(this) { // from class: ho5
            public final /* synthetic */ mo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                mo5 mo5Var = this.b;
                switch (b22) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        break;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = j38.E1;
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
                        vj9Var2.L(i2);
                        vj9Var2.O(i2 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i);
                        yj9Var.d();
                        break;
                    case 2:
                        mo5Var.a(true, true);
                        break;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        break;
                    default:
                        mo5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.c0 = new Runnable(this) { // from class: ho5
            public final /* synthetic */ mo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b4;
                int i = 0;
                mo5 mo5Var = this.b;
                switch (b22) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        break;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = j38.E1;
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
                        vj9Var2.L(i2);
                        vj9Var2.O(i2 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i);
                        yj9Var.d();
                        break;
                    case 2:
                        mo5Var.a(true, true);
                        break;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        break;
                    default:
                        mo5Var.a(true, true);
                        break;
                }
            }
        };
        final byte b5 = 4;
        new Runnable(this) { // from class: ho5
            public final /* synthetic */ mo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b5;
                int i = 0;
                mo5 mo5Var = this.b;
                switch (b22) {
                    case 0:
                        mo5Var.n.O(0, null);
                        vj9 vj9Var = mo5Var.h;
                        vj9Var.O(0, null);
                        mo5Var.f.setAnimation(vj9Var);
                        break;
                    case 1:
                        yj9 yj9Var = mo5Var.f;
                        vj9 vj9Var2 = mo5Var.n;
                        int nextInt = Utilities.b.nextInt(100);
                        int i2 = j38.E1;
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
                        vj9Var2.L(i2);
                        vj9Var2.O(i2 - 1, mo5Var.V);
                        yj9Var.setAnimation(vj9Var2);
                        vj9Var2.I(i);
                        yj9Var.d();
                        break;
                    case 2:
                        mo5Var.a(true, true);
                        break;
                    case 3:
                        mo5Var.e0 = false;
                        mo5Var.a(true, true);
                        mo5Var.a.c(0.0d);
                        mo5Var.d0 = false;
                        break;
                    default:
                        mo5Var.a(true, true);
                        break;
                }
            }
        };
        this.j0 = -1;
        Paint paint = new Paint();
        this.M = paint;
        paint.setColor(l8c.v0(null, l8c.Pg, false));
        this.H = new le0((h8c) null);
        setClipChildren(false);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z = xo6.a0;
        addView(yg0Var, mgf.d(46, 46.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 6.0f, z ? 11.0f : 0.0f, 0.0f));
        io5 io5Var = new io5(this, context);
        this.y = io5Var;
        io5Var.setSize(cn.M(26.0f));
        io5Var.setProgressColor(-1);
        io5Var.setNoProgress(false);
        boolean z2 = xo6.a0;
        addView(io5Var, mgf.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 11.0f, 6.0f, z2 ? 11.0f : 0.0f, 0.0f));
        cn.X3(io5Var, false, 1.0f, true, false);
        p5b p5bVar = new p5b(context);
        this.c = p5bVar;
        n9c.W(p5bVar, l8c.Wg, null);
        p5bVar.setTypeface(cn.o());
        p5bVar.setTextSize(16);
        p5bVar.setDrawablePadding(cn.M(6.0f));
        p5bVar.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z3 = xo6.a0;
        addView(p5bVar, mgf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 54.0f : 67.0f, 10.0f, z3 ? 67.0f : 54.0f, 0.0f));
        this.r = new pn(cn.M(20.0f), 9, p5bVar, false);
        this.s = new pn(cn.M(20.0f), 9, p5bVar, false);
        Drawable drawable = context.getResources().getDrawable(R.drawable.voice_volume_mini);
        this.g0 = drawable;
        n9c.x(this, drawable, l8c.Zg, null, PorterDuff.Mode.MULTIPLY);
        int i = 0;
        while (true) {
            p5b[] p5bVarArr = this.d;
            if (i >= p5bVarArr.length) {
                break;
            }
            p5bVarArr[i] = new jo5(this, context, i);
            this.d[i].setTextSize(15);
            this.d[i].setGravity((xo6.a0 ? 5 : 3) | 48);
            if (i == 4) {
                this.d[i].setBuildFullLayout(true);
                n9c.W(this.d[i], l8c.ah, null);
                View view = this.d[i];
                boolean z4 = xo6.a0;
                addView(view, mgf.d(-1, -2.0f, (z4 ? 5 : 3) | 48, z4 ? 54.0f : 67.0f, 32.0f, z4 ? 67.0f : 54.0f, 0.0f));
            } else {
                if (i == 0) {
                    n9c.W(this.d[i], l8c.Yg, null);
                    this.d[i].k(xo6.M0(2131748513, null));
                } else if (i == 1) {
                    n9c.W(this.d[i], l8c.Zg, null);
                    this.d[i].k(xo6.M0(2131744795, null));
                    this.d[i].setDrawablePadding(cn.M(2.0f));
                } else if (i == 2) {
                    n9c.W(this.d[i], l8c.bh, null);
                    this.d[i].k(xo6.M0(2131742799, null));
                } else if (i == 3) {
                    n9c.W(this.d[i], l8c.Yg, null);
                    this.d[i].k(xo6.M0(2131742293, null));
                }
                View view2 = this.d[i];
                boolean z5 = xo6.a0;
                addView(view2, mgf.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 54.0f : 67.0f, 32.0f, z5 ? 67.0f : 54.0f, 0.0f));
            }
            i++;
        }
        p5b p5bVar2 = new p5b(context);
        this.e = p5bVar2;
        p5bVar2.setMaxLines(3);
        p5bVar2.setTextSize(15);
        n9c.W(p5bVar2, l8c.ah, null);
        p5bVar2.setVisibility(8);
        addView(p5bVar2, mgf.d(-1, 60.0f, (xo6.a0 ? 5 : 3) | 48, 14.0f, 32.0f, 14.0f, 0.0f));
        vj9 vj9Var = new vj9(R.raw.voice_outlined2, cn.M(34.0f), cn.M(32.0f), true, null);
        this.h = vj9Var;
        this.n = new vj9(R.raw.hand_1, cn.M(34.0f), cn.M(32.0f), true, null);
        yj9 yj9Var = new yj9(context);
        this.f = yj9Var;
        yj9Var.setScaleType(ImageView.ScaleType.CENTER);
        yj9Var.setAnimation(vj9Var);
        l4a d0 = l8c.d0(l8c.v0(null, this.a0, false) & 620756991, 1, -1);
        try {
            RippleDrawable.class.getDeclaredMethod("setForceSoftware", Boolean.TYPE).invoke(d0, Boolean.TRUE);
        } catch (Throwable unused) {
        }
        yj9Var.setBackground(d0);
        yj9Var.setImportantForAccessibility(2);
        addView(yj9Var, mgf.d(48, -1.0f, (xo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        yj9Var.setOnClickListener(new e95(this, (byte) 7));
        this.a = new lo5(cn.M(26.0f), cn.M(29.0f));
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
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.widget.FrameLayout, java.lang.Object, mo5] */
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
        yj9 yj9Var = this.f;
        yj9Var.setEnabled(z7);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        TLRPC.GroupCallParticipant groupCallParticipant = this.J;
        boolean z8 = elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime < 500 ? groupCallParticipant.hasVoiceDelayed : groupCallParticipant.hasVoice;
        if (!z2) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.J.lastSpeakTime;
            boolean z9 = uptimeMillis < 500;
            if (!this.e0 || !z9 || z8) {
                this.e0 = z9;
                boolean z10 = this.d0;
                ho5 ho5Var = this.c0;
                if (z10) {
                    cn.r(ho5Var);
                    this.d0 = false;
                }
                if (this.e0) {
                    cn.h3(ho5Var, 500 - uptimeMillis);
                    this.d0 = true;
                }
            }
        }
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.I.d.f(fi7.F1(this.J.peer));
        if (groupCallParticipant2 != null) {
            this.J = groupCallParticipant2;
        }
        boolean z11 = this.J.muted_by_you && !c();
        boolean z12 = !c() ? (!this.J.muted || (this.e0 && z8)) && !z11 : VoIPService.getSharedInstance() == null || !VoIPService.getSharedInstance().isMicMute() || (this.e0 && z8);
        if (z12) {
            boolean z13 = this.J.can_self_unmute;
        }
        boolean isEmpty = TextUtils.isEmpty(this.J.about);
        this.S = false;
        ho5 ho5Var2 = this.b0;
        cn.r(ho5Var2);
        TLRPC.GroupCallParticipant groupCallParticipant3 = this.J;
        if ((groupCallParticipant3.muted && !this.e0) || z11) {
            if (groupCallParticipant3.can_self_unmute) {
                if (!z11) {
                    v0 = l8c.v0(null, this.a0, false);
                    this.S = true;
                    b = !isEmpty ? (byte) 4 : (byte) 0;
                }
            } else if (groupCallParticipant3.raise_hand_rating != 0) {
                z5 = true;
                if (z5) {
                    v02 = l8c.v0(null, l8c.bh, false);
                    if (!z11) {
                    }
                    b2 = 2;
                } else {
                    v02 = l8c.v0(null, l8c.Yg, false);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j = this.J.lastRaiseHandDate;
                    long j2 = elapsedRealtime2 - j;
                    if (j == 0 || j2 > 5000) {
                        if (!z11) {
                        }
                        b2 = 2;
                    } else {
                        cn.h3(ho5Var2, 5000 - j2);
                        b2 = 3;
                    }
                }
                int i3 = v02;
                z3 = z5;
                v0 = i3;
                c = c();
                p5b[] p5bVarArr = this.d;
                if (!c) {
                }
                c2 = c();
                p5b p5bVar = this.e;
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
            p5b[] p5bVarArr2 = this.d;
            if (!c) {
            }
            c2 = c();
            p5b p5bVar2 = this.e;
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
                v0 = l8c.v0(null, l8c.Zg, false);
                b2 = 1;
                z3 = false;
                c = c();
                p5b[] p5bVarArr22 = this.d;
                if (!c) {
                    n9c.W(p5bVarArr22[4], this.a0, null);
                }
                c2 = c();
                p5b p5bVar22 = this.e;
                if (!c2) {
                    boolean z14 = this.f0;
                    if (isEmpty) {
                        TLRPC.User user = this.K;
                        if (z14) {
                            if (user != null) {
                                p5bVarArr22[4].k(xo6.M0(2131743712, null));
                            } else {
                                p5bVarArr22[4].k(xo6.M0(2131743711, null));
                            }
                            n9c.W(p5bVarArr22[4], this.a0, null);
                        } else {
                            if (user != null) {
                                p5bVarArr22[4].k(xo6.M0(2131743709, null));
                            } else {
                                p5bVarArr22[4].k(xo6.M0(2131743708, null));
                            }
                            n9c.W(p5bVarArr22[4], this.a0, null);
                        }
                    } else if (z14) {
                        p5bVarArr22[4].k(xo6.M0(2131743589, null));
                        n9c.W(p5bVarArr22[4], l8c.Yg, null);
                    } else {
                        p5bVarArr22[4].k(xo6.M0(2131743710, null));
                        n9c.W(p5bVarArr22[4], this.a0, null);
                    }
                    if (isEmpty) {
                        p5bVar22.l(p5bVarArr22[b2].getText(), false);
                        this.j0 = b2;
                        p5bVar22.setTag(R.id.theme_bind, null);
                        p5bVar22.setTextColor(p5bVarArr22[b2].getTextColor());
                    } else {
                        p5bVar22.l(cn.N2(this.J.about), false);
                        this.j0 = -1;
                        n9c.W(p5bVar22, l8c.ah, null);
                    }
                } else if (isEmpty) {
                    p5bVarArr22[4].k("");
                    p5bVar22.l("", false);
                } else {
                    p5bVarArr22[4].k(cn.N2(this.J.about));
                    p5bVar22.l("", false);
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
                        ofFloat.addUpdateListener(new ep(this, i4, v0, z6 ? 1 : 0));
                        arrayList.add(ofFloat);
                        if (b2 != 1) {
                            int H = hh2.H(this.J);
                            int i5 = H / 100;
                            if (i5 != 100) {
                                i = 0;
                                p5bVarArr22[1].setLeftDrawable(this.g0);
                                p5b p5bVar3 = p5bVarArr22[1];
                                if (H < 100) {
                                    i5 = 1;
                                }
                                p5bVar3.k(xo6.a0("SpeakingWithVolume", null, 2131744794, Integer.valueOf(i5)));
                            } else {
                                i = 0;
                                p5bVarArr22[1].setLeftDrawable((Drawable) null);
                                p5bVarArr22[1].k(xo6.M0(2131744795, null));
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
                                    while (i6 < p5bVarArr22.length) {
                                        p5b p5bVar4 = p5bVarArr22[i6];
                                        float M2 = i6 == b2 ? 0.0f : cn.M(f);
                                        float[] fArr = new float[1];
                                        fArr[i] = M2;
                                        arrayList.add(ObjectAnimator.ofFloat(p5bVar4, (Property<p5b, Float>) property2, fArr));
                                        p5b p5bVar5 = p5bVarArr22[i6];
                                        float[] fArr2 = new float[1];
                                        fArr2[i] = i6 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(p5bVar5, (Property<p5b, Float>) property, fArr2));
                                        i6++;
                                        f = -2.0f;
                                    }
                                } else {
                                    int i7 = i;
                                    while (i7 < p5bVarArr22.length) {
                                        p5b p5bVar6 = p5bVarArr22[i7];
                                        if (i7 == b2) {
                                            M = 0.0f;
                                        } else {
                                            M = cn.M(i7 == 0 ? 2.0f : -2.0f);
                                        }
                                        float[] fArr3 = new float[1];
                                        fArr3[i] = M;
                                        arrayList.add(ObjectAnimator.ofFloat(p5bVar6, (Property<p5b, Float>) property2, fArr3));
                                        p5b p5bVar7 = p5bVarArr22[i7];
                                        float[] fArr4 = new float[1];
                                        fArr4[i] = i7 == b2 ? 1.0f : 0.0f;
                                        arrayList.add(ObjectAnimator.ofFloat(p5bVar7, (Property<p5b, Float>) property, fArr4));
                                        i7++;
                                    }
                                }
                            } else {
                                b(b2);
                            }
                            this.T = b2;
                        }
                        lo5 lo5Var = this.a;
                        lo5Var.i = b2;
                        if (!z) {
                            lo5Var.j = b2 != 1 ? 1.0f : 0.0f;
                        }
                        if (arrayList != null) {
                            AnimatorSet animatorSet2 = this.h0;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                                this.h0 = null;
                            }
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            this.h0 = animatorSet3;
                            animatorSet3.addListener(new pz1(this, b2, (byte) 2));
                            this.h0.playTogether(arrayList);
                            this.h0.setDuration(180L);
                            this.h0.start();
                        }
                        if (!z && this.N == z12 && this.O == z3) {
                            z4 = i;
                        } else {
                            vj9 vj9Var = this.h;
                            if (z3) {
                                yj9Var.setAnimation(vj9Var);
                                vj9Var.O(i, null);
                                if (!z12) {
                                    i2 = 42;
                                } else if (this.O) {
                                    L = vj9Var.L(21);
                                } else {
                                    i2 = 64;
                                }
                                L = vj9Var.L(i2);
                            } else {
                                L = vj9Var.L(84);
                                if (z) {
                                    vj9Var.O(83, this.W);
                                } else {
                                    vj9Var.O(i, null);
                                }
                            }
                            if (z) {
                                r11 = 0;
                                vj9Var.J(vj9Var.f - 1, false, true);
                                yj9Var.invalidate();
                            } else {
                                if (L) {
                                    if (b2 == 3) {
                                        vj9Var.I(63);
                                    } else if (z12 && this.O && !z3) {
                                        vj9Var.I(0);
                                    } else if (z12) {
                                        vj9Var.I(43);
                                    } else {
                                        vj9Var.I(21);
                                    }
                                }
                                yj9Var.d();
                                r11 = 0;
                            }
                            this.N = z12;
                            this.O = z3;
                            z4 = r11;
                        }
                        if (!this.e0) {
                            lo5Var.c(0.0d);
                        }
                        lo5Var.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                        return;
                    }
                    this.P = v0;
                    yj9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                    l8c.G1(yj9Var.getDrawable(), v0 & 620756991, true);
                }
                arrayList = null;
                if (b2 != 1) {
                }
                if (!c()) {
                }
                lo5 lo5Var2 = this.a;
                lo5Var2.i = b2;
                if (!z) {
                }
                if (arrayList != null) {
                }
                if (!z) {
                }
                vj9 vj9Var2 = this.h;
                if (z3) {
                }
                if (z) {
                }
                this.N = z12;
                this.O = z3;
                z4 = r11;
                if (!this.e0) {
                }
                lo5Var2.e(this, (this.e0 || this.i0 != 0.0f) ? z4 : true);
                return;
            }
            v0 = l8c.v0(null, this.a0, false);
            b = !isEmpty ? (byte) 4 : (byte) 0;
            this.S = true;
        }
        b2 = b;
        z3 = false;
        c = c();
        p5b[] p5bVarArr222 = this.d;
        if (!c) {
        }
        c2 = c();
        p5b p5bVar222 = this.e;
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
        p5b[] p5bVarArr;
        float M;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            p5bVarArr = this.d;
            if (i3 >= p5bVarArr.length) {
                break;
            }
            p5bVarArr[i3].setImportantForAccessibility(i3 == i ? 1 : 2);
            i3++;
        }
        if (i == 0) {
            while (i2 < p5bVarArr.length) {
                p5bVarArr[i2].setTranslationY(i2 == i ? 0.0f : cn.M(-2.0f));
                p5bVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
                i2++;
            }
            return;
        }
        while (i2 < p5bVarArr.length) {
            p5b p5bVar = p5bVarArr[i2];
            if (i2 == i) {
                M = 0.0f;
            } else {
                M = cn.M(i2 == 0 ? 2.0f : -2.0f);
            }
            p5bVar.setTranslationY(M);
            p5bVarArr[i2].setAlpha(i2 == i ? 1.0f : 0.0f);
            i2++;
        }
    }

    public final boolean c() {
        long j = this.U;
        if (j > 0) {
            TLRPC.User user = this.K;
            return user != null && user.id == j;
        }
        TLRPC.Chat chat = this.L;
        return chat != null && chat.id == (-j);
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
            float M = xo6.a0 ? 0.0f : cn.M(68.0f);
            canvas2 = canvas;
            canvas2.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(68.0f) : 0), getMeasuredHeight() - 1, paint);
            paint.setAlpha(alpha);
        } else {
            canvas2 = canvas;
        }
        yg0 yg0Var = this.b;
        int measuredWidth = (yg0Var.getMeasuredWidth() / 2) + yg0Var.getLeft();
        int measuredHeight = (yg0Var.getMeasuredHeight() / 2) + yg0Var.getTop();
        lo5 lo5Var = this.a;
        lo5Var.f();
        if (this.i0 == 0.0f) {
            lo5Var.a(canvas2, measuredWidth, measuredHeight, this);
        }
        yg0Var.setScaleX(lo5Var.b());
        yg0Var.setScaleY(lo5Var.b());
        float b = lo5Var.b();
        io5 io5Var = this.y;
        io5Var.setScaleX(b);
        io5Var.setScaleY(lo5Var.b());
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(k5 k5Var, TLRPC.GroupCallParticipant groupCallParticipant, fh2 fh2Var, long j, TLRPC.FileLocation fileLocation, boolean z) {
        long c;
        this.I = fh2Var;
        this.Q = k5Var;
        this.U = j;
        this.J = groupCallParticipant;
        long F1 = fi7.F1(groupCallParticipant.peer);
        k5 k5Var2 = this.Q;
        p5b p5bVar = this.c;
        yg0 yg0Var = this.b;
        le0 le0Var = this.H;
        pn pnVar = this.s;
        if (F1 > 0) {
            TLRPC.User a2 = pq7.v1(k5Var2.a).a2(Long.valueOf(F1));
            this.K = a2;
            this.L = null;
            int i = this.Q.a;
            le0Var.q(a2);
            p5bVar.l(uwc.r(this.K), false);
            c = km3.c(this.K);
            TLRPC.User user = this.K;
            if (user != null) {
                if (user.verified) {
                    vs5 vs5Var = this.w;
                    if (vs5Var == null) {
                        vs5Var = new vs5(getContext());
                    }
                    this.w = vs5Var;
                    pnVar.g(vs5Var, z);
                } else if (km3.f(user.emoji_status) != 0) {
                    pnVar.j(km3.f(this.K.emoji_status), z);
                }
                pnVar.k(Integer.valueOf(l8c.v0(null, l8c.uk, false)));
                p5bVar.i(pnVar);
                ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                int i2 = k5Var.a;
                imageReceiver.d = i2;
                if (fileLocation == null) {
                    this.f0 = true;
                    yg0Var.m(xz5.e(fileLocation), "50_50", le0Var, null);
                } else {
                    xz5 l = xz5.l(i2, 1, this.K);
                    this.f0 = l != null;
                    yg0Var.m(l, "50_50", le0Var, this.K);
                }
            }
            TLRPC.User user2 = this.K;
            if (user2 == null || !user2.premium) {
                pnVar.g(null, z);
            } else {
                if (this.x == null) {
                    this.x = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                    this.x = new ko5(cn.M(14.0f), cn.M(14.0f), this.x);
                }
                pnVar.g(this.x, z);
            }
            pnVar.k(Integer.valueOf(l8c.v0(null, l8c.uk, false)));
            p5bVar.i(pnVar);
            ImageReceiver imageReceiver2 = yg0Var.getImageReceiver();
            int i22 = k5Var.a;
            imageReceiver2.d = i22;
            if (fileLocation == null) {
            }
        } else {
            TLRPC.Chat N0 = pq7.v1(k5Var2.a).N0(Long.valueOf(-F1));
            this.L = N0;
            this.K = null;
            int i3 = this.Q.a;
            le0Var.p(N0);
            c = km3.c(this.L);
            TLRPC.Chat chat = this.L;
            if (chat != null) {
                p5bVar.l(chat.title, false);
                TLRPC.Chat chat2 = this.L;
                if (chat2.verified) {
                    vs5 vs5Var2 = this.w;
                    if (vs5Var2 == null) {
                        vs5Var2 = new vs5(getContext());
                    }
                    this.w = vs5Var2;
                    pnVar.g(vs5Var2, z);
                } else if (km3.f(chat2.emoji_status) != 0) {
                    pnVar.j(km3.f(this.L.emoji_status), z);
                } else {
                    pnVar.g(null, z);
                }
                yg0Var.getImageReceiver().d = k5Var.a;
                if (fileLocation != null) {
                    this.f0 = true;
                    yg0Var.m(xz5.e(fileLocation), "50_50", le0Var, null);
                } else {
                    xz5 a = xz5.a(1, this.L);
                    this.f0 = a != null;
                    yg0Var.m(a, "50_50", le0Var, this.L);
                }
            }
        }
        pn pnVar2 = this.r;
        if (c != 0) {
            pnVar2.j(c, z);
            p5bVar.setLeftDrawable(pnVar2);
            pnVar2.k(Integer.valueOf(l8c.v0(null, l8c.uk, false)));
        } else {
            pnVar2.g(null, z);
            p5bVar.setLeftDrawable((Drawable) null);
        }
        a(z, false);
    }

    public final void f(int i, int i2) {
        if (this.a0 != i) {
            if (this.S) {
                this.P = l8c.v0(null, i, false);
            }
            this.a0 = i;
        }
        if (this.S) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
            yj9 yj9Var = this.f;
            yj9Var.setColorFilter(porterDuffColorFilter);
            l8c.G1(yj9Var.getDrawable(), i2 & 620756991, true);
        }
    }

    public yg0 getAvatarImageView() {
        return this.b;
    }

    public lo5 getAvatarWavesDrawable() {
        return this.a;
    }

    public int getClipHeight() {
        p5b p5bVar = this.e;
        if (TextUtils.isEmpty(p5bVar.getText()) || !this.f0) {
            p5bVar = this.d[4];
        }
        if (p5bVar.getLineCount() <= 1) {
            return getMeasuredHeight();
        }
        return cn.M(8.0f) + p5bVar.getTop() + p5bVar.getTextHeight();
    }

    public CharSequence getName() {
        return this.c.getText();
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.J;
    }

    public long getPeerId() {
        TLRPC.GroupCallParticipant groupCallParticipant = this.J;
        if (groupCallParticipant == null) {
            return 0L;
        }
        return fi7.F1(groupCallParticipant.peer);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false, false);
        pn pnVar = this.s;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = this.r;
        if (pnVar2 != null) {
            pnVar2.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d0) {
            cn.r(this.c0);
            this.d0 = false;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        pn pnVar = this.s;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = this.r;
        if (pnVar2 != null) {
            pnVar2.b();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo.isEnabled()) {
            TLRPC.GroupCallParticipant groupCallParticipant = this.J;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xo6.M0((!groupCallParticipant.muted || groupCallParticipant.can_self_unmute) ? 2131742735 : 2131742672, null)));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), TLObject.FLAG_30));
    }

    public void setAboutVisible(boolean z) {
        p5b[] p5bVarArr = this.d;
        if (z) {
            p5bVarArr[4].setTranslationY(0.0f);
        } else {
            p5bVarArr[4].setFullAlpha(0.0f);
        }
        invalidate();
    }

    public void setAmplitude(double d) {
        lo5 lo5Var = this.a;
        if (d <= 1.5d) {
            lo5Var.c(0.0d);
            return;
        }
        boolean z = this.d0;
        ho5 ho5Var = this.c0;
        if (z) {
            cn.r(ho5Var);
        }
        if (!this.e0) {
            this.e0 = true;
            a(true, false);
        }
        lo5Var.c(d);
        cn.h3(ho5Var, 500L);
        this.d0 = true;
    }

    public void setDrawAvatar(boolean z) {
        yg0 yg0Var = this.b;
        if (yg0Var.getImageReceiver().U0 != z) {
            yg0Var.getImageReceiver().u0(z, true);
        }
    }

    public void setDrawDivider(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setProgressToAvatarPreview(float f) {
        this.i0 = f;
        this.c.setTranslationX((xo6.a0 ? cn.M(53.0f) : -cn.M(53.0f)) * f);
        boolean c = c();
        p5b p5bVar = this.e;
        p5b[] p5bVarArr = this.d;
        if (!c || f <= 0.0f) {
            p5bVar.setVisibility(8);
            for (int i = 0; i < p5bVarArr.length; i++) {
                if (TextUtils.isEmpty(p5bVarArr[4].getText()) || p5bVarArr[4].getLineCount() <= 1) {
                    p5bVarArr[i].setTranslationX((xo6.a0 ? cn.M(53.0f) : -cn.M(53.0f)) * f);
                    p5bVarArr[i].h(0, 0);
                } else {
                    p5bVarArr[i].h(cn.M(92.0f), xo6.a0 ? cn.M(48.0f) : cn.M(53.0f));
                    p5bVarArr[i].setFullAlpha(f);
                    p5bVarArr[i].setTranslationX(0.0f);
                    p5bVarArr[i].invalidate();
                }
            }
        } else {
            float f2 = 1.0f - f;
            p5bVar.setTranslationX((xo6.a0 ? -cn.M(53.0f) : cn.M(53.0f)) * f2);
            p5bVar.setVisibility(0);
            p5bVar.setAlpha(f);
            p5bVarArr[4].setAlpha(f2);
            p5b p5bVar2 = p5bVarArr[4];
            boolean z = xo6.a0;
            int M = cn.M(53.0f);
            if (!z) {
                M = -M;
            }
            p5bVar2.setTranslationX(M * f);
        }
        this.b.setAlpha(f == 0.0f ? 1.0f : 0.0f);
        this.a.e(this, this.e0 && f == 0.0f);
        float f3 = 1.0f - f;
        yj9 yj9Var = this.f;
        yj9Var.setAlpha(f3);
        float f4 = (f3 * 0.4f) + 0.6f;
        yj9Var.setScaleX(f4);
        yj9Var.setScaleY(f4);
        invalidate();
    }

    @Override // e8c
    public final void updateColors() {
        p5b p5bVar;
        p5b[] p5bVarArr;
        p5b p5bVar2;
        try {
            this.M.setColor(l8c.v0(null, l8c.Pg, false));
            int i = this.j0;
            if (i >= 0 && (p5bVar = this.e) != null && (p5bVarArr = this.d) != null && i < p5bVarArr.length && (p5bVar2 = p5bVarArr[i]) != null) {
                n9c.a0(p5bVar2);
                p5bVar.setTextColor(p5bVarArr[this.j0].getTextColor());
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void d(mo5 mo5Var) {
    }
}
