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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class r8a extends FrameLayout implements ut7, kvb {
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
    public v7a H;
    public final ArrayList H0;
    public boolean H1;
    public p8a I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public t6a K1;
    public final HashSet L;
    public final ArrayList L0;
    public a37 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public a8a P;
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
    public n7b S1;
    public final ArrayList T;
    public a8a T0;
    public final t6a T1;
    public boolean U;
    public boolean U0;
    public final t6a U1;
    public r7a V;
    public float V0;
    public g8a V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public jm X0;
    public ValueAnimator X1;
    public g7a Y0;
    public final io Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final nvb a1;
    public Integer a2;
    public int b;
    public final l7a b0;
    public float b1;
    public int c;
    public final e91 c0;
    public float c1;
    public int d;
    public final f14[] d0;
    public final e d1;
    public int e;
    public f14 e0;
    public final byte e1;
    public int f;
    public final j7a f0;
    public final p7a f1;
    public final i7a g0;
    public int g1;
    public int h;
    public final gy8 h0;
    public boolean h1;
    public final o7a i0;
    public boolean i1;
    public final e7a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final ku l0;
    public PorterDuffColorFilter l1;
    public final gf0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final m82 o0;
    public int o1;
    public final View p0;
    public hm p1;
    public final q7a q0;
    public Rect q1;
    public int r;
    public final b8a r0;
    public View r1;
    public int s;
    public final f7a s0;
    public float s1;
    public final v07 t0;
    public a8a t1;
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
    /* JADX WARN: Removed duplicated region for block: B:120:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0429 A[EDGE_INSN: B:169:0x0429->B:170:0x0429 BREAK  A[LOOP:0: B:118:0x038d->B:153:0x0419], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r8a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, nvb nvbVar, int i2, int i3) {
        super(context);
        int i4;
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        float f2;
        e7a e7aVar;
        float f3;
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
        this.W = uic.t0;
        this.d0 = new f14[2];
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
        this.T1 = new t6a(this, (byte) 3);
        this.U1 = new t6a(this, (byte) 4);
        this.Y1 = new io((int[]) null);
        this.Z1 = new Paint();
        this.a1 = nvbVar;
        this.a0 = i11;
        this.O0 = z;
        this.d1 = eVar;
        SharedPreferences e1 = qh7.e1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.P0 = e1.getInt(sb.toString(), 0) < 3;
        this.g1 = i12;
        this.m1 = i12 == svb.w0(svb.v6, nvbVar);
        paint.setColor(svb.w0(svb.i6, nvbVar));
        paint2.setColor(qo2.o(i12, 30));
        this.l1 = new PorterDuffColorFilter(i12, PorterDuff.Mode.SRC_IN);
        this.Z0 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(t1f.b(num.intValue(), ul.M(26.0f), ul.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > ul.M(170.0f);
        setFocusableInTouchMode(true);
        byte b = 15;
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10 || i11 == 2 || i11 == 5 || i11 == 7) {
            this.e1 = i2;
            setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
            setOnTouchListener(new c7(this, b));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.n0 = view;
            Drawable mutate = getResources().getDrawable(R.drawable.shadowed_bubble1).mutate();
            qwb.x(this, mutate, svb.G8, nvbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, n0f.d(10, 10.0f, (m() ? 80 : 48) | 3, (valueOf.intValue() / ul.p) + (z6 ? -12 : 4), m() ? (byte) 0 : this.e1, 0.0f, m() ? this.e1 : (byte) 0));
        }
        e91 e91Var = new e91((Object) this, context, (Object) nvbVar, (byte) 17);
        this.c0 = e91Var;
        boolean z7 = i11 == 3 || i11 == 4;
        Integer num4 = valueOf;
        l7a l7aVar = new l7a(this, context, z7, z7, nvbVar, num4);
        Integer num5 = num4;
        nvb nvbVar2 = nvbVar;
        this.b0 = l7aVar;
        if (!z7) {
            l7aVar.setOutlineProvider(new m7a(this, num5));
            l7aVar.setClipToOutline(true);
            if (z7) {
                l7aVar.setElevation(2.0f);
            }
        }
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 10 || i11 == 2 || i11 == 5 || i11 == 15) {
            l7aVar.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        }
        l7aVar.addView(e91Var, n0f.c(-1.0f, -1));
        if (i11 == 0 || i11 == 12 || i11 == 9 || i11 == 2) {
            i4 = 7;
        } else {
            i4 = 7;
            if (i11 != 7) {
                f = 0.0f;
                addView(l7aVar, n0f.d(-1, -1.0f, yt7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
                if (num5 == null) {
                    i6 = 14;
                    m82 m82Var = new m82(context, (byte) 24);
                    this.o0 = m82Var;
                    Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
                    qwb.x(this, drawable, svb.G8, nvbVar2, PorterDuff.Mode.MULTIPLY);
                    m82Var.setBackground(drawable);
                    i5 = 3;
                    addView(m82Var, n0f.d(17, 9.0f, (m() ? 80 : 48) | 3, (num5.intValue() / ul.p) + (z6 ? -25 : 10), m() ? 0.0f : this.e1 + 5, 0.0f, m() ? this.e1 + 14 : 0.0f));
                } else {
                    i5 = 3;
                    i6 = 14;
                }
                boolean z8 = (eVar != null || i11 == i5 || i11 == 6 || i11 == 5 || i11 == i4 || i11 == 4 || i11 == 9 || i11 == 10 || !z2) ? false : true;
                i7 = 0;
                while (true) {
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
                    nvb nvbVar3 = nvbVar2;
                    int i14 = i11;
                    int i15 = i6;
                    n7a n7aVar = new n7a(this, context, nvbVar3, z4, z5, i14, z8 ? new b4a((Object) this, (Object) eVar, (byte) 5) : null, i12, i);
                    c14 c14Var = n7aVar.y;
                    if (c14Var != null) {
                        c14Var.setOnLongClickListener(new rt(this, (byte) 15));
                    }
                    n7aVar.U = false;
                    if (i14 == 4) {
                        n7aVar.setAnimatedEmojiCacheType(13);
                    } else {
                        n7aVar.setAnimatedEmojiCacheType((i14 == 0 || i14 == 12 || i14 == 2) ? 6 : 5);
                    }
                    n7aVar.O = num7 == null;
                    n7aVar.setPaddingLeft(i14 == 6 ? 10.0f : 5.0f);
                    if (i14 != i15 && i14 != 8 && i14 != 13) {
                        this.b0.addView(n7aVar, n0f.c(36.0f, -1));
                    }
                    this.d0[i13] = n7aVar;
                    i12 = i3;
                    i11 = i14;
                    i6 = i15;
                    nvbVar2 = nvbVar3;
                    i7 = i13 + 1;
                    num5 = num7;
                }
                Integer num8 = num5;
                nvb nvbVar4 = nvbVar2;
                i8 = i11;
                i9 = i6;
                f14[] f14VarArr = this.d0;
                this.e0 = f14VarArr[0];
                f14VarArr[1].setVisibility(8);
                j7a j7aVar = new j7a(context, num8, (byte) 1);
                this.f0 = j7aVar;
                qwb.h(svb.d7, nvbVar4, j7aVar);
                if (i8 != i9 || i8 == 8 || i8 == 13) {
                    f2 = 1.0f;
                } else {
                    f2 = 1.0f;
                    this.b0.addView(j7aVar, n0f.d(-1, 1.0f / ul.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
                }
                ul.V3(j7aVar, true, f2, true, false);
                o7a o7aVar = new o7a(this, context, i8);
                this.i0 = o7aVar;
                p7a p7aVar = new p7a();
                this.f1 = p7aVar;
                p7aVar.c = (short) 220;
                p7aVar.e = (short) 260;
                p7aVar.f = (short) 160;
                p7aVar.g = (short) 160;
                p7aVar.m = false;
                n63 n63Var = n63.h;
                p7aVar.i = n63Var;
                p7aVar.C = false;
                o7aVar.setItemAnimator(p7aVar);
                o7aVar.setPadding(ul.M(5.0f), ul.M(2.0f), ul.M(5.0f), ul.M(38.0f));
                q7a q7aVar = new q7a(this);
                this.q0 = q7aVar;
                o7aVar.setAdapter(q7aVar);
                f7a f7aVar = new f7a(this, (byte) 1);
                this.s0 = f7aVar;
                o7aVar.setLayoutManager(f7aVar);
                f7aVar.O = new d7a(this, (byte) 0);
                gy8 gy8Var = new gy8(context, (byte) 6);
                this.h0 = gy8Var;
                ku kuVar = new ku(this, context);
                this.l0 = kuVar;
                kuVar.addView(o7aVar, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                gy8Var.addView(kuVar, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                e7aVar = new e7a(this, context);
                this.j0 = e7aVar;
                if (e7aVar.getItemAnimator() == null) {
                    f3 = 38.0f;
                    e7aVar.getItemAnimator().n(180L);
                    e7aVar.getItemAnimator().i = n63Var;
                } else {
                    f3 = 38.0f;
                }
                TextView textView = new TextView(context);
                if (i8 != 4) {
                    textView.setText(fg6.M0(2131747891, null));
                } else if (i8 == 0 || i8 == 13 || i8 == 12 || i8 == 11 || i8 == 9 || i8 == 10) {
                    textView.setText(fg6.M0(2131747892, null));
                } else if (i8 == 1 || i8 == 2) {
                    textView.setText(fg6.M0(2131747853, null));
                } else if (i8 == i9) {
                    textView.setText(fg6.M0(2131747893, null));
                } else {
                    textView.setText(fg6.M0(2131747882, null));
                }
                textView.setTextSize(1, 14.0f);
                qwb.X(textView, svb.Df, nvbVar4);
                gf0 gf0Var = new gf0(context);
                this.m0 = gf0Var;
                FrameLayout frameLayout = new FrameLayout(context);
                this.k0 = frameLayout;
                float f4 = f2;
                frameLayout.addView(gf0Var, n0f.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, n0f.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
                frameLayout.setVisibility(8);
                frameLayout.setAlpha(0.0f);
                gy8Var.addView(frameLayout, n0f.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
                e7aVar.setPadding(ul.M(5.0f), ul.M(54.0f), ul.M(5.0f), ul.M(f3));
                b8a b8aVar = new b8a(this);
                this.r0 = b8aVar;
                e7aVar.setAdapter(b8aVar);
                f7a f7aVar2 = new f7a(this, (byte) 0);
                e7aVar.setLayoutManager(f7aVar2);
                f7aVar2.O = new d7a(this, (byte) 1);
                e7aVar.setVisibility(8);
                gy8Var.addView(e7aVar, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                this.b0.addView(gy8Var, n0f.d(-1, -1.0f, 48, 0.0f, (i8 != 8 || i8 == 13 || i8 == i9) ? 0.0f : (f4 / ul.p) + 36.0f, 0.0f, 0.0f));
                v07 v07Var = new v07(o7aVar, f7aVar);
                this.t0 = v07Var;
                v07Var.r = new jy3(this, (byte) 3);
                v07Var.n = new u6a(this);
                h7a h7aVar = new h7a(this, i8, context, nvbVar4, num);
                o7aVar.X0 = h7aVar;
                qy4 qy4Var = (qy4) o7aVar.L1.b;
                qy4Var.t = true;
                qy4Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                e7aVar.X0 = h7aVar;
                qy4 qy4Var2 = (qy4) e7aVar.L1.b;
                qy4Var2.t = true;
                qy4Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                x2a x2aVar = new x2a(this, i8, (byte) 1);
                o7aVar.setOnItemClickListener(x2aVar);
                e7aVar.setOnItemClickListener(x2aVar);
                i7a i7aVar = new i7a(this, context, z2);
                this.g0 = i7aVar;
                i7aVar.setTranslationY(-ul.M(52.0f));
                i7aVar.setVisibility(4);
                gy8Var.addView(i7aVar, n0f.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
                j7a j7aVar2 = new j7a(context, num8, (byte) 0);
                Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
                int i16 = svb.G8;
                mwb K = qwb.K(0.8f, i16);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                qwb.k(j7aVar2, drawable2, K.a, -1, 2, K.d, nvbVar, mode);
                j7aVar2.setBackground(drawable2);
                j7aVar2.setAlpha(0.0f);
                this.b0.addView(j7aVar2, n0f.d(-1, 20.0f, 55, 0.0f, (f4 / ul.p) + 36.0f, 0.0f, 0.0f));
                View view2 = new View(context);
                this.p0 = view2;
                Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
                qwb.x(this, drawable3, i16, nvbVar, mode);
                if (i == i9) {
                    view2.setBackground(drawable3);
                }
                view2.setAlpha(0.0f);
                this.b0.addView(view2, n0f.e(-1, 20, 87));
                View view3 = new View(context);
                this.u0 = view3;
                view3.setAlpha(0.0f);
                view3.setBackgroundColor(-16777216);
                this.b0.addView(view3, n0f.c(-1.0f, -1));
                int i17 = this.W;
                yw6.d0(i17);
                yw6.d0(i17).D(5);
                if (i != i9) {
                    qh7.s1(this.W).E0();
                } else if (i == 1 || i == 11 || i == 2 || i == 6 || i == 13) {
                    yw6.d0(i17).C();
                } else if (i == 9 || i == 10) {
                    if (qh7.s1(i17).a4.getBoolean("resetemojipacks", true)) {
                        yw6.d0(i17).c1(5, false, false);
                        qh7.s1(i17).a4.edit().putBoolean("resetemojipacks", false).commit();
                    }
                    yw6.d0(i17).N(2, false);
                    yw6.d0(i17).a1();
                    yw6.d0(i17).n0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
                } else if (i == 0 || i == 12) {
                    yw6.d0(i17).N(0, true);
                    yw6.d0(i17).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
                } else if (i == 3) {
                    yw6.d0(i17).x();
                } else if (i == 4) {
                    yw6.d0(i17).Y0(false, true, false, 0);
                    yw6.d0(i17).D(0);
                }
                this.W0.m0(7);
                i10 = this.a0;
                if (i10 != 3 || i10 == 4 || i10 == 6) {
                    z3 = true;
                } else {
                    uy2 uy2Var = rr5.z().p;
                    if (((CountDownLatch) uy2Var.c) == null) {
                        z3 = true;
                        uy2Var.c = new CountDownLatch(1);
                    } else {
                        z3 = true;
                    }
                    an5.g = z3;
                }
                B(z3, false, z3);
            }
        }
        f = this.e1 + 6;
        addView(l7aVar, n0f.d(-1, -1.0f, yt7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
        if (num5 == null) {
        }
        if (eVar != null) {
        }
        i7 = 0;
        while (true) {
            if (i7 < 2) {
            }
            this.d0[i13] = n7aVar;
            i12 = i3;
            i11 = i14;
            i6 = i15;
            nvbVar2 = nvbVar3;
            i7 = i13 + 1;
            num5 = num7;
        }
        Integer num82 = num5;
        nvb nvbVar42 = nvbVar2;
        i8 = i11;
        i9 = i6;
        f14[] f14VarArr2 = this.d0;
        this.e0 = f14VarArr2[0];
        f14VarArr2[1].setVisibility(8);
        j7a j7aVar3 = new j7a(context, num82, (byte) 1);
        this.f0 = j7aVar3;
        qwb.h(svb.d7, nvbVar42, j7aVar3);
        if (i8 != i9) {
        }
        f2 = 1.0f;
        ul.V3(j7aVar3, true, f2, true, false);
        o7a o7aVar2 = new o7a(this, context, i8);
        this.i0 = o7aVar2;
        p7a p7aVar2 = new p7a();
        this.f1 = p7aVar2;
        p7aVar2.c = (short) 220;
        p7aVar2.e = (short) 260;
        p7aVar2.f = (short) 160;
        p7aVar2.g = (short) 160;
        p7aVar2.m = false;
        n63 n63Var2 = n63.h;
        p7aVar2.i = n63Var2;
        p7aVar2.C = false;
        o7aVar2.setItemAnimator(p7aVar2);
        o7aVar2.setPadding(ul.M(5.0f), ul.M(2.0f), ul.M(5.0f), ul.M(38.0f));
        q7a q7aVar2 = new q7a(this);
        this.q0 = q7aVar2;
        o7aVar2.setAdapter(q7aVar2);
        f7a f7aVar3 = new f7a(this, (byte) 1);
        this.s0 = f7aVar3;
        o7aVar2.setLayoutManager(f7aVar3);
        f7aVar3.O = new d7a(this, (byte) 0);
        gy8 gy8Var2 = new gy8(context, (byte) 6);
        this.h0 = gy8Var2;
        ku kuVar2 = new ku(this, context);
        this.l0 = kuVar2;
        kuVar2.addView(o7aVar2, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        gy8Var2.addView(kuVar2, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        e7aVar = new e7a(this, context);
        this.j0 = e7aVar;
        if (e7aVar.getItemAnimator() == null) {
        }
        TextView textView2 = new TextView(context);
        if (i8 != 4) {
        }
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.Df, nvbVar42);
        gf0 gf0Var2 = new gf0(context);
        this.m0 = gf0Var2;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k0 = frameLayout2;
        float f42 = f2;
        frameLayout2.addView(gf0Var2, n0f.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout2.addView(textView2, n0f.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        frameLayout2.setAlpha(0.0f);
        gy8Var2.addView(frameLayout2, n0f.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        e7aVar.setPadding(ul.M(5.0f), ul.M(54.0f), ul.M(5.0f), ul.M(f3));
        b8a b8aVar2 = new b8a(this);
        this.r0 = b8aVar2;
        e7aVar.setAdapter(b8aVar2);
        f7a f7aVar22 = new f7a(this, (byte) 0);
        e7aVar.setLayoutManager(f7aVar22);
        f7aVar22.O = new d7a(this, (byte) 1);
        e7aVar.setVisibility(8);
        gy8Var2.addView(e7aVar, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.addView(gy8Var2, n0f.d(-1, -1.0f, 48, 0.0f, (i8 != 8 || i8 == 13 || i8 == i9) ? 0.0f : (f42 / ul.p) + 36.0f, 0.0f, 0.0f));
        v07 v07Var2 = new v07(o7aVar2, f7aVar3);
        this.t0 = v07Var2;
        v07Var2.r = new jy3(this, (byte) 3);
        v07Var2.n = new u6a(this);
        h7a h7aVar2 = new h7a(this, i8, context, nvbVar42, num);
        o7aVar2.X0 = h7aVar2;
        qy4 qy4Var3 = (qy4) o7aVar2.L1.b;
        qy4Var3.t = true;
        qy4Var3.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        e7aVar.X0 = h7aVar2;
        qy4 qy4Var22 = (qy4) e7aVar.L1.b;
        qy4Var22.t = true;
        qy4Var22.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        x2a x2aVar2 = new x2a(this, i8, (byte) 1);
        o7aVar2.setOnItemClickListener(x2aVar2);
        e7aVar.setOnItemClickListener(x2aVar2);
        i7a i7aVar2 = new i7a(this, context, z2);
        this.g0 = i7aVar2;
        i7aVar2.setTranslationY(-ul.M(52.0f));
        i7aVar2.setVisibility(4);
        gy8Var2.addView(i7aVar2, n0f.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        j7a j7aVar22 = new j7a(context, num82, (byte) 0);
        Drawable drawable22 = getResources().getDrawable(R.drawable.gradient_top);
        int i162 = svb.G8;
        mwb K2 = qwb.K(0.8f, i162);
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        qwb.k(j7aVar22, drawable22, K2.a, -1, 2, K2.d, nvbVar, mode2);
        j7aVar22.setBackground(drawable22);
        j7aVar22.setAlpha(0.0f);
        this.b0.addView(j7aVar22, n0f.d(-1, 20.0f, 55, 0.0f, (f42 / ul.p) + 36.0f, 0.0f, 0.0f));
        View view22 = new View(context);
        this.p0 = view22;
        Drawable drawable32 = getResources().getDrawable(R.drawable.gradient_bottom);
        qwb.x(this, drawable32, i162, nvbVar, mode2);
        if (i == i9) {
        }
        view22.setAlpha(0.0f);
        this.b0.addView(view22, n0f.e(-1, 20, 87));
        View view32 = new View(context);
        this.u0 = view32;
        view32.setAlpha(0.0f);
        view32.setBackgroundColor(-16777216);
        this.b0.addView(view32, n0f.c(-1.0f, -1));
        int i172 = this.W;
        yw6.d0(i172);
        yw6.d0(i172).D(5);
        if (i != i9) {
        }
        this.W0.m0(7);
        i10 = this.a0;
        if (i10 != 3) {
        }
        z3 = true;
        B(z3, false, z3);
    }

    public static void D(int i, gf0 gf0Var) {
        List list;
        sr5 b;
        String str;
        if (gf0Var != null) {
            ArrayList arrayList = new ArrayList(yw6.d0(i).t0[1]);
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
                        if (document2 != null && list.contains(k97.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(yw6.d0(i).t0(5));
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
                            if (document3 != null && list.contains(k97.V(document3, null, null))) {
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
                xnb d = sr3.d(document.thumbs, svb.m6, 0.2f, false);
                TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = sr5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && k97.L2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = sr5.b(document);
                    str = "36_36";
                }
                gf0Var.setLayerNum(7);
                gf0Var.setRoundRadius(ul.M(4.0f));
                gf0Var.k(b, str, sr5.c(x, document), "36_36", d, document);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return jm.f();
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
                e = f10.e(a.b, R.drawable.msg_filled_blocked);
                this.k1 = e;
            } else {
                e = f10.e(a.b, R.drawable.msg_settings_premium);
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
        String c = yx3.c(str);
        int i = 0;
        while (true) {
            if (i >= tL_messages_stickerSet.packs.size()) {
                j = 0;
                break;
            }
            if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(yx3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
        yw6.d0(i);
        zArr[i] = true;
        yw6.d0(i).D(5);
        yw6.d0(i).N(0, true);
        yw6.d0(i).C();
        yw6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        yw6.d0(i).R();
        yw6.d0(i).x();
        jab.G3.c(i, 1, new ji3(i, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigReactionAnimatedEmoji(jm jmVar) {
        jm jmVar2;
        if (!this.J || (jmVar2 = this.X0) == jmVar) {
            return;
        }
        if (jmVar2 != null) {
            jmVar2.o(this);
        }
        this.X0 = jmVar;
        if (jmVar != null) {
            jmVar.setColorFilter(this.l1);
            this.X0.b(this);
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < o7aVar.getChildCount(); i2++) {
                if (o7aVar.getChildAt(i2) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i2);
                    um umVar = a8aVar.e;
                    if (umVar == null || umVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = a8aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            a8aVar.f();
                        }
                    } else {
                        a8aVar.f();
                    }
                    z = true;
                }
            }
            o7aVar.invalidate();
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
            q7a q7aVar = this.q0;
            if (q7aVar != null) {
                q7aVar.g(i);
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
        o7a o7aVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        yw6 yw6Var;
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
        yw6 d0 = yw6.d0(i20);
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
        yw6 yw6Var2 = d0;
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
                tL_emojiList = yw6.d0(i20).O1;
                if (tL_emojiList != null && (arrayList3 = tL_emojiList.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < tL_emojiList.document_id.size()) {
                        arrayList16.add(new um(tL_emojiList.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        tL_emojiList = tL_emojiList;
                    }
                    for (i3 = 0; i3 < arrayList16.size(); i3++) {
                        arrayList14.add(Long.valueOf((((um) arrayList16.get(i3)).getDocumentId() * 13) + 43223));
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
                    ArrayList arrayList24 = yw6.d0(i20).n;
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
                    String str = uic.h(i20).f0;
                    if (str != null) {
                        TLRPC.TL_messages_stickerSet q0 = yw6.d0(i20).q0(str);
                        tL_messages_stickerSet = q0 == null ? yw6.d0(i20).o0(str) : q0;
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
                                arrayList16.add(new um(tL_messages_stickerSet.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                tL_messages_stickerSet = tL_messages_stickerSet;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((um) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.v0++;
                        }
                    }
                }
            } else if (this.R) {
                arrayList20.addAll(yw6.d0(i20).g0[0]);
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
                TLRPC.TL_emojiList tL_emojiList3 = this.S ? yw6.d0(i20).M1 : yw6.d0(i20).N1;
                if (tL_emojiList3 != null && (arrayList12 = tL_emojiList3.document_id) != null && !arrayList12.isEmpty()) {
                    k34 k34Var = new k34();
                    k34Var.f = true;
                    k34Var.g = false;
                    k34Var.h = true;
                    k34Var.e = true;
                    k34Var.b = new TLRPC.TL_stickerSet();
                    k34Var.a = tL_emojiList3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(k34Var);
                    int i30 = 0;
                    while (i30 < tL_emojiList3.document_id.size()) {
                        arrayList16.add(new um(tL_emojiList3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        tL_emojiList3 = tL_emojiList3;
                    }
                    for (int i31 = 0; i31 < arrayList16.size(); i31++) {
                        arrayList14.add(Long.valueOf((((um) arrayList16.get(i31)).getDocumentId() * 13) + 43223));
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
            if ((i21 != 9 || i21 == 10) && (tL_emojiList2 = yw6.d0(i20).P1) != null) {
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
                        if (((wb9) arrayList26.get(i33)).e) {
                            arrayList11.add((wb9) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((wb9) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((wb9) arrayList17.get(i16)).hashCode() * 13) - 5632));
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
                                if (((wb9) arrayList26.get(i18)).g != 0) {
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
                            } else if (uic.h(i20).p()) {
                                int i36 = this.v0;
                                this.v0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.v0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((wb9) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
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
                            arrayList14.add(Long.valueOf(((wb9) arrayList11.get(i17)).c * 19));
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
                    yw6 d02 = yw6.d0(i20);
                    Long[] lArr = d02.G0;
                    ArrayList[] arrayListArr = d02.F0;
                    if (!d02.H0[0]) {
                        d02.N(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        d02.N(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    TLRPC.TL_messages_stickerSet n0 = yw6.d0(i20).n0((i21 == 0 || i21 == 12) ? new TLRPC.TL_inputStickerSetEmojiDefaultStatuses() : new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), true);
                    if (n0 != null) {
                        if (i != 0) {
                            this.v0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            R = yw6.d0(i20).R();
                        } else {
                            yw6 d03 = yw6.d0(i20);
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
                                arrayList16.add(new um(n0.documents.get(i38), (Paint.FontMetricsInt) null));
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
                                Long h = ijc.h((TLRPC.EmojiStatus) obj);
                                if (h != null) {
                                    while (true) {
                                        if (i5 >= arrayList16.size()) {
                                            ArrayList arrayList29 = arrayList27;
                                            int i40 = size5;
                                            arrayList16.add(new um(h.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                            arrayList27 = arrayList29;
                                            size5 = i40;
                                        } else {
                                            i5 = ((um) arrayList16.get(i5)).getDocumentId() != h.longValue() ? i5 + 1 : 0;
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
                                Long h2 = ijc.h((TLRPC.EmojiStatus) obj2);
                                if (h2 != null) {
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList16.add(new um(h2.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                        } else {
                                            i7 = ((um) arrayList16.get(i7)).getDocumentId() != h2.longValue() ? i7 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList16.size() <= 40 - i || this.D0) {
                            for (int i42 = 0; i42 < arrayList16.size(); i42++) {
                                arrayList14.add(Long.valueOf((((um) arrayList16.get(i42)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                        } else {
                            for (int i43 = 0; i43 < 39 - i; i43++) {
                                arrayList14.add(Long.valueOf((((um) arrayList16.get(i43)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                            arrayList14.add(Long.valueOf(((((arrayList16.size() - 40) + i) + 1) * 13) - 5531));
                            v7a v7aVar = this.H;
                            if (v7aVar != null) {
                                TextView textView = v7aVar.a;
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
                o4b D = x4b.v(i20, false).D(getDialogId(), true);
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
                String[][] strArr = sz3.f;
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
                                        z6 = k97.C4(tL_messages_stickerSet2.documents.get(0));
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
                            k34 k34Var2 = new k34();
                            k34Var2.f = true;
                            k34Var2.g = false;
                            k34Var2.h = true;
                            if (i21 == 4) {
                                k34Var2.e = false;
                            } else {
                                k34Var2.e = !k97.V3(tL_messages_stickerSet2);
                            }
                            k34Var2.b = tL_messages_stickerSet2.set;
                            k34Var2.c = i(tL_messages_stickerSet2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(k34Var2);
                            this.v0 = k34Var2.c.size() + this.v0;
                            for (int i48 = 0; i48 < k34Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) k34Var2.c.get(i48)).id * 13) + 3212));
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
                                if (((k34) arrayList19.get(i50)).b.id == stickerSet4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    yw6Var = yw6Var2;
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
                                    yw6Var = yw6Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    TLRPC.TL_messages_stickerSet m0 = yw6Var.m0(yw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (m0 != null) {
                                        arrayList9 = m0.documents;
                                        z5 = k97.V3(m0);
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !k97.C4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !stickerSet.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.v0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.v0);
                                            this.v0++;
                                            arrayList14.add(Long.valueOf((stickerSet.id * 13) + 9211));
                                            k34 k34Var3 = new k34();
                                            k34Var3.d = tL_inputStickerSetID;
                                            k34Var3.f = arrayList31.contains(Long.valueOf(stickerSet.id));
                                            k34Var3.g = true;
                                            if (i21 == 4) {
                                                k34Var3.e = false;
                                            } else {
                                                k34Var3.e = !z5;
                                            }
                                            k34Var3.b = stickerSet;
                                            k34Var3.c = i(arrayList9, hashSet2);
                                            arrayList8.size();
                                            k34Var3.h = this.B0.contains(Long.valueOf(k34Var3.b.id));
                                            if (k34Var3.c.size() <= 24 || k34Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.v0 = k34Var3.c.size() + this.v0;
                                                for (int i52 = 0; i52 < k34Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) k34Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.v0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) k34Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((k34Var3.c.size() - 23) * 169) + ((stickerSet.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.v0 - 1, arrayList8.size());
                                            }
                                            if (k34Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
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
                                            arrayList10.add(k34Var3);
                                        }
                                    } else {
                                        tL_inputStickerSetID = yw6.b0(stickerSetCovered.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    yw6Var = yw6Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                        z5 = k97.U3(stickerSetCovered);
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
                        yw6Var2 = yw6Var;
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
            o7aVar = this.i0;
            if (z9) {
                o7aVar.setItemAnimator(null);
            } else {
                o7aVar.setItemAnimator(this.f1);
            }
            q7a q7aVar = this.q0;
            if (z3) {
                i12 = 0;
                q7aVar.f();
            } else {
                i12 = 0;
                p48.a(new z62(this, arrayList15, (byte) 5), false).c(q7aVar);
            }
            if (o7aVar.K1) {
                o7aVar.z0(i12);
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
        tL_emojiList = yw6.d0(i20).O1;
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
        o4b D2 = x4b.v(i20, false).D(getDialogId(), true);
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
        o7aVar = this.i0;
        if (z9) {
        }
        q7a q7aVar2 = this.q0;
        if (z3) {
        }
        if (o7aVar.K1) {
        }
    }

    public final void C() {
        i7a i7aVar = this.g0;
        if (i7aVar == null) {
            return;
        }
        if (this.A1) {
            i7aVar.clearAnimation();
            i7aVar.setVisibility(0);
            i7aVar.animate().translationY(0.0f).start();
            return;
        }
        o7a o7aVar = this.i0;
        if (o7aVar.getChildCount() <= 0) {
            i7aVar.setTranslationY(-ul.M(52.0f));
            return;
        }
        View childAt = o7aVar.getChildAt(0);
        if (RecyclerView.S(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            i7aVar.setTranslationY(-ul.M(52.0f));
        } else {
            i7aVar.setVisibility(0);
            i7aVar.setTranslationY(childAt.getY());
        }
    }

    public final void E(float f) {
        View view = this.n0;
        if (view != null) {
            float interpolation = n63.g.getInterpolation(t1f.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (m() ? -1 : 1));
        }
        m82 m82Var = this.o0;
        if (m82Var != null) {
            float a = t1f.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            m82Var.setAlpha(a);
            m82Var.setScaleX(a);
            m82Var.setScaleY(a * (m() ? -1 : 1));
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = t1f.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = t1f.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = t1f.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = t1f.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        n63 n63Var = n63.h;
        float interpolation2 = n63Var.getInterpolation(a2);
        float interpolation3 = n63Var.getInterpolation(a3);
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
        l7a l7aVar = this.b0;
        l7aVar.setTranslationY(ul.M(-5.0f) * f4);
        if (m82Var != null) {
            m82Var.setTranslationY(ul.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        l7aVar.invalidateOutline();
        if (m82Var != null) {
            m82Var.setAlpha(a5);
        }
        j7a j7aVar = this.f0;
        j7aVar.setAlpha(a5);
        j7aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = j7aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(l7aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(l7aVar.getHeight(), 2.0d) + Math.pow(l7aVar.getWidth() - pivotX, 2.0d)));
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
            float s = ul.s(a4, (float) Math.sqrt(f10.x(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            o7a o7aVar = this.i0;
            if (i >= o7aVar.getChildCount()) {
                this.l0.invalidate();
                o7aVar.invalidate();
                return;
            }
            View childAt2 = o7aVar.getChildAt(i);
            if (childAt2 instanceof a8a) {
                a8a a8aVar = (a8a) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (m()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = ul.s(a4, (float) Math.sqrt(f10.x(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                a8aVar.setAnimatedScale(s2);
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

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.z0;
        t6a t6aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                ul.r(t6aVar);
                ul.e3(t6aVar);
                return;
            }
            return;
        }
        if (i == yt7.C0) {
            ul.r(t6aVar);
            ul.e3(t6aVar);
            return;
        }
        if (i == yt7.E1) {
            ul.r(t6aVar);
            ul.e3(t6aVar);
            return;
        }
        if (i == yt7.D0) {
            ul.r(t6aVar);
            ul.e3(t6aVar);
            return;
        }
        if (i != yt7.n4) {
            if (i == yt7.J3 && ((Long) objArr[0]).longValue() == uic.h(this.W).e()) {
                ul.r(t6aVar);
                ul.e3(t6aVar);
                return;
            }
            return;
        }
        en0 en0Var = new en0((byte) 12);
        o7a o7aVar = this.i0;
        ul.e0(o7aVar, en0Var);
        if (o7aVar != null) {
            o7aVar.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        hm hmVar = this.p1;
        if (hmVar != null && (num = this.Z0) != null) {
            Rect bounds = hmVar.getBounds();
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
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + (!m ? ul.M(b) : getMeasuredHeight() - (ul.M(b) / 2.0f));
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            hm hmVar2 = this.p1;
            Rect rect = this.q1;
            int i = rect.left;
            Rect rect2 = this.q1;
            hmVar2.setBounds(i, rect.top, (int) ((rect.width() / scaleY) + i), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            hm hmVar3 = this.p1;
            hmVar3.w = alpha;
            hmVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        a8a a8aVar = this.t1;
        if (a8aVar == null || this.u1 == null || a8aVar.F == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.t1.F.setAlpha((int) (this.s1 * 255.0f));
        this.t1.F.setBounds(this.u1);
        this.t1.F.setColorFilter(new PorterDuffColorFilter(qo2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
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
            er8.s(this.p0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
        }
    }

    public final boolean g() {
        if (this.U) {
            return true;
        }
        ValueAnimator valueAnimator = this.W1;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public n7b getCollectionParticles() {
        n7b n7bVar = this.S1;
        if (n7bVar != null) {
            return n7bVar;
        }
        n7b n7bVar2 = new n7b(1, 8);
        this.S1 = n7bVar2;
        return n7bVar2;
    }

    public long getDialogId() {
        return uic.h(this.W).e();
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
                k34 k34Var = (k34) arrayList.get(i6);
                if (k34Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.y0.get(i6);
                this.B0.add(Long.valueOf(k34Var.b.id));
                boolean z4 = k34Var.h;
                ArrayList arrayList2 = k34Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = k34Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                k34Var.h = true;
                i5 = k34Var.c.size();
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
                    post(new f34(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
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
            String k = f10.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = qh7.e1().getInt(k, 0);
            if (i2 <= 3) {
                qh7.e1().edit().putInt(k, i2 + 1).apply();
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
    public final void n(View view, um umVar) {
        k();
        if (umVar != null) {
            int i = this.a0;
            if (i == 0 || i == 12 || i == 9 || i == 10) {
            }
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = umVar.getDocumentId();
            TLRPC.Document document = umVar.document;
            int i2 = this.W;
            if (document == null) {
                document = jm.e(i2, umVar.documentId);
            }
            if (!(view instanceof a8a)) {
                o(view, Long.valueOf(umVar.documentId), document, null, null);
                return;
            }
            final a8a a8aVar = (a8a) view;
            if (a8aVar.w == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                yw6.d0(i2).F1(tL_emojiStatus);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                o(view, Long.valueOf(umVar.documentId), document, a8aVar.w, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!F(a8aVar.w)) {
                o(view, Long.valueOf(umVar.documentId), document2, a8aVar.w, null);
                return;
            }
            final rv7 rv7Var = new rv7(this, view, umVar, document2, a8aVar, (byte) 18);
            if (this.w1 != null || this.p1 == null) {
                rv7Var.run();
                return;
            }
            a8aVar.b = true;
            final Rect rect = new Rect();
            l7a l7aVar = this.b0;
            int left = l7aVar.getLeft();
            o7a o7aVar = this.i0;
            rect.set(a8aVar.getLeft() + o7aVar.getLeft() + left, a8aVar.getTop() + o7aVar.getTop() + l7aVar.getTop(), a8aVar.getRight() + o7aVar.getLeft() + l7aVar.getLeft(), a8aVar.getBottom() + o7aVar.getTop() + l7aVar.getTop());
            Drawable drawable = a8aVar.F;
            final jm m = drawable instanceof jm ? jm.m(i2, ((jm) drawable).h(), null, 7) : null;
            this.t1 = a8aVar;
            Rect rect2 = new Rect();
            this.u1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v6a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    hm hmVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float h = iq1.h(floatValue, floatValue, floatValue, 1.0f);
                    r8a r8aVar = r8a.this;
                    r8aVar.n1 = h;
                    r8aVar.s1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    ul.Y1(rect, r8aVar.q1, floatValue, r8aVar.u1);
                    float scaleX = a8aVar.getScaleX() * Math.max(1.0f, r8aVar.v1.getInterpolation(t1f.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    r8aVar.u1.set((int) to9.x(r8aVar.u1.width(), 2.0f, scaleX, r0.centerX()), (int) to9.x(r8aVar.u1.height(), 2.0f, scaleX, r8aVar.u1.centerY()), (int) f10.B(r8aVar.u1.width(), 2.0f, scaleX, r8aVar.u1.centerX()), (int) f10.B(r8aVar.u1.height(), 2.0f, scaleX, r8aVar.u1.centerY()));
                    r8aVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        rv7Var.run();
                        if (m == null || (hmVar = r8aVar.p1) == null) {
                            return;
                        }
                        hmVar.f();
                    }
                }
            });
            this.w1.addListener(new k8(this, zArr, rv7Var, (byte) 11));
            this.w1.setInterpolator(n63.h);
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
        yt7.f(i).b(this, yt7.C0);
        yt7.f(i).b(this, yt7.z0);
        yt7.f(i).b(this, yt7.E1);
        yt7.f(i).b(this, yt7.D0);
        yt7.e().b(this, yt7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            yt7.f(i).b(this, yt7.J3);
        }
        hm hmVar = this.p1;
        if (hmVar != null) {
            hmVar.n = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        yt7.f(i).n(this, yt7.C0);
        yt7.f(i).n(this, yt7.z0);
        yt7.f(i).n(this, yt7.E1);
        yt7.f(i).n(this, yt7.D0);
        yt7.e().n(this, yt7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            yt7.f(i).n(this, yt7.J3);
        }
        hm hmVar = this.p1;
        if (hmVar != null) {
            hmVar.n = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / ul.M(42.0f)) * 5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            float M = ul.M(324.0f);
            Point point = ul.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(M, point.x * 0.95f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.min(ul.M(330.0f), point.y * 0.75f), TLObject.FLAG_31));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (ul.q.y * 0.35f), TLObject.FLAG_31));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(g8a g8aVar) {
        Integer num = this.a2;
        if (num != null) {
        }
        this.V1 = g8aVar;
        boolean z = this.R0;
        o7a o7aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < o7aVar.getChildCount(); i++) {
                View childAt = o7aVar.getChildAt(i);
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
        ofFloat.addUpdateListener(new s6a(this, null == true ? 1 : 0));
        this.W1.addListener(new g59((Object) this, (byte) 13));
        t6a t6aVar = new t6a(this, null == true ? 1 : 0);
        an5.f = true;
        an5.e = true;
        an5.g = false;
        if (an5.d) {
            an5.d = false;
        }
        an5.c = t6aVar;
        yt7.e().k(yt7.l1, 512);
        this.Y1.d();
        this.W1.setDuration(800L);
        o7aVar.setLayerType(2, null);
        this.g0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        this.c0.setLayerType(2, null);
        m82 m82Var = this.o0;
        if (m82Var != null) {
            m82Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(r7a r7aVar) {
        this.V = r7aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        e91 e91Var = this.c0;
        if (z) {
            e91Var.setVisibility(0);
        } else {
            e91Var.setVisibility(8);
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
        ul.e0(this.i0, new en0((byte) 26));
        int i = 0;
        while (true) {
            int childCount = this.e0.b.getChildCount();
            f14 f14Var = this.e0;
            if (i >= childCount) {
                f14Var.b.invalidate();
                return;
            }
            View childAt = f14Var.b.getChildAt(i);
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
        a8a a8aVar = this.P;
        if (a8aVar != null) {
            a8aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(p8a p8aVar) {
        this.I = p8aVar;
    }

    public void setRecentReactions(List<wb9> list) {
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
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            for (int i = 0; i < o7aVar.getChildCount(); i++) {
                if (o7aVar.getChildAt(i) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i);
                    um umVar = a8aVar.e;
                    if (umVar != null) {
                        a8aVar.d(hashSet.contains(Long.valueOf(umVar.getDocumentId())), true);
                    } else {
                        a8aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            o7aVar.invalidate();
        }
    }

    public void setSelectedReaction(wb9 wb9Var) {
        this.K.clear();
        this.K.add(wb9Var);
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            for (int i = 0; i < o7aVar.getChildCount(); i++) {
                if (o7aVar.getChildAt(i) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i);
                    a8aVar.d(this.K.contains(a8aVar.y), true);
                }
            }
            o7aVar.invalidate();
        }
        e7a e7aVar = this.j0;
        if (e7aVar != null) {
            for (int i2 = 0; i2 < e7aVar.getChildCount(); i2++) {
                if (e7aVar.getChildAt(i2) instanceof a8a) {
                    a8a a8aVar2 = (a8a) e7aVar.getChildAt(i2);
                    a8aVar2.d(this.K.contains(a8aVar2.y), true);
                }
            }
            e7aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(wb9.b(str));
        }
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            for (int i2 = 0; i2 < o7aVar.getChildCount(); i2++) {
                if (o7aVar.getChildAt(i2) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i2);
                    a8aVar.d(this.K.contains(a8aVar.y), true);
                }
            }
            o7aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        f7a f7aVar = this.s0;
        View m = f7aVar.m(i);
        int K0 = f7aVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && fma.c()) {
            ky3 ky3Var = new ky3((byte) 4, this.i0.getContext(), this);
            ky3Var.a = i;
            ky3Var.p = i2;
            f7aVar.v0(ky3Var);
            return;
        }
        int i3 = f7aVar.K0() < i ? 0 : 1;
        v07 v07Var = this.t0;
        v07Var.b = i3;
        v07Var.o(i, i2, false, false);
    }

    @Override // kvb
    public final void updateColors() {
        int w0;
        try {
            if (!this.m1 || (w0 = svb.w0(svb.v6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = w0;
            this.N.setColor(qo2.o(w0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            jm jmVar = this.X0;
            if (jmVar != null) {
                jmVar.setColorFilter(porterDuffColorFilter);
            }
            o7a o7aVar = this.i0;
            if (o7aVar != null) {
                o7aVar.invalidate();
            }
            e7a e7aVar = this.j0;
            if (e7aVar != null) {
                e7aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        t6a t6aVar = this.K1;
        if (t6aVar != null) {
            ul.r(t6aVar);
            this.K1 = null;
        }
        a37 a37Var = this.L1;
        if (a37Var != null) {
            ul.r(a37Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        b8a b8aVar = this.r0;
        i7a i7aVar = this.g0;
        byte b = 1;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (i7aVar != null) {
                i7aVar.d(true);
                i7aVar.c(false);
            }
            b8aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (i7aVar != null) {
                i7aVar.f.b(2);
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
                b8aVar.E(false);
            } else if (!str.equals(this.B1)) {
                t6a t6aVar2 = new t6a(this, b);
                this.K1 = t6aVar2;
                ul.f3(t6aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = ul.G0();
            if (!Arrays.equals(G0, c2)) {
                yw6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            a37 a37Var2 = new a37(this, str, z, z4, G0, (byte) 4);
            this.L1 = a37Var2;
            ul.f3(a37Var2, z2 ? 425L : 0L);
            if (i7aVar != null) {
                i7aVar.f.b(2);
                i7aVar.c(z);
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
        ofFloat.addUpdateListener(new s6a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(n63.f);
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
        o7a o7aVar = this.i0;
        if (o7aVar != null) {
            for (int i = 0; i < o7aVar.getChildCount(); i++) {
                if (o7aVar.getChildAt(i) instanceof a8a) {
                    a8a a8aVar = (a8a) o7aVar.getChildAt(i);
                    um umVar = a8aVar.e;
                    if (umVar == null || umVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = a8aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            a8aVar.e(z2, z);
                        }
                    } else {
                        a8aVar.e(z2, z);
                    }
                }
            }
            o7aVar.invalidate();
        }
    }

    public final void y(hm hmVar, View view) {
        Integer num;
        this.o1 = (hmVar == null || (num = hmVar.G) == null) ? 0 : num.intValue();
        this.p1 = hmVar;
        this.r1 = view;
        if (this.J && hmVar != null) {
            hmVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        o7a o7aVar = this.i0;
        byte b = 0;
        o7aVar.setVisibility(0);
        e7a e7aVar = this.j0;
        e7aVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new w6a(this, z, b));
        this.G1.addListener(new k7a(this, z, b));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(n63.h);
        this.G1.start();
        er8.t(((View) o7aVar.getParent()).animate().translationY((this.H1 && z2) ? -ul.M(36.0f) : 0.0f).setUpdateListener(new s6a(this, b3)), n63.f, 160L);
        if (this.H1 && z2) {
            e7aVar.setPadding(ul.M(5.0f), ul.M(54.0f), ul.M(5.0f), ul.M(38.0f));
        } else {
            e7aVar.setPadding(ul.M(5.0f), ul.M(54.0f), ul.M(5.0f), ul.M(38.0f));
        }
        f();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void l() {
    }

    public void p() {
    }

    public void setOnRecentClearedListener(q8a q8aVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void q(a8a a8aVar, wb9 wb9Var) {
    }

    public void setSelectedReactions(HashSet<wb9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((wb9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((wb9) arrayList.get(i)).g));
            }
        }
    }

    public r8a(e eVar, Context context, boolean z, Integer num, int i, boolean z2, nvb nvbVar, int i2) {
        this(eVar, context, z, num, i, z2, nvbVar, i2, svb.w0(svb.v6, nvbVar));
    }

    public r8a(e eVar, Context context, boolean z, Integer num, int i, nvb nvbVar) {
        this(eVar, context, z, num, i, true, nvbVar, 16);
    }
}
