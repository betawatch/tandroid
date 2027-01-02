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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class d1a extends FrameLayout implements fq7, xue {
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
    public i0a K;
    public final ArrayList K0;
    public boolean K1;
    public b1a L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public iz9 N1;
    public final HashSet O;
    public final ArrayList O0;
    public vz6 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public n0a S;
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
    public zxa V1;
    public final ArrayList W;
    public n0a W0;
    public final iz9 W1;
    public boolean X0;
    public final iz9 X1;
    public float Y0;
    public t0a Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public en a1;
    public ValueAnimator a2;
    public int b;
    public e0a b0;
    public vz9 b1;
    public final ep b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final ave d1;
    public Integer d2;
    public int e;
    public final zz9 e0;
    public float e1;
    public int f;
    public final c91 f0;
    public float f1;
    public final hz3[] g0;
    public final e g1;
    public int h;
    public hz3 h0;
    public final byte h1;
    public final xz9 i0;
    public final d0a i1;
    public final wz9 j0;
    public int j1;
    public final eg8 k0;
    public boolean k1;
    public final c0a l0;
    public boolean l1;
    public final tz9 m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final sz9 o0;
    public PorterDuffColorFilter o1;
    public final vf0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final m62 r0;
    public int r1;
    public int s;
    public final View s0;
    public cn s1;
    public final xc t0;
    public Rect t1;
    public final o0a u0;
    public View u1;
    public final uz9 v0;
    public float v1;
    public int w;
    public final ox6 w0;
    public n0a w1;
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
    public d1a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ave aveVar, int i2, int i3) {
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
        this.c0 = yhf.w0;
        this.g0 = new hz3[2];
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
        this.W1 = new iz9(this, (byte) 3);
        this.X1 = new iz9(this, (byte) 4);
        this.b2 = new ep((int[]) null);
        this.c2 = new Paint();
        this.d1 = aveVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = rd7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == eve.u0(eve.p6, aveVar);
        paint.setColor(eve.u0(eve.c6, aveVar));
        paint2.setColor(im2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(s3i.b(num.intValue(), pm.M(26.0f), pm.M(292.0f)));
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
            fwe.x(this, mutate, eve.A8, aveVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, f2i.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / pm.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        c91 c91Var = new c91((Object) this, context, (Object) aveVar, (byte) 17);
        this.f0 = c91Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        zz9 zz9Var = new zz9(this, context, z7, z7, aveVar, num5);
        Integer num6 = num5;
        ave aveVar2 = aveVar;
        this.e0 = zz9Var;
        if (!z7) {
            zz9Var.setOutlineProvider(new a0a(this, num6));
            zz9Var.setClipToOutline(true);
            if (z7) {
                zz9Var.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            zz9Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        }
        zz9Var.addView(c91Var, f2i.c(-1.0f, -1));
        addView(zz9Var, f2i.d(-1, -1.0f, jq7.D1, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            m62 m62Var = new m62(context, (byte) 25);
            this.r0 = m62Var;
            Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
            fwe.x(this, drawable, eve.A8, aveVar2, PorterDuff.Mode.MULTIPLY);
            m62Var.setBackground(drawable);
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
            addView(m62Var, f2i.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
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
            ave aveVar3 = aveVar2;
            int i11 = i6;
            b0a b0aVar = new b0a(this, context, aveVar3, z4, z5, i11, z8 ? new iy9((Object) this, (Object) eVar, (byte) 1) : null, i7, i);
            ez3 ez3Var = b0aVar.y;
            if (ez3Var != null) {
                ez3Var.setOnLongClickListener(new lu(this, (byte) 16));
            }
            b0aVar.a0 = false;
            if (i11 == 4) {
                b0aVar.setAnimatedEmojiCacheType(13);
            } else {
                b0aVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            b0aVar.R = num8 == null;
            b0aVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(b0aVar, f2i.c(36.0f, -1));
            }
            this.g0[i10] = b0aVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            aveVar2 = aveVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        ave aveVar4 = aveVar2;
        int i12 = i6;
        int i13 = i5;
        hz3[] hz3VarArr = this.g0;
        this.h0 = hz3VarArr[0];
        hz3VarArr[1].setVisibility(8);
        xz9 xz9Var = new xz9(context, num9, (byte) 1);
        this.i0 = xz9Var;
        fwe.h(eve.X6, aveVar4, xz9Var);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(xz9Var, f2i.d(-1, 1.0f / pm.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        pm.Y3(xz9Var, true, f, true, false);
        c0a c0aVar = new c0a(this, context, i12);
        this.l0 = c0aVar;
        d0a d0aVar = new d0a();
        this.i1 = d0aVar;
        d0aVar.c = (short) 220;
        d0aVar.e = (short) 260;
        d0aVar.f = (short) 160;
        d0aVar.g = (short) 160;
        d0aVar.m = false;
        q33 q33Var = q33.h;
        d0aVar.i = q33Var;
        d0aVar.C = false;
        c0aVar.setItemAnimator(d0aVar);
        float f5 = f;
        c0aVar.setPadding(pm.M(5.0f), pm.M(2.0f), pm.M(5.0f), pm.M(38.0f));
        xc xcVar = new xc(this, (byte) 23);
        this.t0 = xcVar;
        c0aVar.setAdapter(xcVar);
        uz9 uz9Var = new uz9(this, (byte) 1);
        this.v0 = uz9Var;
        c0aVar.setLayoutManager(uz9Var);
        uz9Var.O = new rz9(this, (byte) 0);
        eg8 eg8Var = new eg8(context, (byte) 10);
        this.k0 = eg8Var;
        sz9 sz9Var = new sz9(this, context);
        this.o0 = sz9Var;
        sz9Var.addView(c0aVar, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        eg8Var.addView(sz9Var, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        tz9 tz9Var = new tz9(this, context);
        this.m0 = tz9Var;
        if (tz9Var.getItemAnimator() != null) {
            num2 = num9;
            tz9Var.getItemAnimator().n(180L);
            tz9Var.getItemAnimator().i = q33Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(md6.M0(2131747748, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(md6.M0(2131747749, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(md6.M0(2131747710, null));
        } else if (i12 == i13) {
            textView.setText(md6.M0(2131747750, null));
        } else {
            textView.setText(md6.M0(2131747739, null));
        }
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, eve.xf, aveVar4);
        vf0 vf0Var = new vf0(context);
        this.p0 = vf0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(vf0Var, f2i.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, f2i.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        eg8Var.addView(frameLayout, f2i.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        tz9Var.setPadding(pm.M(5.0f), pm.M(54.0f), pm.M(5.0f), pm.M(38.0f));
        o0a o0aVar = new o0a(this);
        this.u0 = o0aVar;
        tz9Var.setAdapter(o0aVar);
        uz9 uz9Var2 = new uz9(this, (byte) 0);
        tz9Var.setLayoutManager(uz9Var2);
        uz9Var2.O = new rz9(this, (byte) 1);
        tz9Var.setVisibility(8);
        eg8Var.addView(tz9Var, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(eg8Var, f2i.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / pm.p) + 36.0f, 0.0f, 0.0f));
        ox6 ox6Var = new ox6(c0aVar, uz9Var);
        this.w0 = ox6Var;
        ox6Var.d = new uw3(this, (byte) 4);
        ox6Var.i = new jz9(this);
        hm6 hm6Var = new hm6(this, i12, context, aveVar4, num);
        c0aVar.a1 = hm6Var;
        bw4 bw4Var = (bw4) c0aVar.O1.b;
        bw4Var.t = true;
        bw4Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        tz9Var.a1 = hm6Var;
        bw4 bw4Var2 = (bw4) tz9Var.O1.b;
        bw4Var2.t = true;
        bw4Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        nv9 nv9Var = new nv9(this, i12, (byte) 1);
        c0aVar.setOnItemClickListener(nv9Var);
        tz9Var.setOnItemClickListener(nv9Var);
        wz9 wz9Var = new wz9(this, context, z2);
        this.j0 = wz9Var;
        wz9Var.setTranslationY(-pm.M(52.0f));
        wz9Var.setVisibility(4);
        eg8Var.addView(wz9Var, f2i.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        xz9 xz9Var2 = new xz9(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
        int i14 = eve.A8;
        bwe K = fwe.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.k(xz9Var2, drawable2, K.a, -1, 2, K.d, aveVar, mode);
        xz9Var2.setBackground(drawable2);
        xz9Var2.setAlpha(0.0f);
        this.e0.addView(xz9Var2, f2i.d(-1, 20.0f, 55, 0.0f, (f5 / pm.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
        fwe.x(this, drawable3, i14, aveVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, f2i.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, f2i.c(-1.0f, -1));
        int i15 = this.c0;
        ut6.e0(i15);
        ut6.e0(i15).E(5);
        if (i12 == i13) {
            rd7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            ut6.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (rd7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                ut6.e0(i15).d1(5, false, false);
                rd7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            ut6.e0(i15).O(2, false);
            ut6.e0(i15).b1();
            ut6.e0(i15).o0(new f5c(), false);
        } else if (i12 == 0 || i12 == 12) {
            ut6.e0(i15).O(0, true);
            ut6.e0(i15).o0(new g5c(), false);
        } else if (i12 == 3) {
            ut6.e0(i15).y();
        } else if (i12 == 4) {
            ut6.e0(i15).Z0(false, true, false, 0);
            ut6.e0(i15).E(0);
        }
        this.Z0.k0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            bw2 bw2Var = uo5.z().p;
            if (((CountDownLatch) bw2Var.c) == null) {
                z3 = true;
                bw2Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            ek5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, vf0 vf0Var) {
        List list;
        vo5 b;
        String str;
        if (vf0Var != null) {
            ArrayList arrayList = new ArrayList(ut6.e0(i).w0[1]);
            Collections.shuffle(arrayList);
            int round = (int) Math.round(Math.random() * 10.0d);
            dsb dsbVar = null;
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                list = e2;
                if (i2 >= size) {
                    break;
                }
                if ((arrayList.get(i2) instanceof xzc) && ((xzc) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((xzc) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        dsb dsbVar2 = (dsb) arrayList2.get(i3);
                        if (dsbVar2 != null && list.contains(n57.W(dsbVar2, null, null))) {
                            int i4 = round - 1;
                            if (round <= 0) {
                                round = i4;
                                dsbVar = dsbVar2;
                                break;
                            } else {
                                round = i4;
                                dsbVar = dsbVar2;
                            }
                        }
                        i3++;
                    }
                }
                if (dsbVar != null && round <= 0) {
                    break;
                } else {
                    i2++;
                }
            }
            if (dsbVar == null || round > 0) {
                ArrayList arrayList3 = new ArrayList(ut6.e0(i).u0(5));
                Collections.shuffle(arrayList3);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    if (arrayList3.get(i5) != null && ((jpd) arrayList3.get(i5)).documents != null) {
                        ArrayList arrayList4 = new ArrayList(((jpd) arrayList3.get(i5)).documents);
                        Collections.shuffle(arrayList4);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList4.size()) {
                                break;
                            }
                            dsb dsbVar3 = (dsb) arrayList4.get(i6);
                            if (dsbVar3 != null && list.contains(n57.W(dsbVar3, null, null))) {
                                int i7 = round - 1;
                                if (round <= 0) {
                                    round = i7;
                                    dsbVar = dsbVar3;
                                    break;
                                } else {
                                    round = i7;
                                    dsbVar = dsbVar3;
                                }
                            }
                            i6++;
                        }
                    }
                    if (dsbVar != null && round <= 0) {
                        break;
                    }
                }
            }
            if (dsbVar != null) {
                aeb f = iuh.f(dsbVar.thumbs, eve.g6, 0.2f, false);
                qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
                if ("video/webm".equals(dsbVar.mime_type)) {
                    b = vo5.b(dsbVar);
                    if (f != null) {
                        f.d = 512;
                        f.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (f != null && n57.W2(dsbVar, false)) {
                        f.d = 512;
                        f.e = 512;
                    }
                    b = vo5.b(dsbVar);
                    str = "36_36";
                }
                vf0Var.setLayerNum(7);
                vf0Var.setRoundRadius(pm.M(4.0f));
                vf0Var.k(b, str, vo5.c(y, dsbVar), "36_36", f, dsbVar);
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
                e = b50.e(a.b, R.drawable.msg_filled_blocked);
                this.n1 = e;
            } else {
                e = b50.e(a.b, R.drawable.msg_settings_premium);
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
            dsb dsbVar = (dsb) arrayList.get(i);
            if (dsbVar == null || hashSet.contains(Long.valueOf(dsbVar.id))) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        return arrayList;
    }

    public static dsb i(jpd jpdVar, String str) {
        long j;
        if (jpdVar == null) {
            return null;
        }
        String c = lw3.c(str);
        int i = 0;
        while (true) {
            if (i >= jpdVar.packs.size()) {
                j = 0;
                break;
            }
            if (!jpdVar.packs.get(i).documents.isEmpty() && TextUtils.equals(lw3.c(jpdVar.packs.get(i).emoticon), c)) {
                j = jpdVar.packs.get(i).documents.get(0).longValue();
                break;
            }
            i++;
        }
        if (j == 0) {
            return null;
        }
        for (int i2 = 0; i2 < jpdVar.documents.size(); i2++) {
            dsb dsbVar = jpdVar.documents.get(i2);
            if (dsbVar.id == j) {
                return dsbVar;
            }
        }
        return null;
    }

    public static void r(int i) {
        boolean[] zArr = g2;
        if (zArr[i]) {
            return;
        }
        ut6.e0(i);
        zArr[i] = true;
        ut6.e0(i).E(5);
        ut6.e0(i).O(0, true);
        ut6.e0(i).D();
        ut6.e0(i).o0(new g5c(), false);
        ut6.e0(i).S();
        ut6.e0(i).y();
        l0b.I3.c(i, 1, new vg3(i, (byte) 1));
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
        vtb vtbVar;
        ArrayList<Long> arrayList3;
        int i2;
        int i3;
        int i4;
        vtb vtbVar2;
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
        c0a c0aVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        ut6 ut6Var;
        int i14;
        ArrayList arrayList8;
        SparseIntArray sparseIntArray4;
        uzc uzcVar;
        ArrayList<dsb> arrayList9;
        k5c k5cVar;
        boolean z5;
        ArrayList arrayList10;
        SparseIntArray sparseIntArray5;
        SparseIntArray sparseIntArray6;
        int i15;
        SparseIntArray sparseIntArray7;
        SparseIntArray sparseIntArray8;
        uzc uzcVar2;
        boolean z6;
        ArrayList arrayList11;
        int i16;
        int i17;
        int i18;
        boolean z7;
        int i19;
        jpd jpdVar;
        ArrayList<Long> arrayList12;
        boolean z8 = !this.T ? false : z2;
        int i20 = this.c0;
        ut6 e0 = ut6.e0(i20);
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
        ut6 ut6Var2 = e0;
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
                vtbVar = ut6.e0(i20).R1;
                if (vtbVar != null && (arrayList3 = vtbVar.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < vtbVar.document_id.size()) {
                        arrayList16.add(new pn(vtbVar.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        vtbVar = vtbVar;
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
                    ArrayList arrayList24 = ut6.e0(i20).n;
                    for (int i23 = 0; i23 < arrayList24.size(); i23++) {
                        arrayList20.add(((tfb) arrayList24.get(i23)).activate_animation);
                    }
                    int i24 = 0;
                    while (i24 < arrayList20.size()) {
                        arrayList14.add(Long.valueOf((((dsb) arrayList20.get(i24)).id * 13) + 62425));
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
                    String str = yhf.h(i20).i0;
                    if (str != null) {
                        jpd r0 = ut6.e0(i20).r0(str);
                        jpdVar = r0 == null ? ut6.e0(i20).p0(str) : r0;
                    } else {
                        jpdVar = null;
                    }
                    if (jpdVar != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        ArrayList<dsb> arrayList25 = jpdVar.documents;
                        if (arrayList25 != null && !arrayList25.isEmpty()) {
                            int i27 = 0;
                            while (i27 < jpdVar.documents.size()) {
                                arrayList16.add(new pn(jpdVar.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                jpdVar = jpdVar;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((pn) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.y0++;
                        }
                    }
                }
            } else if (this.U) {
                arrayList20.addAll(ut6.e0(i20).j0[0]);
                i = z4 ? 1 : 0;
                int i29 = 0;
                while (i29 < arrayList20.size()) {
                    arrayList14.add(Long.valueOf((((dsb) arrayList20.get(i29)).id * 13) + 62425));
                    this.y0++;
                    i29++;
                    arrayList = arrayList;
                }
                arrayList2 = arrayList;
            } else {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                vtb vtbVar3 = this.V ? ut6.e0(i20).P1 : ut6.e0(i20).Q1;
                if (vtbVar3 != null && (arrayList12 = vtbVar3.document_id) != null && !arrayList12.isEmpty()) {
                    x04 x04Var = new x04();
                    x04Var.f = true;
                    x04Var.g = false;
                    x04Var.h = true;
                    x04Var.e = true;
                    x04Var.b = new b0d();
                    x04Var.a = vtbVar3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(x04Var);
                    int i30 = 0;
                    while (i30 < vtbVar3.document_id.size()) {
                        arrayList16.add(new pn(vtbVar3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        vtbVar3 = vtbVar3;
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
            if ((i21 != 9 || i21 == 10) && (vtbVar2 = ut6.e0(i20).S1) != null) {
                HashSet hashSet3 = new HashSet();
                hashSet3.addAll(vtbVar2.document_id);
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
                        if (((a69) arrayList26.get(i33)).e) {
                            arrayList11.add((a69) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((a69) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((a69) arrayList17.get(i16)).hashCode() * 13) - 5632));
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
                                if (((a69) arrayList26.get(i18)).g != 0) {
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
                            } else if (yhf.h(i20).p()) {
                                int i36 = this.y0;
                                this.y0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.y0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((a69) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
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
                            arrayList14.add(Long.valueOf(((a69) arrayList11.get(i17)).c * 19));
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
                    ut6 e02 = ut6.e0(i20);
                    Long[] lArr = e02.J0;
                    ArrayList[] arrayListArr = e02.I0;
                    if (!e02.K0[0]) {
                        e02.O(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        e02.O(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    jpd o0 = ut6.e0(i20).o0((i21 == 0 || i21 == 12) ? new g5c() : new f5c(), true);
                    if (o0 != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            S = ut6.e0(i20).S();
                        } else {
                            ut6 e03 = ut6.e0(i20);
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
                        ArrayList<dsb> arrayList28 = o0.documents;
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
                                Long h = hif.h((xtb) obj);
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
                                Long h3 = hif.h((xtb) obj2);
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
                            i0a i0aVar = this.K;
                            if (i0aVar != null) {
                                TextView textView = i0aVar.a;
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
                eva D = nva.v(i20, false).D(getDialogId(), true);
                D.a();
                arrayList5 = new ArrayList();
                ArrayList arrayList30 = D.l;
                size = arrayList30.size();
                i9 = 0;
                while (i9 < size) {
                    Object obj3 = arrayList30.get(i9);
                    i9++;
                    cwc cwcVar = ((btc) obj3).gift;
                    if (cwcVar instanceof kxc) {
                        arrayList5.add((kxc) cwcVar);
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
                        kxc kxcVar = (kxc) obj4;
                        arrayList14.add(Long.valueOf((kxcVar.id * 322) + 13334));
                        this.y0++;
                        arrayList22.add(kxcVar);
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
                String[][] strArr = cy3.e;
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
                    jpd jpdVar2 = (jpd) arrayList32.get(i15);
                    if (jpdVar2 != null && (uzcVar2 = jpdVar2.set) != null) {
                        if (i21 == 5 || i21 == 7) {
                            if (uzcVar2 != null) {
                                if (uzcVar2.text_color) {
                                    z6 = true;
                                } else {
                                    ArrayList<dsb> arrayList33 = jpdVar2.documents;
                                    if (arrayList33 != null && !arrayList33.isEmpty()) {
                                        z6 = n57.P4(jpdVar2.documents.get(0));
                                    }
                                }
                            }
                            z6 = false;
                        }
                        long j4 = (i21 == 10 || i21 == 9) ? 9211L : 9211L;
                        uzc uzcVar3 = jpdVar2.set;
                        if ((uzcVar3.emojis || this.U) && !arrayList31.contains(Long.valueOf(uzcVar3.id))) {
                            sparseIntArray8 = sparseIntArray2;
                            sparseIntArray8.put(this.y0, arrayList19.size());
                            sparseIntArray7 = sparseIntArray;
                            sparseIntArray7.put(arrayList19.size(), this.y0);
                            this.y0++;
                            arrayList14.add(Long.valueOf((jpdVar2.set.id * 13) + j4));
                            x04 x04Var2 = new x04();
                            x04Var2.f = true;
                            x04Var2.g = false;
                            x04Var2.h = true;
                            if (i21 == 4) {
                                x04Var2.e = false;
                            } else {
                                x04Var2.e = !n57.i4(jpdVar2);
                            }
                            x04Var2.b = jpdVar2.set;
                            x04Var2.c = h(jpdVar2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(x04Var2);
                            this.y0 = x04Var2.c.size() + this.y0;
                            for (int i48 = 0; i48 < x04Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((dsb) x04Var2.c.get(i48)).id * 13) + 3212));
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
                        vzc vzcVar = (vzc) arrayList34.get(i49);
                        uzc uzcVar4 = vzcVar.set;
                        int i50 = 0;
                        while (true) {
                            if (i50 < arrayList19.size()) {
                                int i51 = i50;
                                i13 = i49;
                                arrayList7 = arrayList34;
                                if (((x04) arrayList19.get(i50)).b.id == uzcVar4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    ut6Var = ut6Var2;
                                    break;
                                }
                                i50 = i51 + 1;
                                i49 = i13;
                                arrayList34 = arrayList7;
                            } else {
                                i13 = i49;
                                arrayList7 = arrayList34;
                                if (vzcVar instanceof a0d) {
                                    hashSet2 = hashSet;
                                    ut6Var = ut6Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    uzcVar = uzcVar4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    jpd n0 = ut6Var.n0(ut6.c0(vzcVar.set), Integer.valueOf(vzcVar.set.hash), true, false, null);
                                    if (n0 != null) {
                                        arrayList9 = n0.documents;
                                        z5 = n57.i4(n0);
                                        k5cVar = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !n57.P4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !uzcVar.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.y0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.y0);
                                            this.y0++;
                                            arrayList14.add(Long.valueOf((uzcVar.id * 13) + 9211));
                                            x04 x04Var3 = new x04();
                                            x04Var3.d = k5cVar;
                                            x04Var3.f = arrayList31.contains(Long.valueOf(uzcVar.id));
                                            x04Var3.g = true;
                                            if (i21 == 4) {
                                                x04Var3.e = false;
                                            } else {
                                                x04Var3.e = !z5;
                                            }
                                            x04Var3.b = uzcVar;
                                            x04Var3.c = h(arrayList9, hashSet2);
                                            arrayList8.size();
                                            x04Var3.h = this.E0.contains(Long.valueOf(x04Var3.b.id));
                                            if (x04Var3.c.size() <= 24 || x04Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.y0 = x04Var3.c.size() + this.y0;
                                                for (int i52 = 0; i52 < x04Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((dsb) x04Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.y0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((dsb) x04Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((x04Var3.c.size() - 23) * 169) + ((uzcVar.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.y0 - 1, arrayList8.size());
                                            }
                                            if (x04Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
                                                sparseIntArray3 = sparseIntArray5;
                                                sparseIntArray6 = sparseIntArray13;
                                            } else {
                                                sparseIntArray6 = sparseIntArray13;
                                                sparseIntArray6.put(this.y0, arrayList8.size());
                                                this.y0++;
                                                sparseIntArray3 = sparseIntArray5;
                                                arrayList14.add(Long.valueOf((uzcVar.id * 13) + 3321));
                                            }
                                            arrayList10 = arrayList8;
                                            arrayList10.add(x04Var3);
                                        }
                                    } else {
                                        k5cVar = ut6.c0(vzcVar.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    ut6Var = ut6Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    uzcVar = uzcVar4;
                                    if (vzcVar instanceof xzc) {
                                        ArrayList<dsb> arrayList35 = ((xzc) vzcVar).documents;
                                        z5 = n57.h4(vzcVar);
                                        arrayList9 = arrayList35;
                                        k5cVar = null;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    } else {
                                        arrayList9 = null;
                                        k5cVar = null;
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
                        ut6Var2 = ut6Var;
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
            c0aVar = this.l0;
            if (z9) {
                c0aVar.setItemAnimator(null);
            } else {
                c0aVar.setItemAnimator(this.i1);
            }
            xc xcVar = this.t0;
            if (z3) {
                i12 = 0;
                xcVar.f();
            } else {
                i12 = 0;
                vp7.a(new c52(this, arrayList15, (byte) 5), false).c(xcVar);
            }
            if (c0aVar.N1) {
                c0aVar.B0(i12);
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
        vtbVar = ut6.e0(i20).R1;
        if (vtbVar != null) {
            i2 = 0;
            while (i2 < vtbVar.document_id.size()) {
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
        hashSet32.addAll(vtbVar2.document_id);
        hashSet = hashSet32;
        if (this.V0 == null) {
        }
        arrayList22.clear();
        long j22 = 13334;
        if (i21 != 0) {
        }
        eva D2 = nva.v(i20, false).D(getDialogId(), true);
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
        c0aVar = this.l0;
        if (z9) {
        }
        xc xcVar2 = this.t0;
        if (z3) {
        }
        if (c0aVar.N1) {
        }
    }

    public final void B() {
        wz9 wz9Var = this.j0;
        if (wz9Var == null) {
            return;
        }
        if (this.D1) {
            wz9Var.clearAnimation();
            wz9Var.setVisibility(0);
            wz9Var.animate().translationY(0.0f).start();
            return;
        }
        c0a c0aVar = this.l0;
        if (c0aVar.getChildCount() <= 0) {
            wz9Var.setTranslationY(-pm.M(52.0f));
            return;
        }
        View childAt = c0aVar.getChildAt(0);
        if (RecyclerView.U(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            wz9Var.setTranslationY(-pm.M(52.0f));
        } else {
            wz9Var.setVisibility(0);
            wz9Var.setTranslationY(childAt.getY());
        }
    }

    public final void D(float f) {
        View view = this.q0;
        if (view != null) {
            float interpolation = q33.g.getInterpolation(s3i.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (l() ? -1 : 1));
        }
        m62 m62Var = this.r0;
        if (m62Var != null) {
            float a = s3i.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            m62Var.setAlpha(a);
            m62Var.setScaleX(a);
            m62Var.setScaleY(a * (l() ? -1 : 1));
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = s3i.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = s3i.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = s3i.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = s3i.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        q33 q33Var = q33.h;
        float interpolation2 = q33Var.getInterpolation(a2);
        float interpolation3 = q33Var.getInterpolation(a3);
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
        zz9 zz9Var = this.e0;
        zz9Var.setTranslationY(pm.M(-5.0f) * f5);
        if (m62Var != null) {
            m62Var.setTranslationY(pm.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        zz9Var.invalidateOutline();
        if (m62Var != null) {
            m62Var.setAlpha(a5);
        }
        xz9 xz9Var = this.i0;
        xz9Var.setAlpha(a5);
        xz9Var.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = xz9Var.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(zz9Var.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(zz9Var.getHeight(), 2.0d) + Math.pow(zz9Var.getWidth() - pivotX, 2.0d)));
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
            float s = pm.s(a4, (float) Math.sqrt(b50.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            c0a c0aVar = this.l0;
            if (i >= c0aVar.getChildCount()) {
                this.o0.invalidate();
                c0aVar.invalidate();
                return;
            }
            View childAt2 = c0aVar.getChildAt(i);
            if (childAt2 instanceof n0a) {
                n0a n0aVar = (n0a) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (l()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = pm.s(a4, (float) Math.sqrt(b50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                n0aVar.setAnimatedScale(s2);
            }
            i++;
        }
    }

    public boolean E(kxc kxcVar) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.T1 - this.S1) * 30);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.z0;
        iz9 iz9Var = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                pm.r(iz9Var);
                pm.h3(iz9Var);
                return;
            }
            return;
        }
        if (i == jq7.C0) {
            pm.r(iz9Var);
            pm.h3(iz9Var);
            return;
        }
        if (i == jq7.E1) {
            pm.r(iz9Var);
            pm.h3(iz9Var);
            return;
        }
        if (i == jq7.D0) {
            pm.r(iz9Var);
            pm.h3(iz9Var);
            return;
        }
        if (i != jq7.r4) {
            if (i == jq7.M3 && ((Long) objArr[0]).longValue() == yhf.h(this.c0).e()) {
                pm.r(iz9Var);
                pm.h3(iz9Var);
                return;
            }
            return;
        }
        rn0 rn0Var = new rn0((byte) 12);
        c0a c0aVar = this.l0;
        pm.e0(c0aVar, rn0Var);
        if (c0aVar != null) {
            c0aVar.invalidate();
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
        n0a n0aVar = this.w1;
        if (n0aVar == null || this.x1 == null || n0aVar.H == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.w1.H.setAlpha((int) (this.v1 * 255.0f));
        this.w1.H.setBounds(this.x1);
        this.w1.H.setColorFilter(new PorterDuffColorFilter(im2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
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
            qm8.t(this.s0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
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
                x04 x04Var = (x04) arrayList.get(i6);
                if (x04Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.B0.get(i6);
                this.E0.add(Long.valueOf(x04Var.b.id));
                boolean z4 = x04Var.h;
                ArrayList arrayList2 = x04Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = x04Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                x04Var.h = true;
                i5 = x04Var.c.size();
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
                    post(new t04(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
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

    public zxa getCollectionParticles() {
        zxa zxaVar = this.V1;
        if (zxaVar != null) {
            return zxaVar;
        }
        zxa zxaVar2 = new zxa(1, 8);
        this.V1 = zxaVar2;
        return zxaVar2;
    }

    public long getDialogId() {
        return yhf.h(this.c0).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void j() {
        int i = this.d0;
        if (i != 2) {
            String k = b50.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = rd7.g1().getInt(k, 0);
            if (i2 <= 3) {
                rd7.g1().edit().putInt(k, i2 + 1).apply();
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
            ytb ytbVar = new ytb();
            ytbVar.document_id = pnVar.getDocumentId();
            dsb dsbVar = pnVar.document;
            int i2 = this.c0;
            if (dsbVar == null) {
                dsbVar = en.e(i2, pnVar.documentId);
            }
            if (!(view instanceof n0a)) {
                n(view, Long.valueOf(pnVar.documentId), dsbVar, null, null);
                return;
            }
            final n0a n0aVar = (n0a) view;
            if (n0aVar.s == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                ut6.e0(i2).G1(ytbVar);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                n(view, Long.valueOf(pnVar.documentId), dsbVar, n0aVar.s, null);
                return;
            }
            dsb dsbVar2 = dsbVar;
            if (!E(n0aVar.s)) {
                n(view, Long.valueOf(pnVar.documentId), dsbVar2, n0aVar.s, null);
                return;
            }
            final wf7 wf7Var = new wf7(this, view, pnVar, dsbVar2, n0aVar, (byte) 20);
            if (this.z1 != null || this.s1 == null) {
                wf7Var.run();
                return;
            }
            n0aVar.b = true;
            final Rect rect = new Rect();
            zz9 zz9Var = this.e0;
            int left = zz9Var.getLeft();
            c0a c0aVar = this.l0;
            rect.set(n0aVar.getLeft() + c0aVar.getLeft() + left, n0aVar.getTop() + c0aVar.getTop() + zz9Var.getTop(), n0aVar.getRight() + c0aVar.getLeft() + zz9Var.getLeft(), n0aVar.getBottom() + c0aVar.getTop() + zz9Var.getTop());
            Drawable drawable = n0aVar.H;
            final en m = drawable instanceof en ? en.m(i2, ((en) drawable).h(), null, 7) : null;
            this.w1 = n0aVar;
            Rect rect2 = new Rect();
            this.x1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.z1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kz9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    cn cnVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float f = op1.f(floatValue, floatValue, floatValue, 1.0f);
                    d1a d1aVar = d1a.this;
                    d1aVar.q1 = f;
                    d1aVar.v1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    pm.a2(rect, d1aVar.t1, floatValue, d1aVar.x1);
                    float scaleX = n0aVar.getScaleX() * Math.max(1.0f, d1aVar.y1.getInterpolation(s3i.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    d1aVar.x1.set((int) dja.w(d1aVar.x1.width(), 2.0f, scaleX, r0.centerX()), (int) dja.w(d1aVar.x1.height(), 2.0f, scaleX, d1aVar.x1.centerY()), (int) b50.B(d1aVar.x1.width(), 2.0f, scaleX, d1aVar.x1.centerX()), (int) b50.B(d1aVar.x1.height(), 2.0f, scaleX, d1aVar.x1.centerY()));
                    d1aVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        wf7Var.run();
                        if (m == null || (cnVar = d1aVar.s1) == null) {
                            return;
                        }
                        cnVar.f();
                    }
                }
            });
            this.z1.addListener(new k8(this, zArr, wf7Var, b));
            this.z1.setInterpolator(q33.h);
            this.z1.setDuration(260L);
            this.z1.start();
            return;
        }
        n(view, null, null, null, null);
    }

    public abstract void n(View view, Long l, dsb dsbVar, kxc kxcVar, Integer num);

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        jq7.f(i).b(this, jq7.C0);
        jq7.f(i).b(this, jq7.z0);
        jq7.f(i).b(this, jq7.E1);
        jq7.f(i).b(this, jq7.D0);
        jq7.e().b(this, jq7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            jq7.f(i).b(this, jq7.M3);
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
        jq7.f(i).n(this, jq7.C0);
        jq7.f(i).n(this, jq7.z0);
        jq7.f(i).n(this, jq7.E1);
        jq7.f(i).n(this, jq7.D0);
        jq7.e().n(this, jq7.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            jq7.f(i).n(this, jq7.M3);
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
    public final void q(t0a t0aVar) {
        Integer num = this.d2;
        if (num != null) {
        }
        this.Y1 = t0aVar;
        boolean z = this.U0;
        c0a c0aVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < c0aVar.getChildCount(); i++) {
                View childAt = c0aVar.getChildAt(i);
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
        ofFloat.addUpdateListener(new hz9(this, null == true ? 1 : 0));
        this.Z1.addListener(new yp8((Object) this, (byte) 20));
        iz9 iz9Var = new iz9(this, null == true ? 1 : 0);
        ek5.f = true;
        ek5.e = true;
        ek5.g = false;
        if (ek5.d) {
            ek5.d = false;
        }
        ek5.c = iz9Var;
        jq7.e().k(jq7.l1, 512);
        this.b2.d();
        this.Z1.setDuration(800L);
        c0aVar.setLayerType(2, null);
        this.j0.setLayerType(2, null);
        this.i0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        m62 m62Var = this.r0;
        if (m62Var != null) {
            m62Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(e0a e0aVar) {
        this.b0 = e0aVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        c91 c91Var = this.f0;
        if (z) {
            c91Var.setVisibility(0);
        } else {
            c91Var.setVisibility(8);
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
        pm.e0(this.l0, new rn0((byte) 26));
        int i = 0;
        while (true) {
            int childCount = this.h0.b.getChildCount();
            hz3 hz3Var = this.h0;
            if (i >= childCount) {
                hz3Var.b.invalidate();
                return;
            }
            View childAt = hz3Var.b.getChildAt(i);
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
        n0a n0aVar = this.S;
        if (n0aVar != null) {
            n0aVar.f.e0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(b1a b1aVar) {
        this.L = b1aVar;
    }

    public void setRecentReactions(List<a69> list) {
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
        c0a c0aVar = this.l0;
        if (c0aVar != null) {
            for (int i = 0; i < c0aVar.getChildCount(); i++) {
                if (c0aVar.getChildAt(i) instanceof n0a) {
                    n0a n0aVar = (n0a) c0aVar.getChildAt(i);
                    pn pnVar = n0aVar.e;
                    if (pnVar != null) {
                        n0aVar.d(hashSet.contains(Long.valueOf(pnVar.getDocumentId())), true);
                    } else {
                        n0aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            c0aVar.invalidate();
        }
    }

    public void setSelectedReaction(a69 a69Var) {
        this.N.clear();
        this.N.add(a69Var);
        c0a c0aVar = this.l0;
        if (c0aVar != null) {
            for (int i = 0; i < c0aVar.getChildCount(); i++) {
                if (c0aVar.getChildAt(i) instanceof n0a) {
                    n0a n0aVar = (n0a) c0aVar.getChildAt(i);
                    n0aVar.d(this.N.contains(n0aVar.x), true);
                }
            }
            c0aVar.invalidate();
        }
        tz9 tz9Var = this.m0;
        if (tz9Var != null) {
            for (int i2 = 0; i2 < tz9Var.getChildCount(); i2++) {
                if (tz9Var.getChildAt(i2) instanceof n0a) {
                    n0a n0aVar2 = (n0a) tz9Var.getChildAt(i2);
                    n0aVar2.d(this.N.contains(n0aVar2.x), true);
                }
            }
            tz9Var.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(a69.c(str));
        }
        c0a c0aVar = this.l0;
        if (c0aVar != null) {
            for (int i2 = 0; i2 < c0aVar.getChildCount(); i2++) {
                if (c0aVar.getChildAt(i2) instanceof n0a) {
                    n0a n0aVar = (n0a) c0aVar.getChildAt(i2);
                    n0aVar.d(this.N.contains(n0aVar.x), true);
                }
            }
            c0aVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        uz9 uz9Var = this.v0;
        View m = uz9Var.m(i);
        int K0 = uz9Var.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && yda.c()) {
            vw3 vw3Var = new vw3((byte) 4, this.l0.getContext(), this);
            vw3Var.a = i;
            vw3Var.p = i2;
            uz9Var.v0(vw3Var);
            return;
        }
        int i3 = uz9Var.K0() < i ? 0 : 1;
        ox6 ox6Var = this.w0;
        ox6Var.b = i3;
        ox6Var.g(i, i2, false, false);
    }

    public final void u(String str, boolean z, boolean z2) {
        iz9 iz9Var = this.N1;
        if (iz9Var != null) {
            pm.r(iz9Var);
            this.N1 = null;
        }
        vz6 vz6Var = this.O1;
        if (vz6Var != null) {
            pm.r(vz6Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        o0a o0aVar = this.u0;
        wz9 wz9Var = this.j0;
        byte b = 1;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (wz9Var != null) {
                wz9Var.d(true);
                wz9Var.c(false);
            }
            o0aVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (wz9Var != null) {
                wz9Var.f.b(2);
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
                o0aVar.E(false);
            } else if (!str.equals(this.E1)) {
                iz9 iz9Var2 = new iz9(this, b);
                this.N1 = iz9Var2;
                pm.i3(iz9Var2, 120L);
            }
            this.E1 = str;
            String[] H0 = pm.H0();
            if (!Arrays.equals(H0, f2)) {
                ut6.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            vz6 vz6Var2 = new vz6(this, str, z, z4, H0, (byte) 4);
            this.O1 = vz6Var2;
            pm.i3(vz6Var2, z2 ? 425L : 0L);
            if (wz9Var != null) {
                wz9Var.f.b(2);
                wz9Var.c(z);
            }
        }
        B();
    }

    @Override // xue
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = eve.u0(eve.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(im2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            en enVar = this.a1;
            if (enVar != null) {
                enVar.setColorFilter(porterDuffColorFilter);
            }
            c0a c0aVar = this.l0;
            if (c0aVar != null) {
                c0aVar.invalidate();
            }
            tz9 tz9Var = this.m0;
            if (tz9Var != null) {
                tz9Var.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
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
        ofFloat.addUpdateListener(new hz9(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(q33.f);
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
        c0a c0aVar = this.l0;
        if (c0aVar != null) {
            for (int i = 0; i < c0aVar.getChildCount(); i++) {
                if (c0aVar.getChildAt(i) instanceof n0a) {
                    n0a n0aVar = (n0a) c0aVar.getChildAt(i);
                    pn pnVar = n0aVar.e;
                    if (pnVar == null || pnVar.getDocumentId() != l.longValue()) {
                        dsb dsbVar = n0aVar.d;
                        if (dsbVar != null && dsbVar.id == l.longValue()) {
                            n0aVar.e(z2, z);
                        }
                    } else {
                        n0aVar.e(z2, z);
                    }
                }
            }
            c0aVar.invalidate();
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
        c0a c0aVar = this.l0;
        byte b = 0;
        c0aVar.setVisibility(0);
        tz9 tz9Var = this.m0;
        tz9Var.setVisibility(0);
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
        ofFloat.addUpdateListener(new lz9(this, z, b));
        this.J1.addListener(new yz9(this, z, b));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(q33.h);
        this.J1.start();
        qm8.u(((View) c0aVar.getParent()).animate().translationY((this.K1 && z2) ? -pm.M(36.0f) : 0.0f).setUpdateListener(new hz9(this, b2)), q33.f, 160L);
        if (this.K1 && z2) {
            tz9Var.setPadding(pm.M(5.0f), pm.M(54.0f), pm.M(5.0f), pm.M(38.0f));
        } else {
            tz9Var.setPadding(pm.M(5.0f), pm.M(54.0f), pm.M(5.0f), pm.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        c0a c0aVar = this.l0;
        if (c0aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < c0aVar.getChildCount(); i2++) {
                if (c0aVar.getChildAt(i2) instanceof n0a) {
                    n0a n0aVar = (n0a) c0aVar.getChildAt(i2);
                    pn pnVar = n0aVar.e;
                    if (pnVar == null || pnVar.getDocumentId() != l.longValue()) {
                        dsb dsbVar = n0aVar.d;
                        if (dsbVar != null && dsbVar.id == l.longValue()) {
                            n0aVar.f();
                        }
                    } else {
                        n0aVar.f();
                    }
                    z = true;
                }
            }
            c0aVar.invalidate();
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
            xc xcVar = this.t0;
            if (xcVar != null) {
                xcVar.g(i);
            }
        }
    }

    public void k() {
    }

    public void o() {
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(c1a c1aVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void p(n0a n0aVar, a69 a69Var) {
    }

    public void setSelectedReactions(HashSet<a69> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((a69) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((a69) arrayList.get(i)).g));
            }
        }
    }

    public d1a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ave aveVar, int i2) {
        this(eVar, context, z, num, i, z2, aveVar, i2, eve.u0(eve.p6, aveVar));
    }

    public d1a(e eVar, Context context, boolean z, Integer num, int i, ave aveVar) {
        this(eVar, context, z, num, i, true, aveVar, 16);
    }
}
