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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class e9a extends FrameLayout implements nu7, bwb {
    public static String[] c2;
    public final SparseIntArray A0;
    public boolean A1;
    public final ArrayList B0;
    public String B1;
    public final ArrayList C0;
    public ArrayList C1;
    public boolean D0;
    public ArrayList D1;
    public int E;
    public final ArrayList E0;
    public ArrayList E1;
    public int F;
    public final ArrayList F0;
    public ArrayList F1;
    public int G;
    public final ArrayList G0;
    public ValueAnimator G1;
    public i8a H;
    public final ArrayList H0;
    public boolean H1;
    public c9a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public h7a K1;
    public final HashSet L;
    public final ArrayList L0;
    public s37 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public n8a P;
    public boolean P0;
    public int P1;
    public boolean Q;
    public Integer Q0;
    public int Q1;
    public boolean R;
    public boolean R0;
    public long R1;
    public boolean S;
    public List S0;
    public e8b S1;
    public final ArrayList T;
    public n8a T0;
    public final h7a T1;
    public boolean U;
    public boolean U0;
    public final h7a U1;
    public e8a V;
    public float V0;
    public t8a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public pm X0;
    public ValueAnimator X1;
    public t7a Y0;
    public final po Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final ewb a1;
    public Integer a2;
    public int b;
    public final y7a b0;
    public float b1;
    public int c;
    public final k91 c0;
    public float c1;
    public int d;
    public final i14[] d0;
    public final e d1;
    public int e;
    public i14 e0;
    public final byte e1;
    public int f;
    public final w7a f0;
    public final c8a f1;
    public final v7a g0;
    public int g1;
    public int h;
    public final dz8 h0;
    public boolean h1;
    public final b8a i0;
    public boolean i1;
    public final r7a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final f6a l0;
    public PorterDuffColorFilter l1;
    public final lf0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final n82 o0;
    public int o1;
    public final View p0;
    public nm p1;
    public final d8a q0;
    public Rect q1;
    public int r;
    public final o8a r0;
    public View r1;
    public int s;
    public final s7a s0;
    public float s1;
    public final n17 t0;
    public n8a t1;
    public final View u0;
    public Rect u1;
    public int v0;
    public final OvershootInterpolator v1;
    public int w;
    public final ArrayList w0;
    public ValueAnimator w1;
    public int x;
    public final SparseIntArray x0;
    public boolean x1;
    public int y;
    public final SparseIntArray y0;
    public boolean y1;
    public final SparseIntArray z0;
    public boolean z1;
    public static final List b2 = Arrays.asList("😖", "😫", "🫠", "😨", "❓");
    public static final boolean[] d2 = new boolean[4];
    public static final HashMap e2 = new HashMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0428 A[EDGE_INSN: B:168:0x0428->B:169:0x0428 BREAK  A[LOOP:0: B:118:0x038d->B:152:0x0418], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e9a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ewb ewbVar, int i2, int i3) {
        super(context);
        int i4;
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f2;
        r7a r7aVar;
        dz8 dz8Var;
        int i10;
        boolean z3;
        Integer num2;
        boolean z4;
        Integer num3;
        boolean z5;
        int i11 = i;
        int i12 = i3;
        this.K = new HashSet();
        this.L = new HashSet();
        Paint paint = new Paint(1);
        this.M = paint;
        Paint paint2 = new Paint(1);
        this.N = paint2;
        this.T = new ArrayList();
        this.W = djc.t0;
        this.d0 = new i14[2];
        this.w0 = new ArrayList();
        this.x0 = new SparseIntArray();
        this.y0 = new SparseIntArray();
        this.z0 = new SparseIntArray();
        this.A0 = new SparseIntArray();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.D0 = false;
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.G0 = new ArrayList();
        this.H0 = new ArrayList();
        this.I0 = new ArrayList();
        this.J0 = new ArrayList();
        this.K0 = new ArrayList();
        this.L0 = new ArrayList();
        this.M0 = new ArrayList();
        this.N0 = new ArrayList();
        this.O0 = false;
        this.P0 = false;
        this.R0 = true;
        this.W0 = new ImageReceiver(null);
        this.i1 = true;
        this.n1 = 1.0f;
        this.s1 = 1.0f;
        this.v1 = new OvershootInterpolator(2.0f);
        this.x1 = false;
        this.y1 = false;
        this.z1 = false;
        this.A1 = false;
        this.H1 = false;
        this.I1 = false;
        this.M1 = false;
        this.N1 = false;
        this.P1 = -1;
        this.Q1 = -1;
        this.R1 = -1L;
        this.T1 = new h7a(this, (byte) 3);
        this.U1 = new h7a(this, (byte) 4);
        this.Y1 = new po((int[]) null);
        this.Z1 = new Paint();
        this.a1 = ewbVar;
        this.a0 = i11;
        this.O0 = z;
        this.d1 = eVar;
        SharedPreferences e1 = li7.e1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.P0 = e1.getInt(sb.toString(), 0) < 3;
        this.g1 = i12;
        this.m1 = i12 == jwb.w0(jwb.v6, ewbVar);
        paint.setColor(jwb.w0(jwb.i6, ewbVar));
        paint2.setColor(vo2.o(i12, 30));
        this.l1 = new PorterDuffColorFilter(i12, PorterDuff.Mode.SRC_IN);
        this.Z0 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(i2f.b(num.intValue(), am.M(26.0f), am.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > am.M(170.0f);
        setFocusableInTouchMode(true);
        byte b = 15;
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10 || i11 == 2 || i11 == 5 || i11 == 7) {
            this.e1 = i2;
            setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
            setOnTouchListener(new c7(this, b));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.n0 = view;
            Drawable mutate = getResources().getDrawable(R.drawable.shadowed_bubble1).mutate();
            hxb.x(this, mutate, jwb.G8, ewbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, b1f.d(10, 10.0f, (m() ? 80 : 48) | 3, (valueOf.intValue() / am.p) + (z6 ? -12 : 4), m() ? (byte) 0 : this.e1, 0.0f, m() ? this.e1 : (byte) 0));
        }
        k91 k91Var = new k91((Object) this, context, (Object) ewbVar, (byte) 17);
        this.c0 = k91Var;
        boolean z7 = i11 == 3 || i11 == 4;
        Integer num4 = valueOf;
        y7a y7aVar = new y7a(this, context, z7, z7, ewbVar, num4);
        Integer num5 = num4;
        ewb ewbVar2 = ewbVar;
        this.b0 = y7aVar;
        if (!z7) {
            y7aVar.setOutlineProvider(new z7a(this, num5));
            y7aVar.setClipToOutline(true);
            if (z7) {
                y7aVar.setElevation(2.0f);
            }
        }
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10 || i11 == 2 || i11 == 5 || i11 == 15) {
            y7aVar.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        }
        y7aVar.addView(k91Var, b1f.c(-1.0f, -1));
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 2) {
            i4 = 7;
        } else {
            i4 = 7;
            if (i11 != 7) {
                f = 0.0f;
                addView(y7aVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
                if (num5 == null) {
                    i6 = 14;
                    n82 n82Var = new n82(context, (byte) 24);
                    this.o0 = n82Var;
                    Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
                    hxb.x(this, drawable, jwb.G8, ewbVar2, PorterDuff.Mode.MULTIPLY);
                    n82Var.setBackground(drawable);
                    i5 = 3;
                    addView(n82Var, b1f.d(17, 9.0f, (m() ? 80 : 48) | 3, (num5.intValue() / am.p) + (z6 ? -25 : 10), m() ? 0.0f : this.e1 + 5, 0.0f, m() ? this.e1 + 14 : 0.0f));
                } else {
                    i5 = 3;
                    i6 = 14;
                }
                boolean z8 = (eVar != null || i11 == i5 || i11 == 6 || i11 == 5 || i11 == i4 || i11 == 4 || i11 == 9 || i11 == 10 || !z2) ? false : true;
                i7 = 0;
                while (true) {
                    byte b3 = 13;
                    if (i7 < 2) {
                        break;
                    }
                    Integer num6 = num5;
                    if (i11 != 4) {
                        num2 = num6;
                        z4 = true;
                    } else {
                        num2 = num6;
                        z4 = false;
                    }
                    if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10) {
                        num3 = num2;
                        z5 = true;
                    } else {
                        num3 = num2;
                        z5 = false;
                    }
                    Integer num7 = num3;
                    int i13 = i7;
                    ewb ewbVar3 = ewbVar2;
                    int i14 = i11;
                    a8a a8aVar = new a8a(this, context, ewbVar3, z4, z5, i14, z8 ? new nx9(this, eVar, b3) : null, i12, i);
                    f14 f14Var = a8aVar.y;
                    if (f14Var != null) {
                        f14Var.setOnLongClickListener(new xt(this, (byte) 15));
                    }
                    a8aVar.U = false;
                    if (i14 == 4) {
                        a8aVar.setAnimatedEmojiCacheType(13);
                    } else {
                        a8aVar.setAnimatedEmojiCacheType((i14 == 0 || i14 == 12 || i14 == 2) ? 6 : 5);
                    }
                    a8aVar.O = num7 == null;
                    a8aVar.setPaddingLeft(i14 == 6 ? 10.0f : 5.0f);
                    if (i14 != 14 && i14 != 8 && i14 != 13) {
                        this.b0.addView(a8aVar, b1f.c(36.0f, -1));
                    }
                    this.d0[i13] = a8aVar;
                    i11 = i14;
                    i6 = 14;
                    i12 = i3;
                    ewbVar2 = ewbVar3;
                    i7 = i13 + 1;
                    num5 = num7;
                }
                Integer num8 = num5;
                ewb ewbVar4 = ewbVar2;
                i8 = i11;
                i9 = i6;
                i14[] i14VarArr = this.d0;
                this.e0 = i14VarArr[0];
                i14VarArr[1].setVisibility(8);
                w7a w7aVar = new w7a(context, num8, (byte) 1);
                this.f0 = w7aVar;
                hxb.h(jwb.d7, ewbVar4, w7aVar);
                if (i8 != i9 || i8 == 8 || i8 == 13) {
                    f2 = 1.0f;
                } else {
                    f2 = 1.0f;
                    this.b0.addView(w7aVar, b1f.d(-1, 1.0f / am.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
                }
                am.W3(w7aVar, true, f2, true, false);
                b8a b8aVar = new b8a(this, context, i8);
                this.i0 = b8aVar;
                c8a c8aVar = new c8a();
                this.f1 = c8aVar;
                c8aVar.c = (short) 220;
                c8aVar.e = (short) 260;
                c8aVar.f = (short) 160;
                c8aVar.g = (short) 160;
                c8aVar.m = false;
                r63 r63Var = r63.h;
                c8aVar.i = r63Var;
                c8aVar.C = false;
                b8aVar.setItemAnimator(c8aVar);
                float f3 = f2;
                b8aVar.setPadding(am.M(5.0f), am.M(2.0f), am.M(5.0f), am.M(38.0f));
                d8a d8aVar = new d8a(this);
                this.q0 = d8aVar;
                b8aVar.setAdapter(d8aVar);
                s7a s7aVar = new s7a(this, (byte) 1);
                this.s0 = s7aVar;
                b8aVar.setLayoutManager(s7aVar);
                s7aVar.O = new q7a(this, (byte) 0);
                dz8 dz8Var2 = new dz8(context, (byte) 6);
                this.h0 = dz8Var2;
                f6a f6aVar = new f6a(this, context);
                this.l0 = f6aVar;
                f6aVar.addView(b8aVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                dz8Var2.addView(f6aVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                r7aVar = new r7a(this, context);
                this.j0 = r7aVar;
                if (r7aVar.getItemAnimator() == null) {
                    dz8Var = dz8Var2;
                    r7aVar.getItemAnimator().n(180L);
                    r7aVar.getItemAnimator().i = r63Var;
                } else {
                    dz8Var = dz8Var2;
                }
                TextView textView = new TextView(context);
                if (i8 != 4) {
                    textView.setText(jh6.M0(2131747874, null));
                } else if (i8 == 0 || i8 == 13 || i8 == 12 || i8 == 11 || i8 == 9 || i8 == 10) {
                    textView.setText(jh6.M0(2131747875, null));
                } else if (i8 == 1 || i8 == 2) {
                    textView.setText(jh6.M0(2131747836, null));
                } else if (i8 == 14) {
                    textView.setText(jh6.M0(2131747876, null));
                } else {
                    textView.setText(jh6.M0(2131747865, null));
                }
                textView.setTextSize(1, 14.0f);
                hxb.X(textView, jwb.Df, ewbVar4);
                lf0 lf0Var = new lf0(context);
                this.m0 = lf0Var;
                FrameLayout frameLayout = new FrameLayout(context);
                this.k0 = frameLayout;
                frameLayout.addView(lf0Var, b1f.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, b1f.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
                frameLayout.setVisibility(8);
                frameLayout.setAlpha(0.0f);
                dz8 dz8Var3 = dz8Var;
                dz8Var3.addView(frameLayout, b1f.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
                r7aVar.setPadding(am.M(5.0f), am.M(54.0f), am.M(5.0f), am.M(38.0f));
                o8a o8aVar = new o8a(this);
                this.r0 = o8aVar;
                r7aVar.setAdapter(o8aVar);
                s7a s7aVar2 = new s7a(this, (byte) 0);
                r7aVar.setLayoutManager(s7aVar2);
                s7aVar2.O = new q7a(this, (byte) 1);
                r7aVar.setVisibility(8);
                dz8Var3.addView(r7aVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                this.b0.addView(dz8Var3, b1f.d(-1, -1.0f, 48, 0.0f, (i8 != 8 || i8 == 13 || i8 == 14) ? 0.0f : (f3 / am.p) + 36.0f, 0.0f, 0.0f));
                n17 n17Var = new n17(b8aVar, s7aVar);
                this.t0 = n17Var;
                n17Var.i = new ly3(this, (byte) 3);
                n17Var.h = new i7a(this);
                u7a u7aVar = new u7a(this, i8, context, ewbVar4, num);
                b8aVar.X0 = u7aVar;
                sy4 sy4Var = (sy4) b8aVar.L1.b;
                sy4Var.t = true;
                sy4Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                r7aVar.X0 = u7aVar;
                sy4 sy4Var2 = (sy4) r7aVar.L1.b;
                sy4Var2.t = true;
                sy4Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                j3a j3aVar = new j3a(this, i8, (byte) 1);
                b8aVar.setOnItemClickListener(j3aVar);
                r7aVar.setOnItemClickListener(j3aVar);
                v7a v7aVar = new v7a(this, context, z2);
                this.g0 = v7aVar;
                v7aVar.setTranslationY(-am.M(52.0f));
                v7aVar.setVisibility(4);
                dz8Var3.addView(v7aVar, b1f.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
                w7a w7aVar2 = new w7a(context, num8, (byte) 0);
                Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
                int i15 = jwb.G8;
                dxb K = hxb.K(0.8f, i15);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                hxb.k(w7aVar2, drawable2, K.a, -1, 2, K.d, ewbVar, mode);
                w7aVar2.setBackground(drawable2);
                w7aVar2.setAlpha(0.0f);
                this.b0.addView(w7aVar2, b1f.d(-1, 20.0f, 55, 0.0f, (f3 / am.p) + 36.0f, 0.0f, 0.0f));
                View view2 = new View(context);
                this.p0 = view2;
                Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
                hxb.x(this, drawable3, i15, ewbVar, mode);
                if (i8 == 14) {
                    view2.setBackground(drawable3);
                }
                view2.setAlpha(0.0f);
                this.b0.addView(view2, b1f.e(-1, 20, 87));
                View view3 = new View(context);
                this.u0 = view3;
                view3.setAlpha(0.0f);
                view3.setBackgroundColor(-16777216);
                this.b0.addView(view3, b1f.c(-1.0f, -1));
                int i16 = this.W;
                rx6.d0(i16);
                rx6.d0(i16).D(5);
                if (i8 != 14) {
                    li7.s1(this.W).E0();
                } else if (i8 == 1 || i8 == 11 || i8 == 2 || i8 == 6 || i8 == 13) {
                    rx6.d0(i16).C();
                } else if (i8 == 9 || i8 == 10) {
                    if (li7.s1(i16).a4.getBoolean("resetemojipacks", true)) {
                        rx6.d0(i16).c1(5, false, false);
                        li7.s1(i16).a4.edit().putBoolean("resetemojipacks", false).commit();
                    }
                    rx6.d0(i16).N(2, false);
                    rx6.d0(i16).a1();
                    rx6.d0(i16).n0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
                } else if (i8 == 0 || i8 == 12) {
                    rx6.d0(i16).N(0, true);
                    rx6.d0(i16).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
                } else if (i8 == 3) {
                    rx6.d0(i16).x();
                } else if (i8 == 4) {
                    rx6.d0(i16).Y0(false, true, false, 0);
                    rx6.d0(i16).D(0);
                }
                this.W0.m0(7);
                i10 = this.a0;
                if (i10 != 3 || i10 == 4 || i10 == 6) {
                    z3 = true;
                } else {
                    wy2 wy2Var = us5.z().p;
                    if (((CountDownLatch) wy2Var.c) == null) {
                        z3 = true;
                        wy2Var.c = new CountDownLatch(1);
                    } else {
                        z3 = true;
                    }
                    do5.g = z3;
                }
                B(z3, false, z3);
            }
        }
        f = this.e1 + 6;
        addView(y7aVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
        if (num5 == null) {
        }
        if (eVar != null) {
        }
        i7 = 0;
        while (true) {
            byte b32 = 13;
            if (i7 < 2) {
            }
            this.d0[i13] = a8aVar;
            i11 = i14;
            i6 = 14;
            i12 = i3;
            ewbVar2 = ewbVar3;
            i7 = i13 + 1;
            num5 = num7;
        }
        Integer num82 = num5;
        ewb ewbVar42 = ewbVar2;
        i8 = i11;
        i9 = i6;
        i14[] i14VarArr2 = this.d0;
        this.e0 = i14VarArr2[0];
        i14VarArr2[1].setVisibility(8);
        w7a w7aVar3 = new w7a(context, num82, (byte) 1);
        this.f0 = w7aVar3;
        hxb.h(jwb.d7, ewbVar42, w7aVar3);
        if (i8 != i9) {
        }
        f2 = 1.0f;
        am.W3(w7aVar3, true, f2, true, false);
        b8a b8aVar2 = new b8a(this, context, i8);
        this.i0 = b8aVar2;
        c8a c8aVar2 = new c8a();
        this.f1 = c8aVar2;
        c8aVar2.c = (short) 220;
        c8aVar2.e = (short) 260;
        c8aVar2.f = (short) 160;
        c8aVar2.g = (short) 160;
        c8aVar2.m = false;
        r63 r63Var2 = r63.h;
        c8aVar2.i = r63Var2;
        c8aVar2.C = false;
        b8aVar2.setItemAnimator(c8aVar2);
        float f32 = f2;
        b8aVar2.setPadding(am.M(5.0f), am.M(2.0f), am.M(5.0f), am.M(38.0f));
        d8a d8aVar2 = new d8a(this);
        this.q0 = d8aVar2;
        b8aVar2.setAdapter(d8aVar2);
        s7a s7aVar3 = new s7a(this, (byte) 1);
        this.s0 = s7aVar3;
        b8aVar2.setLayoutManager(s7aVar3);
        s7aVar3.O = new q7a(this, (byte) 0);
        dz8 dz8Var22 = new dz8(context, (byte) 6);
        this.h0 = dz8Var22;
        f6a f6aVar2 = new f6a(this, context);
        this.l0 = f6aVar2;
        f6aVar2.addView(b8aVar2, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        dz8Var22.addView(f6aVar2, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        r7aVar = new r7a(this, context);
        this.j0 = r7aVar;
        if (r7aVar.getItemAnimator() == null) {
        }
        TextView textView2 = new TextView(context);
        if (i8 != 4) {
        }
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, jwb.Df, ewbVar42);
        lf0 lf0Var2 = new lf0(context);
        this.m0 = lf0Var2;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k0 = frameLayout2;
        frameLayout2.addView(lf0Var2, b1f.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout2.addView(textView2, b1f.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        frameLayout2.setAlpha(0.0f);
        dz8 dz8Var32 = dz8Var;
        dz8Var32.addView(frameLayout2, b1f.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        r7aVar.setPadding(am.M(5.0f), am.M(54.0f), am.M(5.0f), am.M(38.0f));
        o8a o8aVar2 = new o8a(this);
        this.r0 = o8aVar2;
        r7aVar.setAdapter(o8aVar2);
        s7a s7aVar22 = new s7a(this, (byte) 0);
        r7aVar.setLayoutManager(s7aVar22);
        s7aVar22.O = new q7a(this, (byte) 1);
        r7aVar.setVisibility(8);
        dz8Var32.addView(r7aVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.addView(dz8Var32, b1f.d(-1, -1.0f, 48, 0.0f, (i8 != 8 || i8 == 13 || i8 == 14) ? 0.0f : (f32 / am.p) + 36.0f, 0.0f, 0.0f));
        n17 n17Var2 = new n17(b8aVar2, s7aVar3);
        this.t0 = n17Var2;
        n17Var2.i = new ly3(this, (byte) 3);
        n17Var2.h = new i7a(this);
        u7a u7aVar2 = new u7a(this, i8, context, ewbVar42, num);
        b8aVar2.X0 = u7aVar2;
        sy4 sy4Var3 = (sy4) b8aVar2.L1.b;
        sy4Var3.t = true;
        sy4Var3.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        r7aVar.X0 = u7aVar2;
        sy4 sy4Var22 = (sy4) r7aVar.L1.b;
        sy4Var22.t = true;
        sy4Var22.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        j3a j3aVar2 = new j3a(this, i8, (byte) 1);
        b8aVar2.setOnItemClickListener(j3aVar2);
        r7aVar.setOnItemClickListener(j3aVar2);
        v7a v7aVar2 = new v7a(this, context, z2);
        this.g0 = v7aVar2;
        v7aVar2.setTranslationY(-am.M(52.0f));
        v7aVar2.setVisibility(4);
        dz8Var32.addView(v7aVar2, b1f.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        w7a w7aVar22 = new w7a(context, num82, (byte) 0);
        Drawable drawable22 = getResources().getDrawable(R.drawable.gradient_top);
        int i152 = jwb.G8;
        dxb K2 = hxb.K(0.8f, i152);
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        hxb.k(w7aVar22, drawable22, K2.a, -1, 2, K2.d, ewbVar, mode2);
        w7aVar22.setBackground(drawable22);
        w7aVar22.setAlpha(0.0f);
        this.b0.addView(w7aVar22, b1f.d(-1, 20.0f, 55, 0.0f, (f32 / am.p) + 36.0f, 0.0f, 0.0f));
        View view22 = new View(context);
        this.p0 = view22;
        Drawable drawable32 = getResources().getDrawable(R.drawable.gradient_bottom);
        hxb.x(this, drawable32, i152, ewbVar, mode2);
        if (i8 == 14) {
        }
        view22.setAlpha(0.0f);
        this.b0.addView(view22, b1f.e(-1, 20, 87));
        View view32 = new View(context);
        this.u0 = view32;
        view32.setAlpha(0.0f);
        view32.setBackgroundColor(-16777216);
        this.b0.addView(view32, b1f.c(-1.0f, -1));
        int i162 = this.W;
        rx6.d0(i162);
        rx6.d0(i162).D(5);
        if (i8 != 14) {
        }
        this.W0.m0(7);
        i10 = this.a0;
        if (i10 != 3) {
        }
        z3 = true;
        B(z3, false, z3);
    }

    public static void D(int i, lf0 lf0Var) {
        List list;
        vs5 b;
        String str;
        if (lf0Var != null) {
            ArrayList arrayList = new ArrayList(rx6.d0(i).t0[1]);
            Collections.shuffle(arrayList);
            int round = (int) Math.round(Math.random() * 10.0d);
            TLRPC.Document document = null;
            int i2 = 0;
            while (true) {
                int size = arrayList.size();
                list = b2;
                if (i2 >= size) {
                    break;
                }
                if ((arrayList.get(i2) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(ca7.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(rx6.d0(i).t0(5));
                Collections.shuffle(arrayList3);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    if (arrayList3.get(i5) != null && ((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents != null) {
                        ArrayList arrayList4 = new ArrayList(((TLRPC.TL_messages_stickerSet) arrayList3.get(i5)).documents);
                        Collections.shuffle(arrayList4);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList4.size()) {
                                break;
                            }
                            TLRPC.Document document3 = (TLRPC.Document) arrayList4.get(i6);
                            if (document3 != null && list.contains(ca7.V(document3, null, null))) {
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
                pob d = ur3.d(document.thumbs, jwb.m6, 0.2f, false);
                TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = vs5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && ca7.L2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = vs5.b(document);
                    str = "36_36";
                }
                lf0Var.setLayerNum(7);
                lf0Var.setRoundRadius(am.M(4.0f));
                lf0Var.k(b, str, vs5.c(x, document), "36_36", d, document);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return pm.f();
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
        if (this.k1 == null) {
            int i = this.a0;
            if (i == 5 || i == 9 || i == 10 || i == 7) {
                e = j10.e(a.b, R.drawable.msg_filled_blocked);
                this.k1 = e;
            } else {
                e = j10.e(a.b, R.drawable.msg_settings_premium);
                this.k1 = e;
            }
            e.setColorFilter(this.l1);
        }
        return this.k1;
    }

    public static ArrayList i(ArrayList arrayList, HashSet hashSet) {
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

    public static TLRPC.Document j(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        long j;
        if (tL_messages_stickerSet == null) {
            return null;
        }
        String c = ay3.c(str);
        int i = 0;
        while (true) {
            if (i >= tL_messages_stickerSet.packs.size()) {
                j = 0;
                break;
            }
            if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(ay3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
                j = tL_messages_stickerSet.packs.get(i).documents.get(0).longValue();
                break;
            }
            i++;
        }
        if (j == 0) {
            return null;
        }
        for (int i2 = 0; i2 < tL_messages_stickerSet.documents.size(); i2++) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
            if (document.id == j) {
                return document;
            }
        }
        return null;
    }

    public static void s(int i) {
        boolean[] zArr = d2;
        if (zArr[i]) {
            return;
        }
        rx6.d0(i);
        zArr[i] = true;
        rx6.d0(i).D(5);
        rx6.d0(i).N(0, true);
        rx6.d0(i).C();
        rx6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        rx6.d0(i).R();
        rx6.d0(i).x();
        abb.G3.c(i, 1, new oi3(i, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigReactionAnimatedEmoji(pm pmVar) {
        pm pmVar2;
        if (!this.J || (pmVar2 = this.X0) == pmVar) {
            return;
        }
        if (pmVar2 != null) {
            pmVar2.o(this);
        }
        this.X0 = pmVar;
        if (pmVar != null) {
            pmVar.setColorFilter(this.l1);
            this.X0.b(this);
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < b8aVar.getChildCount(); i2++) {
                if (b8aVar.getChildAt(i2) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i2);
                    an anVar = n8aVar.e;
                    if (anVar == null || anVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = n8aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            n8aVar.f();
                        }
                    } else {
                        n8aVar.f();
                    }
                    z = true;
                }
            }
            b8aVar.invalidate();
            if (z) {
                return;
            }
            while (true) {
                ArrayList arrayList = this.w0;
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
            d8a d8aVar = this.q0;
            if (d8aVar != null) {
                d8aVar.g(i);
            }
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
    public final void B(boolean z, boolean z2, boolean z3) {
        ArrayList arrayList;
        SparseIntArray sparseIntArray;
        SparseIntArray sparseIntArray2;
        boolean z4;
        ArrayList arrayList2;
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        ArrayList<Long> arrayList3;
        int i2;
        int i3;
        int i4;
        TLRPC.TL_emojiList tL_emojiList2;
        HashSet hashSet;
        ArrayList arrayList4;
        ArrayList R;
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
        b8a b8aVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        rx6 rx6Var;
        int i14;
        ArrayList arrayList8;
        SparseIntArray sparseIntArray4;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList9;
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID;
        boolean z5;
        ArrayList arrayList10;
        SparseIntArray sparseIntArray5;
        SparseIntArray sparseIntArray6;
        int i15;
        SparseIntArray sparseIntArray7;
        SparseIntArray sparseIntArray8;
        TLRPC.StickerSet stickerSet2;
        boolean z6;
        ArrayList arrayList11;
        int i16;
        int i17;
        int i18;
        boolean z7;
        int i19;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList<Long> arrayList12;
        boolean z8 = !this.Q ? false : z2;
        int i20 = this.W;
        rx6 d0 = rx6.d0(i20);
        if (z || (arrayList = this.M0) == null) {
            arrayList = new ArrayList(d0.t0(this.R ? 0 : 5));
            this.M0 = arrayList;
        }
        ArrayList arrayList13 = new ArrayList(d0.t0[1]);
        ArrayList arrayList14 = this.w0;
        ArrayList arrayList15 = new ArrayList(arrayList14);
        this.v0 = 0;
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
        this.E = -1;
        this.F = -1;
        this.G = -1;
        ArrayList arrayList16 = this.E0;
        arrayList16.clear();
        this.L0.clear();
        ArrayList arrayList17 = this.I0;
        arrayList17.clear();
        ArrayList arrayList18 = this.J0;
        arrayList18.clear();
        ArrayList arrayList19 = this.N0;
        arrayList19.clear();
        SparseIntArray sparseIntArray9 = this.x0;
        sparseIntArray9.clear();
        SparseIntArray sparseIntArray10 = this.y0;
        sparseIntArray10.clear();
        SparseIntArray sparseIntArray11 = this.z0;
        sparseIntArray11.clear();
        arrayList14.clear();
        boolean z9 = z8;
        SparseIntArray sparseIntArray12 = this.A0;
        sparseIntArray12.clear();
        rx6 rx6Var2 = d0;
        this.T.clear();
        ArrayList arrayList20 = this.G0;
        arrayList20.clear();
        ArrayList arrayList21 = this.H0;
        arrayList21.clear();
        SparseIntArray sparseIntArray13 = sparseIntArray12;
        ArrayList arrayList22 = this.F0;
        arrayList22.clear();
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList23 = arrayList13;
        int i21 = this.a0;
        if (isEmpty) {
            sparseIntArray = sparseIntArray10;
        } else {
            sparseIntArray = sparseIntArray10;
        }
        if (i21 != 5 && i21 != 7 && i21 != 8) {
            int i22 = this.v0;
            sparseIntArray2 = sparseIntArray9;
            this.v0 = i22 + 1;
            this.a = i22;
            arrayList14.add(9L);
            z4 = this.O0;
            if (i21 != 5 || i21 == 7) {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                if (i != 0) {
                    this.v0++;
                    arrayList14.add(2L);
                }
                tL_emojiList = rx6.d0(i20).O1;
                if (tL_emojiList != null && (arrayList3 = tL_emojiList.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < tL_emojiList.document_id.size()) {
                        arrayList16.add(new an(tL_emojiList.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        tL_emojiList = tL_emojiList;
                    }
                    for (i3 = 0; i3 < arrayList16.size(); i3++) {
                        arrayList14.add(Long.valueOf((((an) arrayList16.get(i3)).getDocumentId() * 13) + 43223));
                        this.v0++;
                    }
                }
            } else if (i21 != 4) {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                if (i21 == 6) {
                    if (i != 0) {
                        this.v0++;
                        arrayList14.add(2L);
                    }
                    ArrayList arrayList24 = rx6.d0(i20).n;
                    for (int i23 = 0; i23 < arrayList24.size(); i23++) {
                        arrayList20.add(((TLRPC.TL_availableReaction) arrayList24.get(i23)).activate_animation);
                    }
                    int i24 = 0;
                    while (i24 < arrayList20.size()) {
                        arrayList14.add(Long.valueOf((((TLRPC.Document) arrayList20.get(i24)).id * 13) + 62425));
                        this.v0++;
                        i24++;
                        arrayList20 = arrayList20;
                    }
                } else if (i21 == 3) {
                    int i25 = this.v0;
                    this.v0 = i25 + 1;
                    this.y = i25;
                    arrayList14.add(12L);
                    int i26 = this.v0;
                    this.v0 = i26 + 1;
                    this.x = i26;
                    arrayList14.add(7L);
                    String str = djc.h(i20).f0;
                    if (str != null) {
                        TLRPC.TL_messages_stickerSet q0 = rx6.d0(i20).q0(str);
                        tL_messages_stickerSet = q0 == null ? rx6.d0(i20).o0(str) : q0;
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    if (tL_messages_stickerSet != null) {
                        if (i != 0) {
                            this.v0++;
                            arrayList14.add(2L);
                        }
                        ArrayList<TLRPC.Document> arrayList25 = tL_messages_stickerSet.documents;
                        if (arrayList25 != null && !arrayList25.isEmpty()) {
                            int i27 = 0;
                            while (i27 < tL_messages_stickerSet.documents.size()) {
                                arrayList16.add(new an(tL_messages_stickerSet.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                tL_messages_stickerSet = tL_messages_stickerSet;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((an) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.v0++;
                        }
                    }
                }
            } else if (this.R) {
                arrayList20.addAll(rx6.d0(i20).g0[0]);
                i = z4 ? 1 : 0;
                int i29 = 0;
                while (i29 < arrayList20.size()) {
                    arrayList14.add(Long.valueOf((((TLRPC.Document) arrayList20.get(i29)).id * 13) + 62425));
                    this.v0++;
                    i29++;
                    arrayList = arrayList;
                }
                arrayList2 = arrayList;
            } else {
                arrayList2 = arrayList;
                i = z4 ? 1 : 0;
                TLRPC.TL_emojiList tL_emojiList3 = this.S ? rx6.d0(i20).M1 : rx6.d0(i20).N1;
                if (tL_emojiList3 != null && (arrayList12 = tL_emojiList3.document_id) != null && !arrayList12.isEmpty()) {
                    m34 m34Var = new m34();
                    m34Var.f = true;
                    m34Var.g = false;
                    m34Var.h = true;
                    m34Var.e = true;
                    m34Var.b = new TLRPC.TL_stickerSet();
                    m34Var.a = tL_emojiList3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(m34Var);
                    int i30 = 0;
                    while (i30 < tL_emojiList3.document_id.size()) {
                        arrayList16.add(new an(tL_emojiList3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        tL_emojiList3 = tL_emojiList3;
                    }
                    for (int i31 = 0; i31 < arrayList16.size(); i31++) {
                        arrayList14.add(Long.valueOf((((an) arrayList16.get(i31)).getDocumentId() * 13) + 43223));
                        this.v0++;
                    }
                }
            }
            if (this.P0 || i21 == 13 || i21 == 2 || i21 == 11 || i21 == 3 || i21 == 6 || i21 == 8 || i21 == 4 || i21 == 5 || i21 == 7) {
                i4 = 2;
            } else {
                int i32 = this.v0;
                i4 = 2;
                this.v0 = i32 + 1;
                this.w = i32;
                arrayList14.add(6L);
            }
            if ((i21 != 9 || i21 == 10) && (tL_emojiList2 = rx6.d0(i20).P1) != null) {
                HashSet hashSet3 = new HashSet();
                hashSet3.addAll(tL_emojiList2.document_id);
                hashSet = hashSet3;
            } else {
                hashSet = null;
            }
            if (this.S0 == null) {
                this.d = this.v0;
                ArrayList arrayList26 = new ArrayList(this.S0);
                if (i21 == 13 && arrayList26.size() > 8) {
                    arrayList26.subList(8, arrayList26.size()).clear();
                } else if (i21 == 14) {
                    arrayList11 = new ArrayList();
                    int i33 = 0;
                    while (i33 < arrayList26.size()) {
                        if (((sc9) arrayList26.get(i33)).e) {
                            arrayList11.add((sc9) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((sc9) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((sc9) arrayList17.get(i16)).hashCode() * 13) - 5632));
                        i16++;
                        arrayList21 = arrayList21;
                    }
                    arrayList4 = arrayList21;
                    int size2 = arrayList17.size() + this.v0;
                    this.v0 = size2;
                    this.e = size2;
                    if (!arrayList26.isEmpty() && i21 != 8 && i21 != 11 && i21 != 13) {
                        i18 = 0;
                        while (true) {
                            if (i18 < arrayList26.size()) {
                                z7 = true;
                                break;
                            } else {
                                if (((sc9) arrayList26.get(i18)).g != 0) {
                                    z7 = false;
                                    break;
                                }
                                i18++;
                            }
                        }
                        if (i21 != 14) {
                            if (!z7) {
                                int i35 = this.v0;
                                this.v0 = i35 + 1;
                                this.f = i35;
                                arrayList14.add(4L);
                            } else if (djc.h(i20).p()) {
                                int i36 = this.v0;
                                this.v0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.v0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((sc9) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
                        }
                        int size3 = arrayList18.size() + this.v0;
                        this.v0 = size3;
                        this.c = size3;
                    }
                    if (arrayList11 != null && !arrayList11.isEmpty()) {
                        int i37 = this.v0;
                        this.v0 = i37 + 1;
                        this.E = i37;
                        arrayList14.add(8L);
                        this.F = this.v0;
                        this.K0 = arrayList11;
                        for (i17 = 0; i17 < arrayList11.size(); i17++) {
                            arrayList14.add(Long.valueOf(((sc9) arrayList11.get(i17)).c * 19));
                        }
                        int size4 = arrayList11.size() + this.v0;
                        this.v0 = size4;
                        this.G = size4;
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
                int size22 = arrayList17.size() + this.v0;
                this.v0 = size22;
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
                    this.b = this.v0;
                    arrayList18.addAll(arrayList26);
                    while (i19 < arrayList18.size()) {
                    }
                    int size32 = arrayList18.size() + this.v0;
                    this.v0 = size32;
                    this.c = size32;
                }
                if (arrayList11 != null) {
                    int i372 = this.v0;
                    this.v0 = i372 + 1;
                    this.E = i372;
                    arrayList14.add(8L);
                    this.F = this.v0;
                    this.K0 = arrayList11;
                    while (i17 < arrayList11.size()) {
                    }
                    int size42 = arrayList11.size() + this.v0;
                    this.v0 = size42;
                    this.G = size42;
                }
            } else {
                arrayList4 = arrayList21;
                if (i21 == 0 || i21 == 12 || i21 == 9 || i21 == 10) {
                    rx6 d02 = rx6.d0(i20);
                    Long[] lArr = d02.G0;
                    ArrayList[] arrayListArr = d02.F0;
                    if (!d02.H0[0]) {
                        d02.N(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        d02.N(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    TLRPC.TL_messages_stickerSet n0 = rx6.d0(i20).n0((i21 == 0 || i21 == 12) ? new TLRPC.TL_inputStickerSetEmojiDefaultStatuses() : new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), true);
                    if (n0 != null) {
                        if (i != 0) {
                            this.v0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            R = rx6.d0(i20).R();
                        } else {
                            rx6 d03 = rx6.d0(i20);
                            Long[] lArr2 = d03.G0;
                            ArrayList[] arrayListArr2 = d03.F0;
                            if (d03.H0[i4]) {
                                i8 = i4;
                                if (arrayListArr2[i8] == null || (lArr2[i8] != null && (System.currentTimeMillis() / 1000) - lArr2[i8].longValue() > 1800)) {
                                    d03.N(i8, false);
                                }
                            } else {
                                i8 = i4;
                                d03.N(i8, true);
                            }
                            R = arrayListArr2[i8];
                        }
                        ArrayList<TLRPC.Document> arrayList28 = n0.documents;
                        if (arrayList28 != null && !arrayList28.isEmpty()) {
                            for (int i38 = 0; i38 < Math.min(7, n0.documents.size()); i38++) {
                                arrayList16.add(new an(n0.documents.get(i38), (Paint.FontMetricsInt) null));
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
                                Long h = rjc.h((TLRPC.EmojiStatus) obj);
                                if (h != null) {
                                    while (true) {
                                        if (i5 >= arrayList16.size()) {
                                            ArrayList arrayList29 = arrayList27;
                                            int i40 = size5;
                                            arrayList16.add(new an(h.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                            arrayList27 = arrayList29;
                                            size5 = i40;
                                        } else {
                                            i5 = ((an) arrayList16.get(i5)).getDocumentId() != h.longValue() ? i5 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (R != null && !R.isEmpty()) {
                            int size6 = R.size();
                            int i41 = 0;
                            while (i41 < size6) {
                                Object obj2 = R.get(i41);
                                i41++;
                                Long h2 = rjc.h((TLRPC.EmojiStatus) obj2);
                                if (h2 != null) {
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList16.add(new an(h2.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                        } else {
                                            i7 = ((an) arrayList16.get(i7)).getDocumentId() != h2.longValue() ? i7 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList16.size() <= 40 - i || this.D0) {
                            for (int i42 = 0; i42 < arrayList16.size(); i42++) {
                                arrayList14.add(Long.valueOf((((an) arrayList16.get(i42)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                        } else {
                            for (int i43 = 0; i43 < 39 - i; i43++) {
                                arrayList14.add(Long.valueOf((((an) arrayList16.get(i43)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                            arrayList14.add(Long.valueOf(((((arrayList16.size() - 40) + i) + 1) * 13) - 5531));
                            i8a i8aVar = this.H;
                            if (i8aVar != null) {
                                TextView textView = i8aVar.a;
                                StringBuilder sb = new StringBuilder("+");
                                i6 = 1;
                                sb.append((arrayList16.size() - 40) + i + 1);
                                textView.setText(sb.toString());
                            } else {
                                i6 = 1;
                            }
                            sparseIntArray11.put(this.v0, -1);
                            this.v0 += i6;
                        }
                    }
                }
            }
            arrayList22.clear();
            long j2 = 13334;
            if (i21 != 0 || i21 == 12 || i21 == 9 || i21 == 10) {
                f5b D = o5b.v(i20, false).D(getDialogId(), true);
                D.a();
                arrayList5 = new ArrayList();
                ArrayList arrayList30 = D.l;
                size = arrayList30.size();
                i9 = 0;
                while (i9 < size) {
                    Object obj3 = arrayList30.get(i9);
                    i9++;
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj3).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        arrayList5.add((TL_stars.TL_starGiftUnique) starGift);
                    }
                }
                j = 322;
                if (arrayList5.isEmpty()) {
                    int i44 = this.v0;
                    this.v0 = i44 + 1;
                    this.n = i44;
                    arrayList14.add(22L);
                    this.r = this.v0;
                    int size7 = arrayList5.size();
                    int i45 = 0;
                    while (i45 < size7) {
                        Object obj4 = arrayList5.get(i45);
                        i45++;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                        arrayList14.add(Long.valueOf((tL_starGiftUnique.id * 322) + 13334));
                        this.v0++;
                        arrayList22.add(tL_starGiftUnique);
                    }
                    this.s = this.v0;
                    this.e0.l(true);
                } else {
                    this.e0.l(false);
                }
                i10 = 13;
            } else {
                i10 = 13;
                j = 322;
            }
            if (i21 == i10) {
                String[][] strArr = uz3.e;
                for (int i46 = 0; i46 < 8; i46++) {
                    String[] strArr2 = strArr[i46];
                    int length = strArr2.length;
                    int i47 = 0;
                    while (i47 < length) {
                        arrayList4.add(strArr2[i47]);
                        long j3 = j2;
                        arrayList14.add(Long.valueOf((r10.hashCode() * j) + j3));
                        this.v0++;
                        i47++;
                        j2 = j3;
                    }
                }
            }
            ArrayList arrayList31 = this.C0;
            if (i21 != 8 && i21 != 13 && i21 != 14) {
                i15 = 0;
                while (i15 < arrayList2.size()) {
                    ArrayList arrayList32 = arrayList2;
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList32.get(i15);
                    if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null) {
                        if (i21 == 5 || i21 == 7) {
                            if (stickerSet2 != null) {
                                if (stickerSet2.text_color) {
                                    z6 = true;
                                } else {
                                    ArrayList<TLRPC.Document> arrayList33 = tL_messages_stickerSet2.documents;
                                    if (arrayList33 != null && !arrayList33.isEmpty()) {
                                        z6 = ca7.C4(tL_messages_stickerSet2.documents.get(0));
                                    }
                                }
                            }
                            z6 = false;
                        }
                        long j4 = (i21 == 10 || i21 == 9) ? 9211L : 9211L;
                        TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet2.set;
                        if ((stickerSet3.emojis || this.R) && !arrayList31.contains(Long.valueOf(stickerSet3.id))) {
                            sparseIntArray8 = sparseIntArray2;
                            sparseIntArray8.put(this.v0, arrayList19.size());
                            sparseIntArray7 = sparseIntArray;
                            sparseIntArray7.put(arrayList19.size(), this.v0);
                            this.v0++;
                            arrayList14.add(Long.valueOf((tL_messages_stickerSet2.set.id * 13) + j4));
                            m34 m34Var2 = new m34();
                            m34Var2.f = true;
                            m34Var2.g = false;
                            m34Var2.h = true;
                            if (i21 == 4) {
                                m34Var2.e = false;
                            } else {
                                m34Var2.e = !ca7.V3(tL_messages_stickerSet2);
                            }
                            m34Var2.b = tL_messages_stickerSet2.set;
                            m34Var2.c = i(tL_messages_stickerSet2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(m34Var2);
                            this.v0 = m34Var2.c.size() + this.v0;
                            for (int i48 = 0; i48 < m34Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) m34Var2.c.get(i48)).id * 13) + 3212));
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
            if (!this.R || i21 == 8 || i21 == 13) {
                arrayList6 = arrayList19;
                i11 = 14;
            } else {
                i11 = 14;
                if (i21 != 14) {
                    int i49 = 0;
                    while (i49 < arrayList23.size()) {
                        ArrayList arrayList34 = arrayList23;
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList34.get(i49);
                        TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                        int i50 = 0;
                        while (true) {
                            if (i50 < arrayList19.size()) {
                                int i51 = i50;
                                i13 = i49;
                                arrayList7 = arrayList34;
                                if (((m34) arrayList19.get(i50)).b.id == stickerSet4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    rx6Var = rx6Var2;
                                    break;
                                }
                                i50 = i51 + 1;
                                i49 = i13;
                                arrayList34 = arrayList7;
                            } else {
                                i13 = i49;
                                arrayList7 = arrayList34;
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    hashSet2 = hashSet;
                                    rx6Var = rx6Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    TLRPC.TL_messages_stickerSet m0 = rx6Var.m0(rx6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (m0 != null) {
                                        arrayList9 = m0.documents;
                                        z5 = ca7.V3(m0);
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !ca7.C4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !stickerSet.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.v0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.v0);
                                            this.v0++;
                                            arrayList14.add(Long.valueOf((stickerSet.id * 13) + 9211));
                                            m34 m34Var3 = new m34();
                                            m34Var3.d = tL_inputStickerSetID;
                                            m34Var3.f = arrayList31.contains(Long.valueOf(stickerSet.id));
                                            m34Var3.g = true;
                                            if (i21 == 4) {
                                                m34Var3.e = false;
                                            } else {
                                                m34Var3.e = !z5;
                                            }
                                            m34Var3.b = stickerSet;
                                            m34Var3.c = i(arrayList9, hashSet2);
                                            arrayList8.size();
                                            m34Var3.h = this.B0.contains(Long.valueOf(m34Var3.b.id));
                                            if (m34Var3.c.size() <= 24 || m34Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.v0 = m34Var3.c.size() + this.v0;
                                                for (int i52 = 0; i52 < m34Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) m34Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.v0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) m34Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((m34Var3.c.size() - 23) * 169) + ((stickerSet.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.v0 - 1, arrayList8.size());
                                            }
                                            if (m34Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
                                                sparseIntArray3 = sparseIntArray5;
                                                sparseIntArray6 = sparseIntArray13;
                                            } else {
                                                sparseIntArray6 = sparseIntArray13;
                                                sparseIntArray6.put(this.v0, arrayList8.size());
                                                this.v0++;
                                                sparseIntArray3 = sparseIntArray5;
                                                arrayList14.add(Long.valueOf((stickerSet.id * 13) + 3321));
                                            }
                                            arrayList10 = arrayList8;
                                            arrayList10.add(m34Var3);
                                        }
                                    } else {
                                        tL_inputStickerSetID = rx6.b0(stickerSetCovered.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    rx6Var = rx6Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                        z5 = ca7.U3(stickerSetCovered);
                                        arrayList9 = arrayList35;
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    } else {
                                        arrayList9 = null;
                                        tL_inputStickerSetID = null;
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
                        rx6Var2 = rx6Var;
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
                this.e0.p(arrayList6);
            }
            b8aVar = this.i0;
            if (z9) {
                b8aVar.setItemAnimator(null);
            } else {
                b8aVar.setItemAnimator(this.f1);
            }
            d8a d8aVar = this.q0;
            if (z3) {
                i12 = 0;
                d8aVar.f();
            } else {
                i12 = 0;
                m58.a(new a72(this, arrayList15, (byte) 6), false).c(d8aVar);
            }
            if (b8aVar.K1) {
                b8aVar.z0(i12);
                return;
            }
            return;
        }
        sparseIntArray2 = sparseIntArray9;
        this.a = -1;
        z4 = this.O0;
        if (i21 != 5) {
        }
        arrayList2 = arrayList;
        i = z4 ? 1 : 0;
        if (i != 0) {
        }
        tL_emojiList = rx6.d0(i20).O1;
        if (tL_emojiList != null) {
            i2 = 0;
            while (i2 < tL_emojiList.document_id.size()) {
            }
            while (i3 < arrayList16.size()) {
            }
        }
        if (this.P0) {
        }
        i4 = 2;
        if (i21 != 9) {
        }
        HashSet hashSet32 = new HashSet();
        hashSet32.addAll(tL_emojiList2.document_id);
        hashSet = hashSet32;
        if (this.S0 == null) {
        }
        arrayList22.clear();
        long j22 = 13334;
        if (i21 != 0) {
        }
        f5b D2 = o5b.v(i20, false).D(getDialogId(), true);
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
        ArrayList arrayList312 = this.C0;
        if (i21 != 8) {
            i15 = 0;
            while (i15 < arrayList2.size()) {
            }
        }
        SparseIntArray sparseIntArray142 = sparseIntArray;
        SparseIntArray sparseIntArray152 = sparseIntArray2;
        if (this.R) {
        }
        arrayList6 = arrayList19;
        i11 = 14;
        if (i21 != i11) {
            this.e0.p(arrayList6);
        }
        b8aVar = this.i0;
        if (z9) {
        }
        d8a d8aVar2 = this.q0;
        if (z3) {
        }
        if (b8aVar.K1) {
        }
    }

    public final void C() {
        v7a v7aVar = this.g0;
        if (v7aVar == null) {
            return;
        }
        if (this.A1) {
            v7aVar.clearAnimation();
            v7aVar.setVisibility(0);
            v7aVar.animate().translationY(0.0f).start();
            return;
        }
        b8a b8aVar = this.i0;
        if (b8aVar.getChildCount() <= 0) {
            v7aVar.setTranslationY(-am.M(52.0f));
            return;
        }
        View childAt = b8aVar.getChildAt(0);
        if (RecyclerView.S(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            v7aVar.setTranslationY(-am.M(52.0f));
        } else {
            v7aVar.setVisibility(0);
            v7aVar.setTranslationY(childAt.getY());
        }
    }

    public final void E(float f) {
        View view = this.n0;
        if (view != null) {
            float interpolation = r63.g.getInterpolation(i2f.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (m() ? -1 : 1));
        }
        n82 n82Var = this.o0;
        if (n82Var != null) {
            float a = i2f.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            n82Var.setAlpha(a);
            n82Var.setScaleX(a);
            n82Var.setScaleY(a * (m() ? -1 : 1));
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = i2f.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = i2f.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = i2f.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = i2f.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        r63 r63Var = r63.h;
        float interpolation2 = r63Var.getInterpolation(a2);
        float interpolation3 = r63Var.getInterpolation(a3);
        this.c0.setAlpha(a5);
        this.g0.setAlpha(a5);
        int i = 0;
        for (int i2 = 0; i2 < this.e0.b.getChildCount(); i2++) {
            this.e0.b.getChildAt(i2).setAlpha(a5);
        }
        if (this.p1 != null) {
            invalidate();
        }
        float f4 = 1.0f - a5;
        y7a y7aVar = this.b0;
        y7aVar.setTranslationY(am.M(-5.0f) * f4);
        if (n82Var != null) {
            n82Var.setTranslationY(am.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        y7aVar.invalidateOutline();
        if (n82Var != null) {
            n82Var.setAlpha(a5);
        }
        w7a w7aVar = this.f0;
        w7aVar.setAlpha(a5);
        w7aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = w7aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(y7aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(y7aVar.getHeight(), 2.0d) + Math.pow(y7aVar.getWidth() - pivotX, 2.0d)));
        for (int i3 = 0; i3 < this.e0.b.getChildCount(); i3++) {
            View childAt = this.e0.b.getChildAt(i3);
            if (f == 0.0f) {
                childAt.setLayerType(2, null);
            } else if (f == 1.0f) {
                childAt.setLayerType(0, null);
            }
            float width = ((childAt.getWidth() / 2.0f) + childAt.getLeft()) - pivotX;
            float height = (childAt.getHeight() / 2.0f) + childAt.getTop();
            if (m()) {
                height = getMeasuredHeight() - height;
            }
            float s = am.s(a4, (float) Math.sqrt(j10.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            b8a b8aVar = this.i0;
            if (i >= b8aVar.getChildCount()) {
                this.l0.invalidate();
                b8aVar.invalidate();
                return;
            }
            View childAt2 = b8aVar.getChildAt(i);
            if (childAt2 instanceof n8a) {
                n8a n8aVar = (n8a) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (m()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = am.s(a4, (float) Math.sqrt(j10.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                n8aVar.setAnimatedScale(s2);
            }
            i++;
        }
    }

    public boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.Q1 - this.P1) * 30);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.z0;
        h7a h7aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                am.r(h7aVar);
                am.f3(h7aVar);
                return;
            }
            return;
        }
        if (i == ru7.C0) {
            am.r(h7aVar);
            am.f3(h7aVar);
            return;
        }
        if (i == ru7.E1) {
            am.r(h7aVar);
            am.f3(h7aVar);
            return;
        }
        if (i == ru7.D0) {
            am.r(h7aVar);
            am.f3(h7aVar);
            return;
        }
        if (i != ru7.n4) {
            if (i == ru7.J3 && ((Long) objArr[0]).longValue() == djc.h(this.W).e()) {
                am.r(h7aVar);
                am.f3(h7aVar);
                return;
            }
            return;
        }
        jn0 jn0Var = new jn0((byte) 12);
        b8a b8aVar = this.i0;
        am.e0(b8aVar, jn0Var);
        if (b8aVar != null) {
            b8aVar.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        nm nmVar = this.p1;
        if (nmVar != null && (num = this.Z0) != null) {
            Rect bounds = nmVar.getBounds();
            View view = this.r1;
            float scaleY = view == null ? 1.0f : view.getScaleY();
            int alpha = this.p1.getAlpha();
            View view2 = this.r1;
            if (view2 == null) {
                bounds.height();
            } else {
                view2.getHeight();
            }
            canvas.save();
            canvas.translate(0.0f, -getTranslationY());
            this.p1.w = (int) (Math.pow(this.b0.getAlpha(), 0.25d) * alpha * this.n1);
            if (this.q1 == null) {
                this.q1 = new Rect();
            }
            float f = (scaleY <= 1.0f || scaleY >= 1.5f) ? 0 : 2;
            View view3 = this.r1;
            float intValue = num.intValue() + f;
            float centerY = (scaleY - 1.0f) * (bounds.centerY() - (view3 == null ? 0.0f : view3.getPivotY()));
            boolean m = m();
            byte b = this.e1;
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + (!m ? am.M(b) : getMeasuredHeight() - (am.M(b) / 2.0f));
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            nm nmVar2 = this.p1;
            Rect rect = this.q1;
            int i = rect.left;
            Rect rect2 = this.q1;
            nmVar2.setBounds(i, rect.top, (int) ((rect.width() / scaleY) + i), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            nm nmVar3 = this.p1;
            nmVar3.w = alpha;
            nmVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        n8a n8aVar = this.t1;
        if (n8aVar == null || this.u1 == null || n8aVar.F == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.t1.F.setAlpha((int) (this.s1 * 255.0f));
        this.t1.F.setBounds(this.u1);
        this.t1.F.setColorFilter(new PorterDuffColorFilter(vo2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
        this.t1.F.draw(canvas);
        canvas.restore();
    }

    public final long e() {
        return Math.max(300L, Math.min(45, this.Q1 - this.P1) * 25) + d() + 16;
    }

    public final void f() {
        boolean canScrollVertically = (this.H1 ? this.j0 : this.i0).canScrollVertically(1);
        if (canScrollVertically != this.x1) {
            this.x1 = canScrollVertically;
            zr8.s(this.p0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
        }
    }

    public final boolean g() {
        if (this.U) {
            return true;
        }
        ValueAnimator valueAnimator = this.W1;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public e8b getCollectionParticles() {
        e8b e8bVar = this.S1;
        if (e8bVar != null) {
            return e8bVar;
        }
        e8b e8bVar2 = new e8b(1, 8);
        this.S1 = e8bVar2;
        return e8bVar2;
    }

    public long getDialogId() {
        return djc.h(this.W).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, View view) {
        boolean z;
        int i2;
        int i3;
        Integer num;
        int i4;
        int i5;
        boolean z2;
        int i6 = this.z0.get(i);
        byte b = 1;
        Integer num2 = null;
        if (i6 >= 0) {
            ArrayList arrayList = this.N0;
            if (i6 < arrayList.size()) {
                m34 m34Var = (m34) arrayList.get(i6);
                if (m34Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.y0.get(i6);
                this.B0.add(Long.valueOf(m34Var.b.id));
                boolean z4 = m34Var.h;
                ArrayList arrayList2 = m34Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = m34Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                m34Var.h = true;
                i5 = m34Var.c.size();
                z2 = z3;
                if (i5 > i3) {
                    num = Integer.valueOf(i4 + 1 + i3);
                    num2 = Integer.valueOf(i5 - i3);
                }
                B(false, true, true);
                if (num != null || num2 == null) {
                }
                this.O1 = view;
                this.P1 = num.intValue();
                this.Q1 = num2.intValue() + num.intValue();
                this.R1 = SystemClock.elapsedRealtime();
                if (z2) {
                    post(new h34(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
                    return;
                }
                return;
            }
        }
        if (i6 != -1 || (z = this.D0)) {
            return;
        }
        int i7 = (this.a != -1 ? 1 : 0) + (this.w != -1 ? 1 : 0);
        boolean z5 = this.O0;
        int i8 = i7 + (z5 ? 1 : 0);
        ArrayList arrayList3 = this.E0;
        int size = z ? arrayList3.size() : Math.min(38 - (z5 ? 1 : 0), arrayList3.size());
        int size2 = arrayList3.size();
        this.D0 = true;
        i2 = 40;
        i3 = size;
        num = null;
        i4 = i8;
        i5 = size2;
        z2 = false;
        if (i5 > i3) {
        }
        B(false, true, true);
        if (num != null) {
        }
    }

    public final void k() {
        int i = this.a0;
        if (i != 2) {
            String k = j10.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = li7.e1().getInt(k, 0);
            if (i2 <= 3) {
                li7.e1().edit().putInt(k, i2 + 1).apply();
            }
        }
    }

    public final boolean m() {
        int i = this.a0;
        return i == 5 || i == 10 || i == 12 || i == 15;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0022, code lost:
    
        if (r13.L.contains(java.lang.Long.valueOf(r15.documentId)) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(View view, an anVar) {
        k();
        if (anVar != null) {
            int i = this.a0;
            if (i == 0 || i == 12 || i == 9 || i == 10) {
            }
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = anVar.getDocumentId();
            TLRPC.Document document = anVar.document;
            int i2 = this.W;
            if (document == null) {
                document = pm.e(i2, anVar.documentId);
            }
            if (!(view instanceof n8a)) {
                o(view, Long.valueOf(anVar.documentId), document, null, null);
                return;
            }
            final n8a n8aVar = (n8a) view;
            if (n8aVar.w == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                rx6.d0(i2).F1(tL_emojiStatus);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                o(view, Long.valueOf(anVar.documentId), document, n8aVar.w, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!F(n8aVar.w)) {
                o(view, Long.valueOf(anVar.documentId), document2, n8aVar.w, null);
                return;
            }
            final w78 w78Var = new w78((Object) this, (Object) view, (Object) anVar, (Object) document2, (Object) n8aVar, (byte) 18);
            if (this.w1 != null || this.p1 == null) {
                w78Var.run();
                return;
            }
            n8aVar.b = true;
            final Rect rect = new Rect();
            y7a y7aVar = this.b0;
            int left = y7aVar.getLeft();
            b8a b8aVar = this.i0;
            rect.set(n8aVar.getLeft() + b8aVar.getLeft() + left, n8aVar.getTop() + b8aVar.getTop() + y7aVar.getTop(), n8aVar.getRight() + b8aVar.getLeft() + y7aVar.getLeft(), n8aVar.getBottom() + b8aVar.getTop() + y7aVar.getTop());
            Drawable drawable = n8aVar.F;
            final pm m = drawable instanceof pm ? pm.m(i2, ((pm) drawable).h(), null, 7) : null;
            this.t1 = n8aVar;
            Rect rect2 = new Rect();
            this.u1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j7a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    nm nmVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float h = kq1.h(floatValue, floatValue, floatValue, 1.0f);
                    e9a e9aVar = e9a.this;
                    e9aVar.n1 = h;
                    e9aVar.s1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    am.Z1(rect, e9aVar.q1, floatValue, e9aVar.u1);
                    float scaleX = n8aVar.getScaleX() * Math.max(1.0f, e9aVar.v1.getInterpolation(i2f.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    e9aVar.u1.set((int) gp9.x(e9aVar.u1.width(), 2.0f, scaleX, r0.centerX()), (int) gp9.x(e9aVar.u1.height(), 2.0f, scaleX, e9aVar.u1.centerY()), (int) j10.B(e9aVar.u1.width(), 2.0f, scaleX, e9aVar.u1.centerX()), (int) j10.B(e9aVar.u1.height(), 2.0f, scaleX, e9aVar.u1.centerY()));
                    e9aVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        w78Var.run();
                        if (m == null || (nmVar = e9aVar.p1) == null) {
                            return;
                        }
                        nmVar.f();
                    }
                }
            });
            this.w1.addListener(new k8(this, zArr, w78Var, (byte) 11));
            this.w1.setInterpolator(r63.h);
            this.w1.setDuration(260L);
            this.w1.start();
            return;
        }
        o(view, null, null, null, null);
    }

    public abstract void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        int i = this.W;
        ru7.f(i).b(this, ru7.C0);
        ru7.f(i).b(this, ru7.z0);
        ru7.f(i).b(this, ru7.E1);
        ru7.f(i).b(this, ru7.D0);
        ru7.e().b(this, ru7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ru7.f(i).b(this, ru7.J3);
        }
        nm nmVar = this.p1;
        if (nmVar != null) {
            nmVar.n = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        ru7.f(i).n(this, ru7.C0);
        ru7.f(i).n(this, ru7.z0);
        ru7.f(i).n(this, ru7.E1);
        ru7.f(i).n(this, ru7.D0);
        ru7.e().n(this, ru7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            ru7.f(i).n(this, ru7.J3);
        }
        nm nmVar = this.p1;
        if (nmVar != null) {
            nmVar.n = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / am.M(42.0f)) * 5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            float M = am.M(324.0f);
            Point point = am.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(M, point.x * 0.95f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.min(am.M(330.0f), point.y * 0.75f), TLObject.FLAG_31));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (am.q.y * 0.35f), TLObject.FLAG_31));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(t8a t8aVar) {
        Integer num = this.a2;
        if (num != null) {
        }
        this.V1 = t8aVar;
        boolean z = this.R0;
        b8a b8aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < b8aVar.getChildCount(); i++) {
                View childAt = b8aVar.getChildAt(i);
                childAt.setScaleX(1.0f);
                childAt.setScaleY(1.0f);
            }
            return;
        }
        ValueAnimator valueAnimator = this.W1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.W1 = null;
        }
        ValueAnimator valueAnimator2 = this.X1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.X1 = null;
        }
        int i2 = this.a0;
        if (i2 == 3 || i2 == 4 || i2 == 6) {
            f();
            E(1.0f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W1 = ofFloat;
        ofFloat.addUpdateListener(new g7a(this, null == true ? 1 : 0));
        this.W1.addListener(new w29((Object) this, (byte) 15));
        h7a h7aVar = new h7a(this, null == true ? 1 : 0);
        do5.f = true;
        do5.e = true;
        do5.g = false;
        if (do5.d) {
            do5.d = false;
        }
        do5.c = h7aVar;
        ru7.e().k(ru7.l1, 512);
        this.Y1.d();
        this.W1.setDuration(800L);
        b8aVar.setLayerType(2, null);
        this.g0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        this.c0.setLayerType(2, null);
        n82 n82Var = this.o0;
        if (n82Var != null) {
            n82Var.setLayerType(2, null);
        }
        View view = this.n0;
        if (view != null) {
            view.setLayerType(2, null);
        }
        this.e0.m(true);
        E(0.0f);
    }

    public void setAnimationsEnabled(boolean z) {
        this.Q = z;
    }

    public void setBackgroundDelegate(e8a e8aVar) {
        this.V = e8aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        k91 k91Var = this.c0;
        if (z) {
            k91Var.setVisibility(0);
        } else {
            k91Var.setVisibility(8);
        }
    }

    public void setEnterAnimationInProgress(boolean z) {
        if (this.U == z) {
            return;
        }
        this.U = z;
        if (z) {
            return;
        }
        am.e0(this.i0, new jn0((byte) 25));
        int i = 0;
        while (true) {
            int childCount = this.e0.b.getChildCount();
            i14 i14Var = this.e0;
            if (i >= childCount) {
                i14Var.b.invalidate();
                return;
            }
            View childAt = i14Var.b.getChildAt(i);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            i++;
        }
    }

    public void setExpireDateHint(int i) {
        if (i <= 0) {
            return;
        }
        this.P0 = true;
        this.Q0 = Integer.valueOf(i);
        B(true, false, true);
    }

    public void setForUser(boolean z) {
        this.S = z;
        B(false, false, true);
    }

    public void setForumIconDrawable(Drawable drawable) {
        this.O = drawable;
        n8a n8aVar = this.P;
        if (n8aVar != null) {
            n8aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(c9a c9aVar) {
        this.I = c9aVar;
    }

    public void setRecentReactions(List<sc9> list) {
        this.S0 = list;
        B(false, true, true);
    }

    public void setSaveState(int i) {
        this.a2 = Integer.valueOf(i);
    }

    public void setSelected(Long l) {
        HashSet hashSet = this.L;
        hashSet.clear();
        hashSet.add(l);
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            for (int i = 0; i < b8aVar.getChildCount(); i++) {
                if (b8aVar.getChildAt(i) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i);
                    an anVar = n8aVar.e;
                    if (anVar != null) {
                        n8aVar.d(hashSet.contains(Long.valueOf(anVar.getDocumentId())), true);
                    } else {
                        n8aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            b8aVar.invalidate();
        }
    }

    public void setSelectedReaction(sc9 sc9Var) {
        this.K.clear();
        this.K.add(sc9Var);
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            for (int i = 0; i < b8aVar.getChildCount(); i++) {
                if (b8aVar.getChildAt(i) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i);
                    n8aVar.d(this.K.contains(n8aVar.y), true);
                }
            }
            b8aVar.invalidate();
        }
        r7a r7aVar = this.j0;
        if (r7aVar != null) {
            for (int i2 = 0; i2 < r7aVar.getChildCount(); i2++) {
                if (r7aVar.getChildAt(i2) instanceof n8a) {
                    n8a n8aVar2 = (n8a) r7aVar.getChildAt(i2);
                    n8aVar2.d(this.K.contains(n8aVar2.y), true);
                }
            }
            r7aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(sc9.b(str));
        }
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            for (int i2 = 0; i2 < b8aVar.getChildCount(); i2++) {
                if (b8aVar.getChildAt(i2) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i2);
                    n8aVar.d(this.K.contains(n8aVar.y), true);
                }
            }
            b8aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        s7a s7aVar = this.s0;
        View m = s7aVar.m(i);
        int K0 = s7aVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && uma.c()) {
            my3 my3Var = new my3((byte) 4, this.i0.getContext(), this);
            my3Var.a = i;
            my3Var.p = i2;
            s7aVar.v0(my3Var);
            return;
        }
        int i3 = s7aVar.K0() < i ? 0 : 1;
        n17 n17Var = this.t0;
        n17Var.b = i3;
        n17Var.d(i, i2, false, false);
    }

    @Override // bwb
    public final void updateColors() {
        int w0;
        try {
            if (!this.m1 || (w0 = jwb.w0(jwb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = w0;
            this.N.setColor(vo2.o(w0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            pm pmVar = this.X0;
            if (pmVar != null) {
                pmVar.setColorFilter(porterDuffColorFilter);
            }
            b8a b8aVar = this.i0;
            if (b8aVar != null) {
                b8aVar.invalidate();
            }
            r7a r7aVar = this.j0;
            if (r7aVar != null) {
                r7aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        h7a h7aVar = this.K1;
        if (h7aVar != null) {
            am.r(h7aVar);
            this.K1 = null;
        }
        s37 s37Var = this.L1;
        if (s37Var != null) {
            am.r(s37Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        o8a o8aVar = this.r0;
        v7a v7aVar = this.g0;
        byte b = 1;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (v7aVar != null) {
                v7aVar.d(true);
                v7aVar.c(false);
            }
            o8aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (v7aVar != null) {
                v7aVar.f.b(2);
            }
            if (!z3) {
                ArrayList arrayList = this.C1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = this.D1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = this.F1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                o8aVar.E(false);
            } else if (!str.equals(this.B1)) {
                h7a h7aVar2 = new h7a(this, b);
                this.K1 = h7aVar2;
                am.g3(h7aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = am.G0();
            if (!Arrays.equals(G0, c2)) {
                rx6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            s37 s37Var2 = new s37(this, str, z, z4, G0, (byte) 4);
            this.L1 = s37Var2;
            am.g3(s37Var2, z2 ? 425L : 0L);
            if (v7aVar != null) {
                v7aVar.f.b(2);
                v7aVar.c(z);
            }
        }
        C();
    }

    public final void w(float f) {
        ValueAnimator valueAnimator = this.j1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.j1 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0.getAlpha(), f * 0.25f);
        this.j1 = ofFloat;
        ofFloat.addUpdateListener(new g7a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(r63.f);
        this.j1.start();
    }

    public final void x(Long l, boolean z) {
        boolean z2;
        HashSet hashSet = this.L;
        if (hashSet.contains(l)) {
            hashSet.remove(l);
            z2 = false;
        } else {
            hashSet.add(l);
            z2 = true;
        }
        b8a b8aVar = this.i0;
        if (b8aVar != null) {
            for (int i = 0; i < b8aVar.getChildCount(); i++) {
                if (b8aVar.getChildAt(i) instanceof n8a) {
                    n8a n8aVar = (n8a) b8aVar.getChildAt(i);
                    an anVar = n8aVar.e;
                    if (anVar == null || anVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = n8aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            n8aVar.e(z2, z);
                        }
                    } else {
                        n8aVar.e(z2, z);
                    }
                }
            }
            b8aVar.invalidate();
        }
    }

    public final void y(nm nmVar, View view) {
        Integer num;
        this.o1 = (nmVar == null || (num = nmVar.G) == null) ? 0 : num.intValue();
        this.p1 = nmVar;
        this.r1 = view;
        if (this.J && nmVar != null) {
            nmVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        b8a b8aVar = this.i0;
        byte b = 0;
        b8aVar.setVisibility(0);
        r7a r7aVar = this.j0;
        r7aVar.setVisibility(0);
        ValueAnimator valueAnimator = this.G1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.J1;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.J1 = null;
        }
        byte b3 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G1 = ofFloat;
        ofFloat.addUpdateListener(new k7a(this, z, b));
        this.G1.addListener(new x7a(this, z, b));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(r63.h);
        this.G1.start();
        zr8.t(((View) b8aVar.getParent()).animate().translationY((this.H1 && z2) ? -am.M(36.0f) : 0.0f).setUpdateListener(new g7a(this, b3)), r63.f, 160L);
        if (this.H1 && z2) {
            r7aVar.setPadding(am.M(5.0f), am.M(54.0f), am.M(5.0f), am.M(38.0f));
        } else {
            r7aVar.setPadding(am.M(5.0f), am.M(54.0f), am.M(5.0f), am.M(38.0f));
        }
        f();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void l() {
    }

    public void p() {
    }

    public void setOnRecentClearedListener(d9a d9aVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void q(n8a n8aVar, sc9 sc9Var) {
    }

    public void setSelectedReactions(HashSet<sc9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((sc9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((sc9) arrayList.get(i)).g));
            }
        }
    }

    public e9a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ewb ewbVar, int i2) {
        this(eVar, context, z, num, i, z2, ewbVar, i2, jwb.w0(jwb.v6, ewbVar));
    }

    public e9a(e eVar, Context context, boolean z, Integer num, int i, ewb ewbVar) {
        this(eVar, context, z, num, i, true, ewbVar, 16);
    }
}
