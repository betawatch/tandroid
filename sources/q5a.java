// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class q5a extends FrameLayout implements ss7, tue {
    public static String[] f2;
    public final SparseIntArray A0;
    public boolean A1;
    public final SparseIntArray B0;
    public boolean B1;
    public final SparseIntArray C0;
    public boolean C1;
    public final SparseIntArray D0;
    public boolean D1;
    public final ArrayList E0;
    public String E1;
    public final ArrayList F0;
    public ArrayList F1;
    public boolean G0;
    public ArrayList G1;
    public int H;
    public final ArrayList H0;
    public ArrayList H1;
    public int I;
    public final ArrayList I0;
    public ArrayList I1;
    public int J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public u4a K;
    public final ArrayList K0;
    public boolean K1;
    public o5a L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public s3a N1;
    public final HashSet O;
    public final ArrayList O0;
    public d27 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public z4a S;
    public boolean S0;
    public int S1;
    public boolean T;
    public Integer T0;
    public int T1;
    public boolean U;
    public boolean U0;
    public long U1;
    public boolean V;
    public List V0;
    public y2b V1;
    public final ArrayList W;
    public z4a W0;
    public final s3a W1;
    public boolean X0;
    public final s3a X1;
    public float Y0;
    public g5a Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public en a1;
    public ValueAnimator a2;
    public int b;
    public q4a b0;
    public f4a b1;
    public final ep b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final wue d1;
    public Integer d2;
    public int e;
    public final k4a e0;
    public float e1;
    public int f;
    public final i91 f0;
    public float f1;
    public final x04[] g0;
    public final e g1;
    public int h;
    public x04 h0;
    public final byte h1;
    public final i4a i0;
    public final o4a i1;
    public final h4a j0;
    public int j1;
    public final yi8 k0;
    public boolean k1;
    public final n4a l0;
    public boolean l1;
    public final d4a m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final c4a o0;
    public PorterDuffColorFilter o1;
    public final wf0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final b72 r0;
    public int r1;
    public int s;
    public final View s0;
    public cn s1;
    public final p4a t0;
    public Rect t1;
    public final a5a u0;
    public View u1;
    public final e4a v0;
    public float v1;
    public int w;
    public final vz6 w0;
    public z4a w1;
    public int x;
    public final View x0;
    public Rect x1;
    public int y;
    public int y0;
    public final OvershootInterpolator y1;
    public final ArrayList z0;
    public ValueAnimator z1;
    public static final List e2 = Arrays.asList("😖", "😫", "🫠", "😨", "❓");
    public static final boolean[] g2 = new boolean[4];
    public static final HashMap h2 = new HashMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q5a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, wue wueVar, int i2, int i3) {
        super(context);
        int i4;
        int i5;
        float f;
        Integer num2;
        boolean z3;
        Integer num3;
        boolean z4;
        Integer num4;
        boolean z5;
        float f3;
        int i6 = i;
        int i7 = i3;
        this.N = new HashSet();
        this.O = new HashSet();
        Paint paint = new Paint(1);
        this.P = paint;
        Paint paint2 = new Paint(1);
        this.Q = paint2;
        this.W = new ArrayList();
        this.c0 = zhf.w0;
        this.g0 = new x04[2];
        this.z0 = new ArrayList();
        this.A0 = new SparseIntArray();
        this.B0 = new SparseIntArray();
        this.C0 = new SparseIntArray();
        this.D0 = new SparseIntArray();
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.G0 = false;
        this.H0 = new ArrayList();
        this.I0 = new ArrayList();
        this.J0 = new ArrayList();
        this.K0 = new ArrayList();
        this.L0 = new ArrayList();
        this.M0 = new ArrayList();
        this.N0 = new ArrayList();
        this.O0 = new ArrayList();
        this.P0 = new ArrayList();
        this.Q0 = new ArrayList();
        this.R0 = false;
        this.S0 = false;
        this.U0 = true;
        this.Z0 = new ImageReceiver(null);
        this.l1 = true;
        this.q1 = 1.0f;
        this.v1 = 1.0f;
        this.y1 = new OvershootInterpolator(2.0f);
        this.A1 = false;
        this.B1 = false;
        this.C1 = false;
        this.D1 = false;
        this.K1 = false;
        this.L1 = false;
        this.P1 = false;
        this.Q1 = false;
        this.S1 = -1;
        this.T1 = -1;
        this.U1 = -1L;
        this.W1 = new s3a(this, (byte) 3);
        this.X1 = new s3a(this, (byte) 4);
        this.b2 = new ep((int[]) null);
        this.c2 = new Paint();
        this.d1 = wueVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = gg7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == ave.u0(ave.p6, wueVar);
        paint.setColor(ave.u0(ave.c6, wueVar));
        paint2.setColor(en2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(o3i.b(num.intValue(), pm.M(26.0f), pm.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > pm.M(170.0f);
        setFocusableInTouchMode(true);
        byte b = 14;
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 7) {
            this.h1 = i2;
            setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            setOnTouchListener(new d7(this, b));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.q0 = view;
            Drawable mutate = getResources().getDrawable(R.drawable.shadowed_bubble1).mutate();
            bwe.x(this, mutate, ave.A8, wueVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, g2i.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / pm.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        i91 i91Var = new i91((Object) this, context, (Object) wueVar, (byte) 17);
        this.f0 = i91Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        k4a k4aVar = new k4a(this, context, z7, z7, wueVar, num5);
        Integer num6 = num5;
        wue wueVar2 = wueVar;
        this.e0 = k4aVar;
        if (!z7) {
            k4aVar.setOutlineProvider(new l4a(this, num6));
            k4aVar.setClipToOutline(true);
            if (z7) {
                k4aVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            k4aVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        }
        k4aVar.addView(i91Var, g2i.c(-1.0f, -1));
        addView(k4aVar, g2i.d(-1, -1.0f, ws7.D1, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            b72 b72Var = new b72(context, (byte) 25);
            this.r0 = b72Var;
            Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
            bwe.x(this, drawable, ave.A8, wueVar2, PorterDuff.Mode.MULTIPLY);
            b72Var.setBackground(drawable);
            i4 = 3;
            int i8 = (l() ? 80 : 48) | 3;
            float intValue = (num6.intValue() / pm.p) + (z6 ? -25 : 10);
            float f4 = l() ? 0.0f : this.h1 + 5;
            if (l()) {
                i5 = 14;
                f3 = this.h1 + 14;
            } else {
                i5 = 14;
                f3 = 0.0f;
            }
            addView(b72Var, g2i.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
        } else {
            i4 = 3;
            i5 = 14;
        }
        boolean z8 = (eVar == null || i6 == i4 || i6 == 6 || i6 == 5 || i6 == 7 || i6 == 4 || i6 == 9 || i6 == 10 || !z2) ? false : true;
        int i9 = 0;
        while (true) {
            if (i9 >= 2) {
                break;
            }
            Integer num7 = num6;
            if (i6 != 4) {
                num3 = num7;
                z4 = true;
            } else {
                num3 = num7;
                z4 = false;
            }
            if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) {
                num4 = num3;
                z5 = true;
            } else {
                num4 = num3;
                z5 = false;
            }
            Integer num8 = num4;
            int i10 = i9;
            wue wueVar3 = wueVar2;
            int i11 = i6;
            m4a m4aVar = new m4a(this, context, wueVar3, z4, z5, i11, z8 ? new s2a((Object) this, (Object) eVar, (byte) 1) : null, i7, i);
            u04 u04Var = m4aVar.y;
            if (u04Var != null) {
                u04Var.setOnLongClickListener(new lu(this, (byte) 16));
            }
            m4aVar.a0 = false;
            if (i11 == 4) {
                m4aVar.setAnimatedEmojiCacheType(13);
            } else {
                m4aVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            m4aVar.R = num8 == null;
            m4aVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(m4aVar, g2i.c(36.0f, -1));
            }
            this.g0[i10] = m4aVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            wueVar2 = wueVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        wue wueVar4 = wueVar2;
        int i12 = i6;
        int i13 = i5;
        x04[] x04VarArr = this.g0;
        this.h0 = x04VarArr[0];
        x04VarArr[1].setVisibility(8);
        i4a i4aVar = new i4a(context, num9, (byte) 1);
        this.i0 = i4aVar;
        bwe.h(ave.X6, wueVar4, i4aVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(i4aVar, g2i.d(-1, 1.0f / pm.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        pm.Y3(i4aVar, true, f, true, false);
        n4a n4aVar = new n4a(this, context, i12);
        this.l0 = n4aVar;
        o4a o4aVar = new o4a();
        this.i1 = o4aVar;
        o4aVar.c = (short) 220;
        o4aVar.e = (short) 260;
        o4aVar.f = (short) 160;
        o4aVar.g = (short) 160;
        o4aVar.m = false;
        t43 t43Var = t43.h;
        o4aVar.i = t43Var;
        o4aVar.C = false;
        n4aVar.setItemAnimator(o4aVar);
        float f5 = f;
        n4aVar.setPadding(pm.M(5.0f), pm.M(2.0f), pm.M(5.0f), pm.M(38.0f));
        p4a p4aVar = new p4a(this);
        this.t0 = p4aVar;
        n4aVar.setAdapter(p4aVar);
        e4a e4aVar = new e4a(this, (byte) 1);
        this.v0 = e4aVar;
        n4aVar.setLayoutManager(e4aVar);
        e4aVar.O = new b4a(this, (byte) 0);
        yi8 yi8Var = new yi8(context, (byte) 10);
        this.k0 = yi8Var;
        c4a c4aVar = new c4a(this, context);
        this.o0 = c4aVar;
        c4aVar.addView(n4aVar, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        yi8Var.addView(c4aVar, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        d4a d4aVar = new d4a(this, context);
        this.m0 = d4aVar;
        if (d4aVar.getItemAnimator() != null) {
            num2 = num9;
            d4aVar.getItemAnimator().n(180L);
            d4aVar.getItemAnimator().i = t43Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(rf6.M0(2131747748, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(rf6.M0(2131747749, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(rf6.M0(2131747710, null));
        } else if (i12 == i13) {
            textView.setText(rf6.M0(2131747750, null));
        } else {
            textView.setText(rf6.M0(2131747739, null));
        }
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, ave.xf, wueVar4);
        wf0 wf0Var = new wf0(context);
        this.p0 = wf0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(wf0Var, g2i.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        yi8Var.addView(frameLayout, g2i.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        d4aVar.setPadding(pm.M(5.0f), pm.M(54.0f), pm.M(5.0f), pm.M(38.0f));
        a5a a5aVar = new a5a(this);
        this.u0 = a5aVar;
        d4aVar.setAdapter(a5aVar);
        e4a e4aVar2 = new e4a(this, (byte) 0);
        d4aVar.setLayoutManager(e4aVar2);
        e4aVar2.O = new b4a(this, (byte) 1);
        d4aVar.setVisibility(8);
        yi8Var.addView(d4aVar, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(yi8Var, g2i.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / pm.p) + 36.0f, 0.0f, 0.0f));
        vz6 vz6Var = new vz6(n4aVar, e4aVar);
        this.w0 = vz6Var;
        vz6Var.i = new hy3(this, (byte) 4);
        vz6Var.h = new t3a(this);
        g4a g4aVar = new g4a(this, i12, context, wueVar4, num);
        n4aVar.a1 = g4aVar;
        vx4 vx4Var = (vx4) n4aVar.O1.a;
        vx4Var.t = true;
        vx4Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        d4aVar.a1 = g4aVar;
        vx4 vx4Var2 = (vx4) d4aVar.O1.a;
        vx4Var2.t = true;
        vx4Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        wz9 wz9Var = new wz9(this, i12, (byte) 1);
        n4aVar.setOnItemClickListener(wz9Var);
        d4aVar.setOnItemClickListener(wz9Var);
        h4a h4aVar = new h4a(this, context, z2);
        this.j0 = h4aVar;
        h4aVar.setTranslationY(-pm.M(52.0f));
        h4aVar.setVisibility(4);
        yi8Var.addView(h4aVar, g2i.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        i4a i4aVar2 = new i4a(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
        int i14 = ave.A8;
        xve K = bwe.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.k(i4aVar2, drawable2, K.a, -1, 2, K.d, wueVar, mode);
        i4aVar2.setBackground(drawable2);
        i4aVar2.setAlpha(0.0f);
        this.e0.addView(i4aVar2, g2i.d(-1, 20.0f, 55, 0.0f, (f5 / pm.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
        bwe.x(this, drawable3, i14, wueVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, g2i.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, g2i.c(-1.0f, -1));
        int i15 = this.c0;
        cw6.e0(i15);
        cw6.e0(i15).E(5);
        if (i12 == i13) {
            gg7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            cw6.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (gg7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                cw6.e0(i15).d1(5, false, false);
                gg7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            cw6.e0(i15).O(2, false);
            cw6.e0(i15).b1();
            cw6.e0(i15).o0(new v6c(), false);
        } else if (i12 == 0 || i12 == 12) {
            cw6.e0(i15).O(0, true);
            cw6.e0(i15).o0(new w6c(), false);
        } else if (i12 == 3) {
            cw6.e0(i15).y();
        } else if (i12 == 4) {
            cw6.e0(i15).Z0(false, true, false, 0);
            cw6.e0(i15).E(0);
        }
        this.Z0.k0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            ax2 ax2Var = sq5.z().p;
            if (((CountDownLatch) ax2Var.c) == null) {
                z3 = true;
                ax2Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            cm5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, wf0 wf0Var) {
        List list;
        tq5 c;
        String str;
        if (wf0Var != null) {
            ArrayList arrayList = new ArrayList(cw6.e0(i).w0[1]);
            Collections.shuffle(arrayList);
            int round = (int) Math.round(Math.random() * 10.0d);
            TLRPC.Document document = null;
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                list = e2;
                if (i2 >= size) {
                    break;
                }
                if ((arrayList.get(i2) instanceof uzc) && ((uzc) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((uzc) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(z77.W(document2, null, null))) {
                            int i4 = round - 1;
                            if (round <= 0) {
                                round = i4;
                                document = document2;
                                break;
                            } else {
                                round = i4;
                                document = document2;
                            }
                        }
                        i3++;
                    }
                }
                if (document != null && round <= 0) {
                    break;
                } else {
                    i2++;
                }
            }
            if (document == null || round > 0) {
                ArrayList arrayList3 = new ArrayList(cw6.e0(i).u0(5));
                Collections.shuffle(arrayList3);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    if (arrayList3.get(i5) != null && ((dpd) arrayList3.get(i5)).documents != null) {
                        ArrayList arrayList4 = new ArrayList(((dpd) arrayList3.get(i5)).documents);
                        Collections.shuffle(arrayList4);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList4.size()) {
                                break;
                            }
                            TLRPC.Document document3 = (TLRPC.Document) arrayList4.get(i6);
                            if (document3 != null && list.contains(z77.W(document3, null, null))) {
                                int i7 = round - 1;
                                if (round <= 0) {
                                    round = i7;
                                    document = document3;
                                    break;
                                } else {
                                    round = i7;
                                    document = document3;
                                }
                            }
                            i6++;
                        }
                    }
                    if (document != null && round <= 0) {
                        break;
                    }
                }
            }
            if (document != null) {
                ijb d = lr3.d(document.thumbs, ave.g6, 0.2f, false);
                TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    c = tq5.c(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && z77.W2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    c = tq5.c(document);
                    str = "36_36";
                }
                wf0Var.setLayerNum(7);
                wf0Var.setRoundRadius(pm.M(4.0f));
                wf0Var.k(c, str, tq5.d(y, document), "36_36", d, document);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCacheType() {
        int i = 13;
        int i2 = this.d0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return en.f();
            }
            if (i2 != 3 && i2 != 4) {
                i = 2;
                if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10 && i2 != 2) {
                    return 3;
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable getPremiumStar() {
        Drawable e;
        if (this.n1 == null) {
            int i = this.d0;
            if (i == 5 || i == 9 || i == 10 || i == 7) {
                e = c50.e(a.b, R.drawable.msg_filled_blocked);
                this.n1 = e;
            } else {
                e = c50.e(a.b, R.drawable.msg_settings_premium);
                this.n1 = e;
            }
            e.setColorFilter(this.o1);
        }
        return this.n1;
    }

    public static ArrayList h(ArrayList arrayList, HashSet hashSet) {
        if (hashSet == null) {
            return arrayList;
        }
        int i = 0;
        while (i < arrayList.size()) {
            TLRPC.Document document = (TLRPC.Document) arrayList.get(i);
            if (document == null || hashSet.contains(Long.valueOf(document.id))) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public static TLRPC.Document i(dpd dpdVar, String str) {
        long j;
        if (dpdVar == null) {
            return null;
        }
        String c = wx3.c(str);
        int i = 0;
        while (true) {
            if (i >= dpdVar.packs.size()) {
                j = 0;
                break;
            }
            if (!dpdVar.packs.get(i).documents.isEmpty() && TextUtils.equals(wx3.c(dpdVar.packs.get(i).emoticon), c)) {
                j = dpdVar.packs.get(i).documents.get(0).longValue();
                break;
            }
            i++;
        }
        if (j == 0) {
            return null;
        }
        for (int i2 = 0; i2 < dpdVar.documents.size(); i2++) {
            TLRPC.Document document = dpdVar.documents.get(i2);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static void r(int i) {
        boolean[] zArr = g2;
        if (zArr[i]) {
            return;
        }
        cw6.e0(i);
        zArr[i] = true;
        cw6.e0(i).E(5);
        cw6.e0(i).O(0, true);
        cw6.e0(i).D();
        cw6.e0(i).o0(new w6c(), false);
        cw6.e0(i).S();
        cw6.e0(i).y();
        l5b.I3.c(i, 1, new yh3(i, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigReactionAnimatedEmoji(en enVar) {
        en enVar2;
        if (!this.M || (enVar2 = this.a1) == enVar) {
            return;
        }
        if (enVar2 != null) {
            enVar2.o(this);
        }
        this.a1 = enVar;
        if (enVar != null) {
            enVar.setColorFilter(this.o1);
            this.a1.b(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x00ba, code lost:
    
        if (r12 == 4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x086f, code lost:
    
        if (r8.set.channel_emoji_status != false) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x085c, code lost:
    
        if (r9 == false) goto L393;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0459 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x04e8 A[LOOP:5: B:123:0x04e2->B:125:0x04e8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0b50  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b5e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0b6f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0b56  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x02e7 A[LOOP:30: B:536:0x02df->B:538:0x02e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:543:0x030c A[LOOP:31: B:541:0x0306->B:543:0x030c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03ff A[LOOP:2: B:79:0x03f9->B:81:0x03ff, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0444  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(boolean z, boolean z2, boolean z3) {
        ArrayList arrayList;
        SparseIntArray sparseIntArray;
        SparseIntArray sparseIntArray2;
        boolean z4;
        ArrayList arrayList2;
        int i;
        pwb pwbVar;
        ArrayList<Long> arrayList3;
        int i2;
        int i3;
        int i4;
        pwb pwbVar2;
        HashSet hashSet;
        ArrayList arrayList4;
        ArrayList S;
        int i5;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList5;
        int size;
        int i9;
        long j;
        int i10;
        ArrayList arrayList6;
        int i11;
        n4a n4aVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        cw6 cw6Var;
        int i14;
        ArrayList arrayList8;
        SparseIntArray sparseIntArray4;
        rzc rzcVar;
        ArrayList<TLRPC.Document> arrayList9;
        a7c a7cVar;
        boolean z5;
        ArrayList arrayList10;
        SparseIntArray sparseIntArray5;
        SparseIntArray sparseIntArray6;
        int i15;
        SparseIntArray sparseIntArray7;
        SparseIntArray sparseIntArray8;
        rzc rzcVar2;
        boolean z6;
        ArrayList arrayList11;
        int i16;
        int i17;
        int i18;
        boolean z7;
        int i19;
        dpd dpdVar;
        ArrayList<Long> arrayList12;
        boolean z8 = !this.T ? false : z2;
        int i20 = this.c0;
        cw6 e0 = cw6.e0(i20);
        if (z || (arrayList = this.P0) == null) {
            arrayList = new ArrayList(e0.u0(this.U ? 0 : 5));
            this.P0 = arrayList;
        }
        ArrayList arrayList13 = new ArrayList(e0.w0[1]);
        ArrayList arrayList14 = this.z0;
        ArrayList arrayList15 = new ArrayList(arrayList14);
        this.y0 = 0;
        this.f = -1;
        this.b = -1;
        this.r = -1;
        this.s = -1;
        this.c = -1;
        this.h = -1;
        this.n = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        ArrayList arrayList16 = this.H0;
        arrayList16.clear();
        this.O0.clear();
        ArrayList arrayList17 = this.L0;
        arrayList17.clear();
        ArrayList arrayList18 = this.M0;
        arrayList18.clear();
        ArrayList arrayList19 = this.Q0;
        arrayList19.clear();
        SparseIntArray sparseIntArray9 = this.A0;
        sparseIntArray9.clear();
        SparseIntArray sparseIntArray10 = this.B0;
        sparseIntArray10.clear();
        SparseIntArray sparseIntArray11 = this.C0;
        sparseIntArray11.clear();
        arrayList14.clear();
        boolean z9 = z8;
        SparseIntArray sparseIntArray12 = this.D0;
        sparseIntArray12.clear();
        cw6 cw6Var2 = e0;
        this.W.clear();
        ArrayList arrayList20 = this.J0;
        arrayList20.clear();
        ArrayList arrayList21 = this.K0;
        arrayList21.clear();
        SparseIntArray sparseIntArray13 = sparseIntArray12;
        ArrayList arrayList22 = this.I0;
        arrayList22.clear();
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList23 = arrayList13;
        int i21 = this.d0;
        if (isEmpty) {
            sparseIntArray = sparseIntArray10;
        } else {
            sparseIntArray = sparseIntArray10;
        }
        if (i21 != 5 && i21 != 7 && i21 != 8) {
            int i22 = this.y0;
            sparseIntArray2 = sparseIntArray9;
            this.y0 = i22 + 1;
            this.a = i22;
            arrayList14.add(9L);
            z4 = this.R0;
            if (i21 != 5 || i21 == 7) {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                if (i != 0) {
                    this.y0++;
                    arrayList14.add(2L);
                }
                pwbVar = cw6.e0(i20).R1;
                if (pwbVar != null && (arrayList3 = pwbVar.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < pwbVar.document_id.size()) {
                        arrayList16.add(new pn(pwbVar.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        pwbVar = pwbVar;
                    }
                    for (i3 = 0; i3 < arrayList16.size(); i3++) {
                        arrayList14.add(Long.valueOf((((pn) arrayList16.get(i3)).getDocumentId() * 13) + 43223));
                        this.y0++;
                    }
                }
            } else if (i21 != 4) {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                if (i21 == 6) {
                    if (i != 0) {
                        this.y0++;
                        arrayList14.add(2L);
                    }
                    ArrayList arrayList24 = cw6.e0(i20).n;
                    for (int i23 = 0; i23 < arrayList24.size(); i23++) {
                        arrayList20.add(((blb) arrayList24.get(i23)).activate_animation);
                    }
                    int i24 = 0;
                    while (i24 < arrayList20.size()) {
                        arrayList14.add(Long.valueOf((((TLRPC.Document) arrayList20.get(i24)).id * 13) + 62425));
                        this.y0++;
                        i24++;
                        arrayList20 = arrayList20;
                    }
                } else if (i21 == 3) {
                    int i25 = this.y0;
                    this.y0 = i25 + 1;
                    this.y = i25;
                    arrayList14.add(12L);
                    int i26 = this.y0;
                    this.y0 = i26 + 1;
                    this.x = i26;
                    arrayList14.add(7L);
                    String str = zhf.h(i20).i0;
                    if (str != null) {
                        dpd r0 = cw6.e0(i20).r0(str);
                        dpdVar = r0 == null ? cw6.e0(i20).p0(str) : r0;
                    } else {
                        dpdVar = null;
                    }
                    if (dpdVar != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        ArrayList<TLRPC.Document> arrayList25 = dpdVar.documents;
                        if (arrayList25 != null && !arrayList25.isEmpty()) {
                            int i27 = 0;
                            while (i27 < dpdVar.documents.size()) {
                                arrayList16.add(new pn(dpdVar.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                dpdVar = dpdVar;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((pn) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.y0++;
                        }
                    }
                }
            } else if (this.U) {
                arrayList20.addAll(cw6.e0(i20).j0[0]);
                i = z4 ? 1 : 0;
                int i29 = 0;
                while (i29 < arrayList20.size()) {
                    arrayList14.add(Long.valueOf((((TLRPC.Document) arrayList20.get(i29)).id * 13) + 62425));
                    this.y0++;
                    i29++;
                    arrayList = arrayList;
                }
                arrayList2 = arrayList;
            } else {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                pwb pwbVar3 = this.V ? cw6.e0(i20).P1 : cw6.e0(i20).Q1;
                if (pwbVar3 != null && (arrayList12 = pwbVar3.document_id) != null && !arrayList12.isEmpty()) {
                    o24 o24Var = new o24();
                    o24Var.f = true;
                    o24Var.g = false;
                    o24Var.h = true;
                    o24Var.e = true;
                    o24Var.b = new yzc();
                    o24Var.a = pwbVar3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(o24Var);
                    int i30 = 0;
                    while (i30 < pwbVar3.document_id.size()) {
                        arrayList16.add(new pn(pwbVar3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        pwbVar3 = pwbVar3;
                    }
                    for (int i31 = 0; i31 < arrayList16.size(); i31++) {
                        arrayList14.add(Long.valueOf((((pn) arrayList16.get(i31)).getDocumentId() * 13) + 43223));
                        this.y0++;
                    }
                }
            }
            if (this.S0 || i21 == 13 || i21 == 2 || i21 == 11 || i21 == 3 || i21 == 6 || i21 == 8 || i21 == 4 || i21 == 5 || i21 == 7) {
                i4 = 2;
            } else {
                int i32 = this.y0;
                i4 = 2;
                this.y0 = i32 + 1;
                this.w = i32;
                arrayList14.add(6L);
            }
            if ((i21 != 9 || i21 == 10) && (pwbVar2 = cw6.e0(i20).S1) != null) {
                HashSet hashSet3 = new HashSet();
                hashSet3.addAll(pwbVar2.document_id);
                hashSet = hashSet3;
            } else {
                hashSet = null;
            }
            if (this.V0 == null) {
                this.d = this.y0;
                ArrayList arrayList26 = new ArrayList(this.V0);
                if (i21 == 13 && arrayList26.size() > 8) {
                    arrayList26.subList(8, arrayList26.size()).clear();
                } else if (i21 == 14) {
                    arrayList11 = new ArrayList();
                    int i33 = 0;
                    while (i33 < arrayList26.size()) {
                        if (((p99) arrayList26.get(i33)).e) {
                            arrayList11.add((p99) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((p99) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((p99) arrayList17.get(i16)).hashCode() * 13) - 5632));
                        i16++;
                        arrayList21 = arrayList21;
                    }
                    arrayList4 = arrayList21;
                    int size2 = arrayList17.size() + this.y0;
                    this.y0 = size2;
                    this.e = size2;
                    if (!arrayList26.isEmpty() && i21 != 8 && i21 != 11 && i21 != 13) {
                        i18 = 0;
                        while (true) {
                            if (i18 < arrayList26.size()) {
                                z7 = true;
                                break;
                            } else {
                                if (((p99) arrayList26.get(i18)).g != 0) {
                                    z7 = false;
                                    break;
                                }
                                i18++;
                            }
                        }
                        if (i21 != 14) {
                            if (!z7) {
                                int i35 = this.y0;
                                this.y0 = i35 + 1;
                                this.f = i35;
                                arrayList14.add(4L);
                            } else if (zhf.h(i20).p()) {
                                int i36 = this.y0;
                                this.y0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.y0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((p99) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
                        }
                        int size3 = arrayList18.size() + this.y0;
                        this.y0 = size3;
                        this.c = size3;
                    }
                    if (arrayList11 != null && !arrayList11.isEmpty()) {
                        int i37 = this.y0;
                        this.y0 = i37 + 1;
                        this.H = i37;
                        arrayList14.add(8L);
                        this.I = this.y0;
                        this.N0 = arrayList11;
                        for (i17 = 0; i17 < arrayList11.size(); i17++) {
                            arrayList14.add(Long.valueOf(((p99) arrayList11.get(i17)).c * 19));
                        }
                        int size4 = arrayList11.size() + this.y0;
                        this.y0 = size4;
                        this.J = size4;
                    }
                }
                arrayList11 = null;
                if (i21 != 8) {
                }
                arrayList17.addAll(arrayList26);
                i16 = 0;
                while (i16 < arrayList17.size()) {
                }
                arrayList4 = arrayList21;
                int size22 = arrayList17.size() + this.y0;
                this.y0 = size22;
                this.e = size22;
                if (!arrayList26.isEmpty()) {
                    i18 = 0;
                    while (true) {
                        if (i18 < arrayList26.size()) {
                        }
                        i18++;
                    }
                    if (i21 != 14) {
                    }
                    this.b = this.y0;
                    arrayList18.addAll(arrayList26);
                    while (i19 < arrayList18.size()) {
                    }
                    int size32 = arrayList18.size() + this.y0;
                    this.y0 = size32;
                    this.c = size32;
                }
                if (arrayList11 != null) {
                    int i372 = this.y0;
                    this.y0 = i372 + 1;
                    this.H = i372;
                    arrayList14.add(8L);
                    this.I = this.y0;
                    this.N0 = arrayList11;
                    while (i17 < arrayList11.size()) {
                    }
                    int size42 = arrayList11.size() + this.y0;
                    this.y0 = size42;
                    this.J = size42;
                }
            } else {
                arrayList4 = arrayList21;
                if (i21 == 0 || i21 == 12 || i21 == 9 || i21 == 10) {
                    cw6 e02 = cw6.e0(i20);
                    Long[] lArr = e02.J0;
                    ArrayList[] arrayListArr = e02.I0;
                    if (!e02.K0[0]) {
                        e02.O(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        e02.O(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    dpd o0 = cw6.e0(i20).o0((i21 == 0 || i21 == 12) ? new w6c() : new v6c(), true);
                    if (o0 != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            S = cw6.e0(i20).S();
                        } else {
                            cw6 e03 = cw6.e0(i20);
                            Long[] lArr2 = e03.J0;
                            ArrayList[] arrayListArr2 = e03.I0;
                            if (e03.K0[i4]) {
                                i8 = i4;
                                if (arrayListArr2[i8] == null || (lArr2[i8] != null && (System.currentTimeMillis() / 1000) - lArr2[i8].longValue() > 1800)) {
                                    e03.O(i8, false);
                                }
                            } else {
                                i8 = i4;
                                e03.O(i8, true);
                            }
                            S = arrayListArr2[i8];
                        }
                        ArrayList<TLRPC.Document> arrayList28 = o0.documents;
                        if (arrayList28 != null && !arrayList28.isEmpty()) {
                            for (int i38 = 0; i38 < Math.min(7, o0.documents.size()); i38++) {
                                arrayList16.add(new pn(o0.documents.get(i38), (Paint.FontMetricsInt) null));
                                if (arrayList16.size() + i >= 104) {
                                    break;
                                }
                            }
                        }
                        if ((i21 == 0 || i21 == 12) && arrayList27 != null && !arrayList27.isEmpty()) {
                            int size5 = arrayList27.size();
                            int i39 = 0;
                            while (i39 < size5) {
                                Object obj = arrayList27.get(i39);
                                i39++;
                                Long h = iif.h((rwb) obj);
                                if (h != null) {
                                    while (true) {
                                        if (i5 >= arrayList16.size()) {
                                            ArrayList arrayList29 = arrayList27;
                                            int i40 = size5;
                                            arrayList16.add(new pn(h.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                            arrayList27 = arrayList29;
                                            size5 = i40;
                                        } else {
                                            i5 = ((pn) arrayList16.get(i5)).getDocumentId() != h.longValue() ? i5 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (S != null && !S.isEmpty()) {
                            int size6 = S.size();
                            int i41 = 0;
                            while (i41 < size6) {
                                Object obj2 = S.get(i41);
                                i41++;
                                Long h3 = iif.h((rwb) obj2);
                                if (h3 != null) {
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList16.add(new pn(h3.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                        } else {
                                            i7 = ((pn) arrayList16.get(i7)).getDocumentId() != h3.longValue() ? i7 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList16.size() <= 40 - i || this.G0) {
                            for (int i42 = 0; i42 < arrayList16.size(); i42++) {
                                arrayList14.add(Long.valueOf((((pn) arrayList16.get(i42)).getDocumentId() * 13) + 43223));
                                this.y0++;
                            }
                        } else {
                            for (int i43 = 0; i43 < 39 - i; i43++) {
                                arrayList14.add(Long.valueOf((((pn) arrayList16.get(i43)).getDocumentId() * 13) + 43223));
                                this.y0++;
                            }
                            arrayList14.add(Long.valueOf(((((arrayList16.size() - 40) + i) + 1) * 13) - 5531));
                            u4a u4aVar = this.K;
                            if (u4aVar != null) {
                                TextView textView = u4aVar.a;
                                StringBuilder sb = new StringBuilder("+");
                                i6 = 1;
                                sb.append((arrayList16.size() - 40) + i + 1);
                                textView.setText(sb.toString());
                            } else {
                                i6 = 1;
                            }
                            sparseIntArray11.put(this.y0, -1);
                            this.y0 += i6;
                        }
                    }
                }
            }
            arrayList22.clear();
            long j2 = 13334;
            if (i21 != 0 || i21 == 12 || i21 == 9 || i21 == 10) {
                c0b D = l0b.v(i20, false).D(getDialogId(), true);
                D.a();
                arrayList5 = new ArrayList();
                ArrayList arrayList30 = D.l;
                size = arrayList30.size();
                i9 = 0;
                while (i9 < size) {
                    Object obj3 = arrayList30.get(i9);
                    i9++;
                    fwc fwcVar = ((etc) obj3).gift;
                    if (fwcVar instanceof nxc) {
                        arrayList5.add((nxc) fwcVar);
                    }
                }
                j = 322;
                if (arrayList5.isEmpty()) {
                    int i44 = this.y0;
                    this.y0 = i44 + 1;
                    this.n = i44;
                    arrayList14.add(22L);
                    this.r = this.y0;
                    int size7 = arrayList5.size();
                    int i45 = 0;
                    while (i45 < size7) {
                        Object obj4 = arrayList5.get(i45);
                        i45++;
                        nxc nxcVar = (nxc) obj4;
                        arrayList14.add(Long.valueOf((nxcVar.id * 322) + 13334));
                        this.y0++;
                        arrayList22.add(nxcVar);
                    }
                    this.s = this.y0;
                    this.h0.l(true);
                } else {
                    this.h0.l(false);
                }
                i10 = 13;
            } else {
                i10 = 13;
                j = 322;
            }
            if (i21 == i10) {
                String[][] strArr = pz3.e;
                for (int i46 = 0; i46 < 8; i46++) {
                    String[] strArr2 = strArr[i46];
                    int length = strArr2.length;
                    int i47 = 0;
                    while (i47 < length) {
                        arrayList4.add(strArr2[i47]);
                        long j3 = j2;
                        arrayList14.add(Long.valueOf((r10.hashCode() * j) + j3));
                        this.y0++;
                        i47++;
                        j2 = j3;
                    }
                }
            }
            ArrayList arrayList31 = this.F0;
            if (i21 != 8 && i21 != 13 && i21 != 14) {
                i15 = 0;
                while (i15 < arrayList2.size()) {
                    ArrayList arrayList32 = arrayList2;
                    dpd dpdVar2 = (dpd) arrayList32.get(i15);
                    if (dpdVar2 != null && (rzcVar2 = dpdVar2.set) != null) {
                        if (i21 == 5 || i21 == 7) {
                            if (rzcVar2 != null) {
                                if (rzcVar2.text_color) {
                                    z6 = true;
                                } else {
                                    ArrayList<TLRPC.Document> arrayList33 = dpdVar2.documents;
                                    if (arrayList33 != null && !arrayList33.isEmpty()) {
                                        z6 = z77.P4(dpdVar2.documents.get(0));
                                    }
                                }
                            }
                            z6 = false;
                        }
                        long j4 = (i21 == 10 || i21 == 9) ? 9211L : 9211L;
                        rzc rzcVar3 = dpdVar2.set;
                        if ((rzcVar3.emojis || this.U) && !arrayList31.contains(Long.valueOf(rzcVar3.id))) {
                            sparseIntArray8 = sparseIntArray2;
                            sparseIntArray8.put(this.y0, arrayList19.size());
                            sparseIntArray7 = sparseIntArray;
                            sparseIntArray7.put(arrayList19.size(), this.y0);
                            this.y0++;
                            arrayList14.add(Long.valueOf((dpdVar2.set.id * 13) + j4));
                            o24 o24Var2 = new o24();
                            o24Var2.f = true;
                            o24Var2.g = false;
                            o24Var2.h = true;
                            if (i21 == 4) {
                                o24Var2.e = false;
                            } else {
                                o24Var2.e = !z77.i4(dpdVar2);
                            }
                            o24Var2.b = dpdVar2.set;
                            o24Var2.c = h(dpdVar2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(o24Var2);
                            this.y0 = o24Var2.c.size() + this.y0;
                            for (int i48 = 0; i48 < o24Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) o24Var2.c.get(i48)).id * 13) + 3212));
                            }
                            i15++;
                            arrayList2 = arrayList32;
                            sparseIntArray2 = sparseIntArray8;
                            sparseIntArray = sparseIntArray7;
                        }
                    }
                    sparseIntArray7 = sparseIntArray;
                    sparseIntArray8 = sparseIntArray2;
                    i15++;
                    arrayList2 = arrayList32;
                    sparseIntArray2 = sparseIntArray8;
                    sparseIntArray = sparseIntArray7;
                }
            }
            SparseIntArray sparseIntArray14 = sparseIntArray;
            SparseIntArray sparseIntArray15 = sparseIntArray2;
            if (!this.U || i21 == 8 || i21 == 13) {
                arrayList6 = arrayList19;
                i11 = 14;
            } else {
                i11 = 14;
                if (i21 != 14) {
                    int i49 = 0;
                    while (i49 < arrayList23.size()) {
                        ArrayList arrayList34 = arrayList23;
                        szc szcVar = (szc) arrayList34.get(i49);
                        rzc rzcVar4 = szcVar.set;
                        int i50 = 0;
                        while (true) {
                            if (i50 < arrayList19.size()) {
                                int i51 = i50;
                                i13 = i49;
                                arrayList7 = arrayList34;
                                if (((o24) arrayList19.get(i50)).b.id == rzcVar4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    cw6Var = cw6Var2;
                                    break;
                                }
                                i50 = i51 + 1;
                                i49 = i13;
                                arrayList34 = arrayList7;
                            } else {
                                i13 = i49;
                                arrayList7 = arrayList34;
                                if (szcVar instanceof xzc) {
                                    hashSet2 = hashSet;
                                    cw6Var = cw6Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    rzcVar = rzcVar4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    dpd n0 = cw6Var.n0(cw6.c0(szcVar.set), Integer.valueOf(szcVar.set.hash), true, false, null);
                                    if (n0 != null) {
                                        arrayList9 = n0.documents;
                                        z5 = z77.i4(n0);
                                        a7cVar = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !z77.P4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !rzcVar.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.y0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.y0);
                                            this.y0++;
                                            arrayList14.add(Long.valueOf((rzcVar.id * 13) + 9211));
                                            o24 o24Var3 = new o24();
                                            o24Var3.d = a7cVar;
                                            o24Var3.f = arrayList31.contains(Long.valueOf(rzcVar.id));
                                            o24Var3.g = true;
                                            if (i21 == 4) {
                                                o24Var3.e = false;
                                            } else {
                                                o24Var3.e = !z5;
                                            }
                                            o24Var3.b = rzcVar;
                                            o24Var3.c = h(arrayList9, hashSet2);
                                            arrayList8.size();
                                            o24Var3.h = this.E0.contains(Long.valueOf(o24Var3.b.id));
                                            if (o24Var3.c.size() <= 24 || o24Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.y0 = o24Var3.c.size() + this.y0;
                                                for (int i52 = 0; i52 < o24Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) o24Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.y0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) o24Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((o24Var3.c.size() - 23) * 169) + ((rzcVar.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.y0 - 1, arrayList8.size());
                                            }
                                            if (o24Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
                                                sparseIntArray3 = sparseIntArray5;
                                                sparseIntArray6 = sparseIntArray13;
                                            } else {
                                                sparseIntArray6 = sparseIntArray13;
                                                sparseIntArray6.put(this.y0, arrayList8.size());
                                                this.y0++;
                                                sparseIntArray3 = sparseIntArray5;
                                                arrayList14.add(Long.valueOf((rzcVar.id * 13) + 3321));
                                            }
                                            arrayList10 = arrayList8;
                                            arrayList10.add(o24Var3);
                                        }
                                    } else {
                                        a7cVar = cw6.c0(szcVar.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    cw6Var = cw6Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    rzcVar = rzcVar4;
                                    if (szcVar instanceof uzc) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((uzc) szcVar).documents;
                                        z5 = z77.h4(szcVar);
                                        arrayList9 = arrayList35;
                                        a7cVar = null;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    } else {
                                        arrayList9 = null;
                                        a7cVar = null;
                                        z5 = false;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                }
                            }
                        }
                        sparseIntArray6 = sparseIntArray13;
                        sparseIntArray14 = sparseIntArray4;
                        cw6Var2 = cw6Var;
                        sparseIntArray13 = sparseIntArray6;
                        sparseIntArray11 = sparseIntArray3;
                        arrayList23 = arrayList7;
                        i11 = 14;
                        hashSet = hashSet2;
                        arrayList19 = arrayList10;
                        i49 = i13 + 1;
                    }
                }
                arrayList6 = arrayList19;
            }
            if (i21 != i11 && i21 != 8 && i21 != 13) {
                this.h0.p(arrayList6);
            }
            n4aVar = this.l0;
            if (z9) {
                n4aVar.setItemAnimator(null);
            } else {
                n4aVar.setItemAnimator(this.i1);
            }
            p4a p4aVar = this.t0;
            if (z3) {
                i12 = 0;
                p4aVar.f();
            } else {
                i12 = 0;
                f48.a(new p52(this, arrayList15, (byte) 5), false).c(p4aVar);
            }
            if (n4aVar.N1) {
                n4aVar.B0(i12);
                return;
            }
            return;
        }
        sparseIntArray2 = sparseIntArray9;
        this.a = -1;
        z4 = this.R0;
        if (i21 != 5) {
        }
        arrayList2 = arrayList;
        i = z4 ? 1 : 0;
        if (i != 0) {
        }
        pwbVar = cw6.e0(i20).R1;
        if (pwbVar != null) {
            i2 = 0;
            while (i2 < pwbVar.document_id.size()) {
            }
            while (i3 < arrayList16.size()) {
            }
        }
        if (this.S0) {
        }
        i4 = 2;
        if (i21 != 9) {
        }
        HashSet hashSet32 = new HashSet();
        hashSet32.addAll(pwbVar2.document_id);
        hashSet = hashSet32;
        if (this.V0 == null) {
        }
        arrayList22.clear();
        long j22 = 13334;
        if (i21 != 0) {
        }
        c0b D2 = l0b.v(i20, false).D(getDialogId(), true);
        D2.a();
        arrayList5 = new ArrayList();
        ArrayList arrayList302 = D2.l;
        size = arrayList302.size();
        i9 = 0;
        while (i9 < size) {
        }
        j = 322;
        if (arrayList5.isEmpty()) {
        }
        i10 = 13;
        if (i21 == i10) {
        }
        ArrayList arrayList312 = this.F0;
        if (i21 != 8) {
            i15 = 0;
            while (i15 < arrayList2.size()) {
            }
        }
        SparseIntArray sparseIntArray142 = sparseIntArray;
        SparseIntArray sparseIntArray152 = sparseIntArray2;
        if (this.U) {
        }
        arrayList6 = arrayList19;
        i11 = 14;
        if (i21 != i11) {
            this.h0.p(arrayList6);
        }
        n4aVar = this.l0;
        if (z9) {
        }
        p4a p4aVar2 = this.t0;
        if (z3) {
        }
        if (n4aVar.N1) {
        }
    }

    public final void B() {
        h4a h4aVar = this.j0;
        if (h4aVar == null) {
            return;
        }
        if (this.D1) {
            h4aVar.clearAnimation();
            h4aVar.setVisibility(0);
            h4aVar.animate().translationY(0.0f).start();
            return;
        }
        n4a n4aVar = this.l0;
        if (n4aVar.getChildCount() <= 0) {
            h4aVar.setTranslationY(-pm.M(52.0f));
            return;
        }
        View childAt = n4aVar.getChildAt(0);
        if (RecyclerView.U(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            h4aVar.setTranslationY(-pm.M(52.0f));
        } else {
            h4aVar.setVisibility(0);
            h4aVar.setTranslationY(childAt.getY());
        }
    }

    public final void D(float f) {
        View view = this.q0;
        if (view != null) {
            float interpolation = t43.g.getInterpolation(o3i.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (l() ? -1 : 1));
        }
        b72 b72Var = this.r0;
        if (b72Var != null) {
            float a = o3i.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            b72Var.setAlpha(a);
            b72Var.setScaleX(a);
            b72Var.setScaleY(a * (l() ? -1 : 1));
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = o3i.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = o3i.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = o3i.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = o3i.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        t43 t43Var = t43.h;
        float interpolation2 = t43Var.getInterpolation(a2);
        float interpolation3 = t43Var.getInterpolation(a3);
        this.f0.setAlpha(a5);
        this.j0.setAlpha(a5);
        int i = 0;
        for (int i2 = 0; i2 < this.h0.b.getChildCount(); i2++) {
            this.h0.b.getChildAt(i2).setAlpha(a5);
        }
        if (this.s1 != null) {
            invalidate();
        }
        float f5 = 1.0f - a5;
        k4a k4aVar = this.e0;
        k4aVar.setTranslationY(pm.M(-5.0f) * f5);
        if (b72Var != null) {
            b72Var.setTranslationY(pm.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        k4aVar.invalidateOutline();
        if (b72Var != null) {
            b72Var.setAlpha(a5);
        }
        i4a i4aVar = this.i0;
        i4aVar.setAlpha(a5);
        i4aVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = i4aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(k4aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(k4aVar.getHeight(), 2.0d) + Math.pow(k4aVar.getWidth() - pivotX, 2.0d)));
        for (int i3 = 0; i3 < this.h0.b.getChildCount(); i3++) {
            View childAt = this.h0.b.getChildAt(i3);
            if (f == 0.0f) {
                childAt.setLayerType(2, null);
            } else if (f == 1.0f) {
                childAt.setLayerType(0, null);
            }
            float width = ((childAt.getWidth() / 2.0f) + childAt.getLeft()) - pivotX;
            float height = (childAt.getHeight() / 2.0f) + childAt.getTop();
            if (l()) {
                height = getMeasuredHeight() - height;
            }
            float s = pm.s(a4, (float) Math.sqrt(c50.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            n4a n4aVar = this.l0;
            if (i >= n4aVar.getChildCount()) {
                this.o0.invalidate();
                n4aVar.invalidate();
                return;
            }
            View childAt2 = n4aVar.getChildAt(i);
            if (childAt2 instanceof z4a) {
                z4a z4aVar = (z4a) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (l()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = pm.s(a4, (float) Math.sqrt(c50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                z4aVar.setAnimatedScale(s2);
            }
            i++;
        }
    }

    public boolean E(nxc nxcVar) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.T1 - this.S1) * 30);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.z0;
        s3a s3aVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                pm.r(s3aVar);
                pm.h3(s3aVar);
                return;
            }
            return;
        }
        if (i == ws7.C0) {
            pm.r(s3aVar);
            pm.h3(s3aVar);
            return;
        }
        if (i == ws7.E1) {
            pm.r(s3aVar);
            pm.h3(s3aVar);
            return;
        }
        if (i == ws7.D0) {
            pm.r(s3aVar);
            pm.h3(s3aVar);
            return;
        }
        if (i != ws7.r4) {
            if (i == ws7.M3 && ((Long) objArr[0]).longValue() == zhf.h(this.c0).e()) {
                pm.r(s3aVar);
                pm.h3(s3aVar);
                return;
            }
            return;
        }
        un0 un0Var = new un0((byte) 12);
        n4a n4aVar = this.l0;
        pm.e0(n4aVar, un0Var);
        if (n4aVar != null) {
            n4aVar.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        cn cnVar = this.s1;
        if (cnVar != null && (num = this.c1) != null) {
            Rect bounds = cnVar.getBounds();
            View view = this.u1;
            float scaleY = view == null ? 1.0f : view.getScaleY();
            int alpha = this.s1.getAlpha();
            View view2 = this.u1;
            if (view2 == null) {
                bounds.height();
            } else {
                view2.getHeight();
            }
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.s1.w = (int) (Math.pow(this.e0.getAlpha(), 0.25d) * alpha * this.q1);
            if (this.t1 == null) {
                this.t1 = new Rect();
            }
            float f = (scaleY <= 1.0f || scaleY >= 1.5f) ? 0 : 2;
            View view3 = this.u1;
            float intValue = num.intValue() + f;
            float centerY = (scaleY - 1.0f) * (bounds.centerY() - (view3 == null ? 0.0f : view3.getPivotY()));
            boolean l = l();
            byte b = this.h1;
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + (!l ? pm.M(b) : getMeasuredHeight() - (pm.M(b) / 2.0f));
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.t1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            cn cnVar2 = this.s1;
            Rect rect = this.t1;
            int i = rect.left;
            Rect rect2 = this.t1;
            cnVar2.setBounds(i, rect.top, (int) ((rect.width() / scaleY) + i), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.t1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.s1.draw(canvas);
            cn cnVar3 = this.s1;
            cnVar3.w = alpha;
            cnVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        z4a z4aVar = this.w1;
        if (z4aVar == null || this.x1 == null || z4aVar.H == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.w1.H.setAlpha((int) (this.v1 * 255.0f));
        this.w1.H.setBounds(this.x1);
        this.w1.H.setColorFilter(new PorterDuffColorFilter(en2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
        this.w1.H.draw(canvas);
        canvas.restore();
    }

    public final long e() {
        return Math.max(300L, Math.min(45, this.T1 - this.S1) * 25) + d() + 16;
    }

    public final void f() {
        boolean canScrollVertically = (this.K1 ? this.m0 : this.l0).canScrollVertically(1);
        if (canScrollVertically != this.A1) {
            this.A1 = canScrollVertically;
            qp8.t(this.s0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i, View view) {
        boolean z;
        int i2;
        int i3;
        Integer num;
        int i4;
        int i5;
        boolean z2;
        int i6 = this.C0.get(i);
        byte b = 1;
        Integer num2 = null;
        if (i6 >= 0) {
            ArrayList arrayList = this.Q0;
            if (i6 < arrayList.size()) {
                o24 o24Var = (o24) arrayList.get(i6);
                if (o24Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.B0.get(i6);
                this.E0.add(Long.valueOf(o24Var.b.id));
                boolean z4 = o24Var.h;
                ArrayList arrayList2 = o24Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = o24Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                o24Var.h = true;
                i5 = o24Var.c.size();
                z2 = z3;
                if (i5 > i3) {
                    num = Integer.valueOf(i4 + 1 + i3);
                    num2 = Integer.valueOf(i5 - i3);
                }
                A(false, true, true);
                if (num != null || num2 == null) {
                }
                this.R1 = view;
                this.S1 = num.intValue();
                this.T1 = num2.intValue() + num.intValue();
                this.U1 = SystemClock.elapsedRealtime();
                if (z2) {
                    post(new k24(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
                    return;
                }
                return;
            }
        }
        if (i6 != -1 || (z = this.G0)) {
            return;
        }
        int i7 = (this.a != -1 ? 1 : 0) + (this.w != -1 ? 1 : 0);
        boolean z5 = this.R0;
        int i8 = i7 + (z5 ? 1 : 0);
        ArrayList arrayList3 = this.H0;
        int size = z ? arrayList3.size() : Math.min(38 - (z5 ? 1 : 0), arrayList3.size());
        int size2 = arrayList3.size();
        this.G0 = true;
        i2 = 40;
        i3 = size;
        num = null;
        i4 = i8;
        i5 = size2;
        z2 = false;
        if (i5 > i3) {
        }
        A(false, true, true);
        if (num != null) {
        }
    }

    public y2b getCollectionParticles() {
        y2b y2bVar = this.V1;
        if (y2bVar != null) {
            return y2bVar;
        }
        y2b y2bVar2 = new y2b(1, 8);
        this.V1 = y2bVar2;
        return y2bVar2;
    }

    public long getDialogId() {
        return zhf.h(this.c0).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void j() {
        int i = this.d0;
        if (i != 2) {
            String k = c50.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = gg7.g1().getInt(k, 0);
            if (i2 <= 3) {
                gg7.g1().edit().putInt(k, i2 + 1).apply();
            }
        }
    }

    public final boolean l() {
        int i = this.d0;
        return i == 5 || i == 10 || i == 12 || i == 15;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0024, code lost:
    
        if (r14.O.contains(java.lang.Long.valueOf(r16.documentId)) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, pn pnVar) {
        j();
        if (pnVar != null) {
            byte b = 12;
            int i = this.d0;
            if (i == 0 || i == 12 || i == 9 || i == 10) {
            }
            swb swbVar = new swb();
            swbVar.document_id = pnVar.getDocumentId();
            TLRPC.Document document = pnVar.document;
            int i2 = this.c0;
            if (document == null) {
                document = en.e(i2, pnVar.documentId);
            }
            if (!(view instanceof z4a)) {
                n(view, Long.valueOf(pnVar.documentId), document, null, null);
                return;
            }
            final z4a z4aVar = (z4a) view;
            if (z4aVar.s == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                cw6.e0(i2).G1(swbVar);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                n(view, Long.valueOf(pnVar.documentId), document, z4aVar.s, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!E(z4aVar.s)) {
                n(view, Long.valueOf(pnVar.documentId), document2, z4aVar.s, null);
                return;
            }
            final li7 li7Var = new li7(this, view, pnVar, document2, z4aVar, (byte) 20);
            if (this.z1 != null || this.s1 == null) {
                li7Var.run();
                return;
            }
            z4aVar.b = true;
            final Rect rect = new Rect();
            k4a k4aVar = this.e0;
            int left = k4aVar.getLeft();
            n4a n4aVar = this.l0;
            rect.set(z4aVar.getLeft() + n4aVar.getLeft() + left, z4aVar.getTop() + n4aVar.getTop() + k4aVar.getTop(), z4aVar.getRight() + n4aVar.getLeft() + k4aVar.getLeft(), z4aVar.getBottom() + n4aVar.getTop() + k4aVar.getTop());
            Drawable drawable = z4aVar.H;
            final en m = drawable instanceof en ? en.m(i2, ((en) drawable).h(), null, 7) : null;
            this.w1 = z4aVar;
            Rect rect2 = new Rect();
            this.x1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.z1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: u3a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    cn cnVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float f = vp1.f(floatValue, floatValue, floatValue, 1.0f);
                    q5a q5aVar = q5a.this;
                    q5aVar.q1 = f;
                    q5aVar.v1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    pm.a2(rect, q5aVar.t1, floatValue, q5aVar.x1);
                    float scaleX = z4aVar.getScaleX() * Math.max(1.0f, q5aVar.y1.getInterpolation(o3i.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    q5aVar.x1.set((int) loa.x(q5aVar.x1.width(), 2.0f, scaleX, r0.centerX()), (int) loa.x(q5aVar.x1.height(), 2.0f, scaleX, q5aVar.x1.centerY()), (int) c50.B(q5aVar.x1.width(), 2.0f, scaleX, q5aVar.x1.centerX()), (int) c50.B(q5aVar.x1.height(), 2.0f, scaleX, q5aVar.x1.centerY()));
                    q5aVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        li7Var.run();
                        if (m == null || (cnVar = q5aVar.s1) == null) {
                            return;
                        }
                        cnVar.f();
                    }
                }
            });
            this.z1.addListener(new k8(this, zArr, li7Var, b));
            this.z1.setInterpolator(t43.h);
            this.z1.setDuration(260L);
            this.z1.start();
            return;
        }
        n(view, null, null, null, null);
    }

    public abstract void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num);

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        ws7.f(i).b(this, ws7.C0);
        ws7.f(i).b(this, ws7.z0);
        ws7.f(i).b(this, ws7.E1);
        ws7.f(i).b(this, ws7.D0);
        ws7.e().b(this, ws7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            ws7.f(i).b(this, ws7.M3);
        }
        cn cnVar = this.s1;
        if (cnVar != null) {
            cnVar.n = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.M = false;
        int i = this.c0;
        ws7.f(i).n(this, ws7.C0);
        ws7.f(i).n(this, ws7.z0);
        ws7.f(i).n(this, ws7.E1);
        ws7.f(i).n(this, ws7.D0);
        ws7.e().n(this, ws7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            ws7.f(i).n(this, ws7.M3);
        }
        cn cnVar = this.s1;
        if (cnVar != null) {
            cnVar.n = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.d0 == 6) {
            this.v0.x1((getMeasuredWidth() / pm.M(42.0f)) * 5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.U0;
        int i3 = this.d0;
        if (z && i3 != 3 && i3 != 4) {
            float M = pm.M(324.0f);
            Point point = pm.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(M, point.x * 0.95f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.min(pm.M(330.0f), point.y * 0.75f), TLObject.FLAG_31));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (pm.q.y * 0.35f), TLObject.FLAG_31));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(g5a g5aVar) {
        Integer num = this.d2;
        if (num != null) {
        }
        this.Y1 = g5aVar;
        boolean z = this.U0;
        n4a n4aVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < n4aVar.getChildCount(); i++) {
                View childAt = n4aVar.getChildAt(i);
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
            }
            return;
        }
        ValueAnimator valueAnimator = this.Z1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z1 = null;
        }
        ValueAnimator valueAnimator2 = this.a2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.a2 = null;
        }
        int i2 = this.d0;
        if (i2 == 3 || i2 == 4 || i2 == 6) {
            f();
            D(1.0f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Z1 = ofFloat;
        ofFloat.addUpdateListener(new r3a(this, null == true ? 1 : 0));
        this.Z1.addListener(new bt8((Object) this, (byte) 20));
        s3a s3aVar = new s3a(this, null == true ? 1 : 0);
        cm5.f = true;
        cm5.e = true;
        cm5.g = false;
        if (cm5.d) {
            cm5.d = false;
        }
        cm5.c = s3aVar;
        ws7.e().k(ws7.l1, 512);
        this.b2.d();
        this.Z1.setDuration(800L);
        n4aVar.setLayerType(2, null);
        this.j0.setLayerType(2, null);
        this.i0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        b72 b72Var = this.r0;
        if (b72Var != null) {
            b72Var.setLayerType(2, null);
        }
        View view = this.q0;
        if (view != null) {
            view.setLayerType(2, null);
        }
        this.h0.m(true);
        D(0.0f);
    }

    public boolean s() {
        return false;
    }

    public void setAnimationsEnabled(boolean z) {
        this.T = z;
    }

    public void setBackgroundDelegate(q4a q4aVar) {
        this.b0 = q4aVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        i91 i91Var = this.f0;
        if (z) {
            i91Var.setVisibility(0);
        } else {
            i91Var.setVisibility(8);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.a0 == z) {
            return;
        }
        this.a0 = z;
        if (z) {
            return;
        }
        pm.e0(this.l0, new un0((byte) 26));
        int i = 0;
        while (true) {
            int childCount = this.h0.b.getChildCount();
            x04 x04Var = this.h0;
            if (i >= childCount) {
                x04Var.b.invalidate();
                return;
            }
            View childAt = x04Var.b.getChildAt(i);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            i++;
        }
    }

    public void setExpireDateHint(int i) {
        if (i <= 0) {
            return;
        }
        this.S0 = true;
        this.T0 = Integer.valueOf(i);
        A(true, false, true);
    }

    public void setForUser(boolean z) {
        this.V = z;
        A(false, false, true);
    }

    public void setForumIconDrawable(Drawable drawable) {
        this.R = drawable;
        z4a z4aVar = this.S;
        if (z4aVar != null) {
            z4aVar.f.e0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(o5a o5aVar) {
        this.L = o5aVar;
    }

    public void setRecentReactions(List<p99> list) {
        this.V0 = list;
        A(false, true, true);
    }

    public void setSaveState(int i) {
        this.d2 = Integer.valueOf(i);
    }

    public void setSelected(Long l) {
        HashSet hashSet = this.O;
        hashSet.clear();
        hashSet.add(l);
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            for (int i = 0; i < n4aVar.getChildCount(); i++) {
                if (n4aVar.getChildAt(i) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i);
                    pn pnVar = z4aVar.e;
                    if (pnVar != null) {
                        z4aVar.d(hashSet.contains(Long.valueOf(pnVar.getDocumentId())), true);
                    } else {
                        z4aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            n4aVar.invalidate();
        }
    }

    public void setSelectedReaction(p99 p99Var) {
        this.N.clear();
        this.N.add(p99Var);
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            for (int i = 0; i < n4aVar.getChildCount(); i++) {
                if (n4aVar.getChildAt(i) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i);
                    z4aVar.d(this.N.contains(z4aVar.x), true);
                }
            }
            n4aVar.invalidate();
        }
        d4a d4aVar = this.m0;
        if (d4aVar != null) {
            for (int i2 = 0; i2 < d4aVar.getChildCount(); i2++) {
                if (d4aVar.getChildAt(i2) instanceof z4a) {
                    z4a z4aVar2 = (z4a) d4aVar.getChildAt(i2);
                    z4aVar2.d(this.N.contains(z4aVar2.x), true);
                }
            }
            d4aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(p99.c(str));
        }
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            for (int i2 = 0; i2 < n4aVar.getChildCount(); i2++) {
                if (n4aVar.getChildAt(i2) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i2);
                    z4aVar.d(this.N.contains(z4aVar.x), true);
                }
            }
            n4aVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        e4a e4aVar = this.v0;
        View m = e4aVar.m(i);
        int K0 = e4aVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && oia.c()) {
            iy3 iy3Var = new iy3((byte) 4, this.l0.getContext(), this);
            iy3Var.a = i;
            iy3Var.p = i2;
            e4aVar.v0(iy3Var);
            return;
        }
        int i3 = e4aVar.K0() < i ? 0 : 1;
        vz6 vz6Var = this.w0;
        vz6Var.b = i3;
        vz6Var.d(i, i2, false, false);
    }

    public final void u(String str, boolean z, boolean z2) {
        s3a s3aVar = this.N1;
        if (s3aVar != null) {
            pm.r(s3aVar);
            this.N1 = null;
        }
        d27 d27Var = this.O1;
        if (d27Var != null) {
            pm.r(d27Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        a5a a5aVar = this.u0;
        h4a h4aVar = this.j0;
        byte b = 1;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (h4aVar != null) {
                h4aVar.d(true);
                h4aVar.c(false);
            }
            a5aVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (h4aVar != null) {
                h4aVar.f.b(2);
            }
            if (!z3) {
                ArrayList arrayList = this.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = this.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                a5aVar.E(false);
            } else if (!str.equals(this.E1)) {
                s3a s3aVar2 = new s3a(this, b);
                this.N1 = s3aVar2;
                pm.i3(s3aVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = pm.H0();
            if (!Arrays.equals(H0, f2)) {
                cw6.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            d27 d27Var2 = new d27(this, str, z, z4, H0, (byte) 4);
            this.O1 = d27Var2;
            pm.i3(d27Var2, z2 ? 425L : 0L);
            if (h4aVar != null) {
                h4aVar.f.b(2);
                h4aVar.c(z);
            }
        }
        B();
    }

    @Override // tue
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = ave.u0(ave.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(en2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            en enVar = this.a1;
            if (enVar != null) {
                enVar.setColorFilter(porterDuffColorFilter);
            }
            n4a n4aVar = this.l0;
            if (n4aVar != null) {
                n4aVar.invalidate();
            }
            d4a d4aVar = this.m0;
            if (d4aVar != null) {
                d4aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void v(float f) {
        ValueAnimator valueAnimator = this.m1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x0.getAlpha(), f * 0.25f);
        this.m1 = ofFloat;
        ofFloat.addUpdateListener(new r3a(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(t43.f);
        this.m1.start();
    }

    public final void w(Long l, boolean z) {
        boolean z2;
        HashSet hashSet = this.O;
        if (hashSet.contains(l)) {
            hashSet.remove(l);
            z2 = false;
        } else {
            hashSet.add(l);
            z2 = true;
        }
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            for (int i = 0; i < n4aVar.getChildCount(); i++) {
                if (n4aVar.getChildAt(i) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i);
                    pn pnVar = z4aVar.e;
                    if (pnVar == null || pnVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = z4aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            z4aVar.e(z2, z);
                        }
                    } else {
                        z4aVar.e(z2, z);
                    }
                }
            }
            n4aVar.invalidate();
        }
    }

    public final void x(cn cnVar, View view) {
        Integer num;
        this.r1 = (cnVar == null || (num = cnVar.J) == null) ? 0 : num.intValue();
        this.s1 = cnVar;
        this.u1 = view;
        if (this.M && cnVar != null) {
            cnVar.n = this;
        }
        invalidate();
    }

    public final void y(boolean z, boolean z2) {
        if (this.K1 == z) {
            return;
        }
        this.K1 = z;
        n4a n4aVar = this.l0;
        byte b = 0;
        n4aVar.setVisibility(0);
        d4a d4aVar = this.m0;
        d4aVar.setVisibility(0);
        ValueAnimator valueAnimator = this.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.M1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.M1 = null;
        }
        byte b2 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.J1 = ofFloat;
        ofFloat.addUpdateListener(new v3a(this, z, b));
        this.J1.addListener(new j4a(this, z, b));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(t43.h);
        this.J1.start();
        qp8.u(((View) n4aVar.getParent()).animate().translationY((this.K1 && z2) ? -pm.M(36.0f) : 0.0f).setUpdateListener(new r3a(this, b2)), t43.f, 160L);
        if (this.K1 && z2) {
            d4aVar.setPadding(pm.M(5.0f), pm.M(54.0f), pm.M(5.0f), pm.M(38.0f));
        } else {
            d4aVar.setPadding(pm.M(5.0f), pm.M(54.0f), pm.M(5.0f), pm.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        n4a n4aVar = this.l0;
        if (n4aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < n4aVar.getChildCount(); i2++) {
                if (n4aVar.getChildAt(i2) instanceof z4a) {
                    z4a z4aVar = (z4a) n4aVar.getChildAt(i2);
                    pn pnVar = z4aVar.e;
                    if (pnVar == null || pnVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = z4aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            z4aVar.f();
                        }
                    } else {
                        z4aVar.f();
                    }
                    z = true;
                }
            }
            n4aVar.invalidate();
            if (z) {
                return;
            }
            while (true) {
                ArrayList arrayList = this.z0;
                if (i >= arrayList.size()) {
                    return;
                }
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (longValue == (l.longValue() * 13) + 62425 || longValue == (l.longValue() * 13) + 3212) {
                    break;
                } else {
                    i++;
                }
            }
            p4a p4aVar = this.t0;
            if (p4aVar != null) {
                p4aVar.g(i);
            }
        }
    }

    public void k() {
    }

    public void o() {
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(p5a p5aVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void p(z4a z4aVar, p99 p99Var) {
    }

    public void setSelectedReactions(HashSet<p99> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((p99) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((p99) arrayList.get(i)).g));
            }
        }
    }

    public q5a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, wue wueVar, int i2) {
        this(eVar, context, z, num, i, z2, wueVar, i2, ave.u0(ave.p6, wueVar));
    }

    public q5a(e eVar, Context context, boolean z, Integer num, int i, wue wueVar) {
        this(eVar, context, z, num, i, true, wueVar, 16);
    }
}
