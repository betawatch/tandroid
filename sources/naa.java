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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class naa extends FrameLayout implements ov7, xxb {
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
    public q9a H;
    public final ArrayList H0;
    public boolean H1;
    public laa I;
    public final ArrayList I0;
    public boolean I1;
    public boolean J;
    public final ArrayList J0;
    public ValueAnimator J1;
    public HashSet K;
    public ArrayList K0;
    public p8a K1;
    public final HashSet L;
    public final ArrayList L0;
    public s47 L1;
    public final Paint M;
    public ArrayList M0;
    public boolean M1;
    public final Paint N;
    public final ArrayList N0;
    public boolean N1;
    public Drawable O;
    public final boolean O0;
    public View O1;
    public v9a P;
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
    public v9b S1;
    public final ArrayList T;
    public v9a T0;
    public final p8a T1;
    public boolean U;
    public boolean U0;
    public final p8a U1;
    public m9a V;
    public float V0;
    public baa V1;
    public final int W;
    public final ImageReceiver W0;
    public ValueAnimator W1;
    public qm X0;
    public ValueAnimator X1;
    public b9a Y0;
    public final qo Y1;
    public final Integer Z0;
    public final Paint Z1;
    public int a;
    public final int a0;
    public final ayb a1;
    public Integer a2;
    public int b;
    public final g9a b0;
    public float b1;
    public int c;
    public final n91 c0;
    public float c1;
    public int d;
    public final y14[] d0;
    public final e d1;
    public int e;
    public y14 e0;
    public final byte e1;
    public int f;
    public final e9a f0;
    public final k9a f1;
    public final d9a g0;
    public int g1;
    public int h;
    public final k09 h0;
    public boolean h1;
    public final j9a i0;
    public boolean i1;
    public final z8a j0;
    public ValueAnimator j1;
    public final FrameLayout k0;
    public Drawable k1;
    public final n7a l0;
    public PorterDuffColorFilter l1;
    public final mf0 m0;
    public final boolean m1;
    public int n;
    public final View n0;
    public float n1;
    public final n82 o0;
    public int o1;
    public final View p0;
    public om p1;
    public final l9a q0;
    public Rect q1;
    public int r;
    public final w9a r0;
    public View r1;
    public int s;
    public final a9a s0;
    public float s1;
    public final l27 t0;
    public v9a t1;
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
    /* JADX WARN: Removed duplicated region for block: B:169:0x042c A[EDGE_INSN: B:169:0x042c->B:170:0x042c BREAK  A[LOOP:0: B:118:0x038d->B:153:0x041c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public naa(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ayb aybVar, int i2, int i3) {
        super(context);
        int i4;
        float f;
        int i5;
        byte b;
        int i6;
        int i7;
        byte b3;
        float f2;
        z8a z8aVar;
        float f3;
        int i8;
        boolean z3;
        Integer num2;
        boolean z4;
        Integer num3;
        boolean z5;
        byte b4;
        uy9 uy9Var;
        int i9 = i;
        int i10 = i3;
        this.K = new HashSet();
        this.L = new HashSet();
        Paint paint = new Paint(1);
        this.M = paint;
        Paint paint2 = new Paint(1);
        this.N = paint2;
        this.T = new ArrayList();
        this.W = glc.t0;
        this.d0 = new y14[2];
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
        this.T1 = new p8a(this, (byte) 3);
        this.U1 = new p8a(this, (byte) 4);
        this.Y1 = new qo((int[]) null);
        this.Z1 = new Paint();
        this.a1 = aybVar;
        this.a0 = i9;
        this.O0 = z;
        this.d1 = eVar;
        SharedPreferences e1 = mj7.e1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i9 == 0 || i9 == 12 || i9 == 9 || i9 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.P0 = e1.getInt(sb.toString(), 0) < 3;
        this.g1 = i10;
        this.m1 = i10 == eyb.u0(eyb.p6, aybVar);
        paint.setColor(eyb.u0(eyb.c6, aybVar));
        paint2.setColor(hp2.o(i10, 30));
        this.l1 = new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN);
        this.Z0 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(o4f.b(num.intValue(), bm.M(26.0f), bm.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > bm.M(170.0f);
        setFocusableInTouchMode(true);
        byte b5 = 15;
        if (i9 == 0 || i9 == 12 || i9 == 9 || i9 == 10 || i9 == 2 || i9 == 5 || i9 == 7) {
            this.e1 = i2;
            setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            setOnTouchListener(new c7(this, b5));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.n0 = view;
            Drawable mutate = getResources().getDrawable(R.drawable.shadowed_bubble1).mutate();
            gzb.x(this, mutate, eyb.A8, aybVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, j3f.d(10, 10.0f, (m() ? 80 : 48) | 3, (valueOf.intValue() / bm.p) + (z6 ? -12 : 4), m() ? (byte) 0 : this.e1, 0.0f, m() ? this.e1 : (byte) 0));
        }
        n91 n91Var = new n91((Object) this, context, (Object) aybVar, (byte) 16);
        this.c0 = n91Var;
        boolean z7 = i9 == 3 || i9 == 4;
        Integer num4 = valueOf;
        g9a g9aVar = new g9a(this, context, z7, z7, aybVar, num4);
        Integer num5 = num4;
        ayb aybVar2 = aybVar;
        this.b0 = g9aVar;
        if (!z7) {
            g9aVar.setOutlineProvider(new h9a(this, num5));
            g9aVar.setClipToOutline(true);
            if (z7) {
                g9aVar.setElevation(2.0f);
            }
        }
        if (i9 == 0 || i9 == 12 || i9 == 9 || i9 == 10 || i9 == 2 || i9 == 5 || i9 == 15) {
            g9aVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        }
        g9aVar.addView(n91Var, j3f.c(-1.0f, -1));
        if (i9 == 0 || i9 == 12 || i9 == 9 || i9 == 2) {
            i4 = 7;
        } else {
            i4 = 7;
            if (i9 != 7) {
                f = 0.0f;
                addView(g9aVar, j3f.d(-1, -1.0f, sv7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
                if (num5 == null) {
                    n82 n82Var = new n82(context, (byte) 24);
                    this.o0 = n82Var;
                    Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
                    b = 14;
                    gzb.x(this, drawable, eyb.A8, aybVar2, PorterDuff.Mode.MULTIPLY);
                    n82Var.setBackground(drawable);
                    i5 = 3;
                    addView(n82Var, j3f.d(17, 9.0f, (m() ? 80 : 48) | 3, (num5.intValue() / bm.p) + (z6 ? -25 : 10), m() ? 0.0f : this.e1 + 5, 0.0f, m() ? this.e1 + 14 : 0.0f));
                } else {
                    i5 = 3;
                    b = 14;
                }
                boolean z8 = (eVar != null || i9 == i5 || i9 == 6 || i9 == 5 || i9 == i4 || i9 == 4 || i9 == 9 || i9 == 10 || !z2) ? false : true;
                i6 = 0;
                while (true) {
                    if (i6 < 2) {
                        break;
                    }
                    Integer num6 = num5;
                    if (i9 != 4) {
                        num2 = num6;
                        z4 = true;
                    } else {
                        num2 = num6;
                        z4 = false;
                    }
                    if (i9 == 0 || i9 == 12 || i9 == 9 || i9 == 10) {
                        num3 = num2;
                        z5 = true;
                    } else {
                        num3 = num2;
                        z5 = false;
                    }
                    if (z8) {
                        b4 = b;
                        uy9Var = new uy9(this, eVar, b4);
                    } else {
                        b4 = b;
                        uy9Var = null;
                    }
                    Integer num7 = num3;
                    int i11 = i6;
                    ayb aybVar3 = aybVar2;
                    int i12 = i9;
                    i9a i9aVar = new i9a(this, context, aybVar3, z4, z5, i12, uy9Var, i10, i);
                    v14 v14Var = i9aVar.y;
                    if (v14Var != null) {
                        v14Var.setOnLongClickListener(new yt(this, (byte) 15));
                    }
                    i9aVar.U = false;
                    if (i12 == 4) {
                        i9aVar.setAnimatedEmojiCacheType(13);
                    } else {
                        i9aVar.setAnimatedEmojiCacheType((i12 == 0 || i12 == 12 || i12 == 2) ? 6 : 5);
                    }
                    i9aVar.O = num7 == null;
                    i9aVar.setPaddingLeft(i12 == 6 ? 10.0f : 5.0f);
                    if (i12 != b4 && i12 != 8 && i12 != 13) {
                        this.b0.addView(i9aVar, j3f.c(36.0f, -1));
                    }
                    this.d0[i11] = i9aVar;
                    i10 = i3;
                    i9 = i12;
                    b = b4;
                    aybVar2 = aybVar3;
                    i6 = i11 + 1;
                    num5 = num7;
                }
                Integer num8 = num5;
                ayb aybVar4 = aybVar2;
                i7 = i9;
                b3 = b;
                y14[] y14VarArr = this.d0;
                this.e0 = y14VarArr[0];
                y14VarArr[1].setVisibility(8);
                e9a e9aVar = new e9a(context, num8, (byte) 1);
                this.f0 = e9aVar;
                gzb.h(eyb.X6, aybVar4, e9aVar);
                if (i7 != b3 || i7 == 8 || i7 == 13) {
                    f2 = 1.0f;
                } else {
                    f2 = 1.0f;
                    this.b0.addView(e9aVar, j3f.d(-1, 1.0f / bm.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
                }
                bm.W3(e9aVar, true, f2, true, false);
                j9a j9aVar = new j9a(this, context, i7);
                this.i0 = j9aVar;
                k9a k9aVar = new k9a();
                this.f1 = k9aVar;
                k9aVar.c = (short) 220;
                k9aVar.e = (short) 260;
                k9aVar.f = (short) 160;
                k9aVar.g = (short) 160;
                k9aVar.m = false;
                f73 f73Var = f73.h;
                k9aVar.i = f73Var;
                k9aVar.C = false;
                j9aVar.setItemAnimator(k9aVar);
                j9aVar.setPadding(bm.M(5.0f), bm.M(2.0f), bm.M(5.0f), bm.M(38.0f));
                l9a l9aVar = new l9a(this);
                this.q0 = l9aVar;
                j9aVar.setAdapter(l9aVar);
                a9a a9aVar = new a9a(this, (byte) 1);
                this.s0 = a9aVar;
                j9aVar.setLayoutManager(a9aVar);
                a9aVar.O = new y8a(this, (byte) 0);
                k09 k09Var = new k09(context, (byte) 6);
                this.h0 = k09Var;
                n7a n7aVar = new n7a(this, context);
                this.l0 = n7aVar;
                n7aVar.addView(j9aVar, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                k09Var.addView(n7aVar, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                z8aVar = new z8a(this, context);
                this.j0 = z8aVar;
                if (z8aVar.getItemAnimator() == null) {
                    f3 = 38.0f;
                    z8aVar.getItemAnimator().n(180L);
                    z8aVar.getItemAnimator().i = f73Var;
                } else {
                    f3 = 38.0f;
                }
                TextView textView = new TextView(context);
                if (i7 != 4) {
                    textView.setText(ii6.M0(2131747858, null));
                } else if (i7 == 0 || i7 == 13 || i7 == 12 || i7 == 11 || i7 == 9 || i7 == 10) {
                    textView.setText(ii6.M0(2131747859, null));
                } else if (i7 == 1 || i7 == 2) {
                    textView.setText(ii6.M0(2131747820, null));
                } else if (i7 == b3) {
                    textView.setText(ii6.M0(2131747860, null));
                } else {
                    textView.setText(ii6.M0(2131747849, null));
                }
                textView.setTextSize(1, 14.0f);
                gzb.X(textView, eyb.xf, aybVar4);
                mf0 mf0Var = new mf0(context);
                this.m0 = mf0Var;
                FrameLayout frameLayout = new FrameLayout(context);
                this.k0 = frameLayout;
                float f4 = f2;
                frameLayout.addView(mf0Var, j3f.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, j3f.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
                frameLayout.setVisibility(8);
                frameLayout.setAlpha(0.0f);
                k09Var.addView(frameLayout, j3f.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
                z8aVar.setPadding(bm.M(5.0f), bm.M(54.0f), bm.M(5.0f), bm.M(f3));
                w9a w9aVar = new w9a(this);
                this.r0 = w9aVar;
                z8aVar.setAdapter(w9aVar);
                a9a a9aVar2 = new a9a(this, (byte) 0);
                z8aVar.setLayoutManager(a9aVar2);
                a9aVar2.O = new y8a(this, (byte) 1);
                z8aVar.setVisibility(8);
                k09Var.addView(z8aVar, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                this.b0.addView(k09Var, j3f.d(-1, -1.0f, 48, 0.0f, (i7 != 8 || i7 == 13 || i7 == b3) ? 0.0f : (f4 / bm.p) + 36.0f, 0.0f, 0.0f));
                l27 l27Var = new l27(j9aVar, a9aVar);
                this.t0 = l27Var;
                l27Var.i = new cz3(this, (byte) 3);
                l27Var.h = new q8a(this);
                c9a c9aVar = new c9a(this, i7, context, aybVar4, num);
                j9aVar.X0 = c9aVar;
                jz4 jz4Var = (jz4) j9aVar.L1.b;
                jz4Var.t = true;
                jz4Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                z8aVar.X0 = c9aVar;
                jz4 jz4Var2 = (jz4) z8aVar.L1.b;
                jz4Var2.t = true;
                jz4Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
                t4a t4aVar = new t4a(this, i7, (byte) 1);
                j9aVar.setOnItemClickListener(t4aVar);
                z8aVar.setOnItemClickListener(t4aVar);
                d9a d9aVar = new d9a(this, context, z2);
                this.g0 = d9aVar;
                d9aVar.setTranslationY(-bm.M(52.0f));
                d9aVar.setVisibility(4);
                k09Var.addView(d9aVar, j3f.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
                e9a e9aVar2 = new e9a(context, num8, (byte) 0);
                Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
                int i13 = eyb.A8;
                czb K = gzb.K(0.8f, i13);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                gzb.k(e9aVar2, drawable2, K.a, -1, 2, K.d, aybVar, mode);
                e9aVar2.setBackground(drawable2);
                e9aVar2.setAlpha(0.0f);
                this.b0.addView(e9aVar2, j3f.d(-1, 20.0f, 55, 0.0f, (f4 / bm.p) + 36.0f, 0.0f, 0.0f));
                View view2 = new View(context);
                this.p0 = view2;
                Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
                gzb.x(this, drawable3, i13, aybVar, mode);
                if (i == b3) {
                    view2.setBackground(drawable3);
                }
                view2.setAlpha(0.0f);
                this.b0.addView(view2, j3f.e(-1, 20, 87));
                View view3 = new View(context);
                this.u0 = view3;
                view3.setAlpha(0.0f);
                view3.setBackgroundColor(-16777216);
                this.b0.addView(view3, j3f.c(-1.0f, -1));
                int i14 = this.W;
                qy6.d0(i14);
                qy6.d0(i14).D(5);
                if (i != b3) {
                    mj7.s1(this.W).E0();
                } else if (i == 1 || i == 11 || i == 2 || i == 6 || i == 13) {
                    qy6.d0(i14).C();
                } else if (i == 9 || i == 10) {
                    if (mj7.s1(i14).a4.getBoolean("resetemojipacks", true)) {
                        qy6.d0(i14).c1(5, false, false);
                        mj7.s1(i14).a4.edit().putBoolean("resetemojipacks", false).commit();
                    }
                    qy6.d0(i14).N(2, false);
                    qy6.d0(i14).a1();
                    qy6.d0(i14).n0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
                } else if (i == 0 || i == 12) {
                    qy6.d0(i14).N(0, true);
                    qy6.d0(i14).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
                } else if (i == 3) {
                    qy6.d0(i14).x();
                } else if (i == 4) {
                    qy6.d0(i14).Y0(false, true, false, 0);
                    qy6.d0(i14).D(0);
                }
                this.W0.m0(7);
                i8 = this.a0;
                if (i8 != 3 || i8 == 4 || i8 == 6) {
                    z3 = true;
                } else {
                    jz2 jz2Var = st5.z().p;
                    if (((CountDownLatch) jz2Var.c) == null) {
                        z3 = true;
                        jz2Var.c = new CountDownLatch(1);
                    } else {
                        z3 = true;
                    }
                    bp5.g = z3;
                }
                B(z3, false, z3);
            }
        }
        f = this.e1 + 6;
        addView(g9aVar, j3f.d(-1, -1.0f, sv7.D1, 0.0f, f, 0.0f, !m() ? this.e1 + 6 : 0.0f));
        if (num5 == null) {
        }
        if (eVar != null) {
        }
        i6 = 0;
        while (true) {
            if (i6 < 2) {
            }
            this.d0[i11] = i9aVar;
            i10 = i3;
            i9 = i12;
            b = b4;
            aybVar2 = aybVar3;
            i6 = i11 + 1;
            num5 = num7;
        }
        Integer num82 = num5;
        ayb aybVar42 = aybVar2;
        i7 = i9;
        b3 = b;
        y14[] y14VarArr2 = this.d0;
        this.e0 = y14VarArr2[0];
        y14VarArr2[1].setVisibility(8);
        e9a e9aVar3 = new e9a(context, num82, (byte) 1);
        this.f0 = e9aVar3;
        gzb.h(eyb.X6, aybVar42, e9aVar3);
        if (i7 != b3) {
        }
        f2 = 1.0f;
        bm.W3(e9aVar3, true, f2, true, false);
        j9a j9aVar2 = new j9a(this, context, i7);
        this.i0 = j9aVar2;
        k9a k9aVar2 = new k9a();
        this.f1 = k9aVar2;
        k9aVar2.c = (short) 220;
        k9aVar2.e = (short) 260;
        k9aVar2.f = (short) 160;
        k9aVar2.g = (short) 160;
        k9aVar2.m = false;
        f73 f73Var2 = f73.h;
        k9aVar2.i = f73Var2;
        k9aVar2.C = false;
        j9aVar2.setItemAnimator(k9aVar2);
        j9aVar2.setPadding(bm.M(5.0f), bm.M(2.0f), bm.M(5.0f), bm.M(38.0f));
        l9a l9aVar2 = new l9a(this);
        this.q0 = l9aVar2;
        j9aVar2.setAdapter(l9aVar2);
        a9a a9aVar3 = new a9a(this, (byte) 1);
        this.s0 = a9aVar3;
        j9aVar2.setLayoutManager(a9aVar3);
        a9aVar3.O = new y8a(this, (byte) 0);
        k09 k09Var2 = new k09(context, (byte) 6);
        this.h0 = k09Var2;
        n7a n7aVar2 = new n7a(this, context);
        this.l0 = n7aVar2;
        n7aVar2.addView(j9aVar2, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        k09Var2.addView(n7aVar2, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        z8aVar = new z8a(this, context);
        this.j0 = z8aVar;
        if (z8aVar.getItemAnimator() == null) {
        }
        TextView textView2 = new TextView(context);
        if (i7 != 4) {
        }
        textView2.setTextSize(1, 14.0f);
        gzb.X(textView2, eyb.xf, aybVar42);
        mf0 mf0Var2 = new mf0(context);
        this.m0 = mf0Var2;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k0 = frameLayout2;
        float f42 = f2;
        frameLayout2.addView(mf0Var2, j3f.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout2.addView(textView2, j3f.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        frameLayout2.setAlpha(0.0f);
        k09Var2.addView(frameLayout2, j3f.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        z8aVar.setPadding(bm.M(5.0f), bm.M(54.0f), bm.M(5.0f), bm.M(f3));
        w9a w9aVar2 = new w9a(this);
        this.r0 = w9aVar2;
        z8aVar.setAdapter(w9aVar2);
        a9a a9aVar22 = new a9a(this, (byte) 0);
        z8aVar.setLayoutManager(a9aVar22);
        a9aVar22.O = new y8a(this, (byte) 1);
        z8aVar.setVisibility(8);
        k09Var2.addView(z8aVar, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b0.addView(k09Var2, j3f.d(-1, -1.0f, 48, 0.0f, (i7 != 8 || i7 == 13 || i7 == b3) ? 0.0f : (f42 / bm.p) + 36.0f, 0.0f, 0.0f));
        l27 l27Var2 = new l27(j9aVar2, a9aVar3);
        this.t0 = l27Var2;
        l27Var2.i = new cz3(this, (byte) 3);
        l27Var2.h = new q8a(this);
        c9a c9aVar2 = new c9a(this, i7, context, aybVar42, num);
        j9aVar2.X0 = c9aVar2;
        jz4 jz4Var3 = (jz4) j9aVar2.L1.b;
        jz4Var3.t = true;
        jz4Var3.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        z8aVar.X0 = c9aVar2;
        jz4 jz4Var22 = (jz4) z8aVar.L1.b;
        jz4Var22.t = true;
        jz4Var22.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        t4a t4aVar2 = new t4a(this, i7, (byte) 1);
        j9aVar2.setOnItemClickListener(t4aVar2);
        z8aVar.setOnItemClickListener(t4aVar2);
        d9a d9aVar2 = new d9a(this, context, z2);
        this.g0 = d9aVar2;
        d9aVar2.setTranslationY(-bm.M(52.0f));
        d9aVar2.setVisibility(4);
        k09Var2.addView(d9aVar2, j3f.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        e9a e9aVar22 = new e9a(context, num82, (byte) 0);
        Drawable drawable22 = getResources().getDrawable(R.drawable.gradient_top);
        int i132 = eyb.A8;
        czb K2 = gzb.K(0.8f, i132);
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        gzb.k(e9aVar22, drawable22, K2.a, -1, 2, K2.d, aybVar, mode2);
        e9aVar22.setBackground(drawable22);
        e9aVar22.setAlpha(0.0f);
        this.b0.addView(e9aVar22, j3f.d(-1, 20.0f, 55, 0.0f, (f42 / bm.p) + 36.0f, 0.0f, 0.0f));
        View view22 = new View(context);
        this.p0 = view22;
        Drawable drawable32 = getResources().getDrawable(R.drawable.gradient_bottom);
        gzb.x(this, drawable32, i132, aybVar, mode2);
        if (i == b3) {
        }
        view22.setAlpha(0.0f);
        this.b0.addView(view22, j3f.e(-1, 20, 87));
        View view32 = new View(context);
        this.u0 = view32;
        view32.setAlpha(0.0f);
        view32.setBackgroundColor(-16777216);
        this.b0.addView(view32, j3f.c(-1.0f, -1));
        int i142 = this.W;
        qy6.d0(i142);
        qy6.d0(i142).D(5);
        if (i != b3) {
        }
        this.W0.m0(7);
        i8 = this.a0;
        if (i8 != 3) {
        }
        z3 = true;
        B(z3, false, z3);
    }

    public static void D(int i, mf0 mf0Var) {
        List list;
        tt5 b;
        String str;
        if (mf0Var != null) {
            ArrayList arrayList = new ArrayList(qy6.d0(i).t0[1]);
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
                        if (document2 != null && list.contains(bb7.V(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(qy6.d0(i).t0(5));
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
                            if (document3 != null && list.contains(bb7.V(document3, null, null))) {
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
                lqb d = ls3.d(document.thumbs, eyb.g6, 0.2f, false);
                TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = tt5.b(document);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && bb7.M2(document, false)) {
                        d.e = 512;
                        d.f = 512;
                    }
                    b = tt5.b(document);
                    str = "36_36";
                }
                mf0Var.setLayerNum(7);
                mf0Var.setRoundRadius(bm.M(4.0f));
                mf0Var.k(b, str, tt5.c(x, document), "36_36", d, document);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCacheType() {
        int i = 13;
        int i2 = this.a0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return qm.f();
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
                e = o40.e(a.b, R.drawable.msg_filled_blocked);
                this.k1 = e;
            } else {
                e = o40.e(a.b, R.drawable.msg_settings_premium);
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
        String c = ry3.c(str);
        int i = 0;
        while (true) {
            if (i >= tL_messages_stickerSet.packs.size()) {
                j = 0;
                break;
            }
            if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(ry3.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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
        qy6.d0(i);
        zArr[i] = true;
        qy6.d0(i).D(5);
        qy6.d0(i).N(0, true);
        qy6.d0(i).C();
        qy6.d0(i).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        qy6.d0(i).R();
        qy6.d0(i).x();
        rcb.G3.c(i, 1, new bj3(i, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigReactionAnimatedEmoji(qm qmVar) {
        qm qmVar2;
        if (!this.J || (qmVar2 = this.X0) == qmVar) {
            return;
        }
        if (qmVar2 != null) {
            qmVar2.o(this);
        }
        this.X0 = qmVar;
        if (qmVar != null) {
            qmVar.setColorFilter(this.l1);
            this.X0.b(this);
        }
    }

    public final void A(Long l) {
        this.L.remove(l);
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < j9aVar.getChildCount(); i2++) {
                if (j9aVar.getChildAt(i2) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i2);
                    bn bnVar = v9aVar.e;
                    if (bnVar == null || bnVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = v9aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            v9aVar.f();
                        }
                    } else {
                        v9aVar.f();
                    }
                    z = true;
                }
            }
            j9aVar.invalidate();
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
            l9a l9aVar = this.q0;
            if (l9aVar != null) {
                l9aVar.g(i);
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
        j9a j9aVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        qy6 qy6Var;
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
        qy6 d0 = qy6.d0(i20);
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
        qy6 qy6Var2 = d0;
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
                tL_emojiList = qy6.d0(i20).O1;
                if (tL_emojiList != null && (arrayList3 = tL_emojiList.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < tL_emojiList.document_id.size()) {
                        arrayList16.add(new bn(tL_emojiList.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        tL_emojiList = tL_emojiList;
                    }
                    for (i3 = 0; i3 < arrayList16.size(); i3++) {
                        arrayList14.add(Long.valueOf((((bn) arrayList16.get(i3)).getDocumentId() * 13) + 43223));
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
                    ArrayList arrayList24 = qy6.d0(i20).n;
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
                    String str = glc.h(i20).f0;
                    if (str != null) {
                        TLRPC.TL_messages_stickerSet q0 = qy6.d0(i20).q0(str);
                        tL_messages_stickerSet = q0 == null ? qy6.d0(i20).o0(str) : q0;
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
                                arrayList16.add(new bn(tL_messages_stickerSet.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                tL_messages_stickerSet = tL_messages_stickerSet;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((bn) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.v0++;
                        }
                    }
                }
            } else if (this.R) {
                arrayList20.addAll(qy6.d0(i20).g0[0]);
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
                TLRPC.TL_emojiList tL_emojiList3 = this.S ? qy6.d0(i20).M1 : qy6.d0(i20).N1;
                if (tL_emojiList3 != null && (arrayList12 = tL_emojiList3.document_id) != null && !arrayList12.isEmpty()) {
                    d44 d44Var = new d44();
                    d44Var.f = true;
                    d44Var.g = false;
                    d44Var.h = true;
                    d44Var.e = true;
                    d44Var.b = new TLRPC.TL_stickerSet();
                    d44Var.a = tL_emojiList3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(d44Var);
                    int i30 = 0;
                    while (i30 < tL_emojiList3.document_id.size()) {
                        arrayList16.add(new bn(tL_emojiList3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        tL_emojiList3 = tL_emojiList3;
                    }
                    for (int i31 = 0; i31 < arrayList16.size(); i31++) {
                        arrayList14.add(Long.valueOf((((bn) arrayList16.get(i31)).getDocumentId() * 13) + 43223));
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
            if ((i21 != 9 || i21 == 10) && (tL_emojiList2 = qy6.d0(i20).P1) != null) {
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
                        if (((yd9) arrayList26.get(i33)).e) {
                            arrayList11.add((yd9) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((yd9) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((yd9) arrayList17.get(i16)).hashCode() * 13) - 5632));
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
                                if (((yd9) arrayList26.get(i18)).g != 0) {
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
                            } else if (glc.h(i20).p()) {
                                int i36 = this.v0;
                                this.v0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.v0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((yd9) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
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
                            arrayList14.add(Long.valueOf(((yd9) arrayList11.get(i17)).c * 19));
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
                    qy6 d02 = qy6.d0(i20);
                    Long[] lArr = d02.G0;
                    ArrayList[] arrayListArr = d02.F0;
                    if (!d02.H0[0]) {
                        d02.N(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        d02.N(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    TLRPC.TL_messages_stickerSet n0 = qy6.d0(i20).n0((i21 == 0 || i21 == 12) ? new TLRPC.TL_inputStickerSetEmojiDefaultStatuses() : new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), true);
                    if (n0 != null) {
                        if (i != 0) {
                            this.v0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            R = qy6.d0(i20).R();
                        } else {
                            qy6 d03 = qy6.d0(i20);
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
                                arrayList16.add(new bn(n0.documents.get(i38), (Paint.FontMetricsInt) null));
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
                                Long h = tlc.h((TLRPC.EmojiStatus) obj);
                                if (h != null) {
                                    while (true) {
                                        if (i5 >= arrayList16.size()) {
                                            ArrayList arrayList29 = arrayList27;
                                            int i40 = size5;
                                            arrayList16.add(new bn(h.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                            arrayList27 = arrayList29;
                                            size5 = i40;
                                        } else {
                                            i5 = ((bn) arrayList16.get(i5)).getDocumentId() != h.longValue() ? i5 + 1 : 0;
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
                                Long h2 = tlc.h((TLRPC.EmojiStatus) obj2);
                                if (h2 != null) {
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList16.add(new bn(h2.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                        } else {
                                            i7 = ((bn) arrayList16.get(i7)).getDocumentId() != h2.longValue() ? i7 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList16.size() <= 40 - i || this.D0) {
                            for (int i42 = 0; i42 < arrayList16.size(); i42++) {
                                arrayList14.add(Long.valueOf((((bn) arrayList16.get(i42)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                        } else {
                            for (int i43 = 0; i43 < 39 - i; i43++) {
                                arrayList14.add(Long.valueOf((((bn) arrayList16.get(i43)).getDocumentId() * 13) + 43223));
                                this.v0++;
                            }
                            arrayList14.add(Long.valueOf(((((arrayList16.size() - 40) + i) + 1) * 13) - 5531));
                            q9a q9aVar = this.H;
                            if (q9aVar != null) {
                                TextView textView = q9aVar.a;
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
                v6b D = e7b.v(i20, false).D(getDialogId(), true);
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
                String[][] strArr = l04.e;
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
                                        z6 = bb7.D4(tL_messages_stickerSet2.documents.get(0));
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
                            d44 d44Var2 = new d44();
                            d44Var2.f = true;
                            d44Var2.g = false;
                            d44Var2.h = true;
                            if (i21 == 4) {
                                d44Var2.e = false;
                            } else {
                                d44Var2.e = !bb7.W3(tL_messages_stickerSet2);
                            }
                            d44Var2.b = tL_messages_stickerSet2.set;
                            d44Var2.c = i(tL_messages_stickerSet2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(d44Var2);
                            this.v0 = d44Var2.c.size() + this.v0;
                            for (int i48 = 0; i48 < d44Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) d44Var2.c.get(i48)).id * 13) + 3212));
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
                                if (((d44) arrayList19.get(i50)).b.id == stickerSet4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    qy6Var = qy6Var2;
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
                                    qy6Var = qy6Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    TLRPC.TL_messages_stickerSet m0 = qy6Var.m0(qy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (m0 != null) {
                                        arrayList9 = m0.documents;
                                        z5 = bb7.W3(m0);
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !bb7.D4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !stickerSet.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.v0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.v0);
                                            this.v0++;
                                            arrayList14.add(Long.valueOf((stickerSet.id * 13) + 9211));
                                            d44 d44Var3 = new d44();
                                            d44Var3.d = tL_inputStickerSetID;
                                            d44Var3.f = arrayList31.contains(Long.valueOf(stickerSet.id));
                                            d44Var3.g = true;
                                            if (i21 == 4) {
                                                d44Var3.e = false;
                                            } else {
                                                d44Var3.e = !z5;
                                            }
                                            d44Var3.b = stickerSet;
                                            d44Var3.c = i(arrayList9, hashSet2);
                                            arrayList8.size();
                                            d44Var3.h = this.B0.contains(Long.valueOf(d44Var3.b.id));
                                            if (d44Var3.c.size() <= 24 || d44Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.v0 = d44Var3.c.size() + this.v0;
                                                for (int i52 = 0; i52 < d44Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) d44Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.v0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) d44Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((d44Var3.c.size() - 23) * 169) + ((stickerSet.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.v0 - 1, arrayList8.size());
                                            }
                                            if (d44Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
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
                                            arrayList10.add(d44Var3);
                                        }
                                    } else {
                                        tL_inputStickerSetID = qy6.b0(stickerSetCovered.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    qy6Var = qy6Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                        z5 = bb7.V3(stickerSetCovered);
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
                        qy6Var2 = qy6Var;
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
            j9aVar = this.i0;
            if (z9) {
                j9aVar.setItemAnimator(null);
            } else {
                j9aVar.setItemAnimator(this.f1);
            }
            l9a l9aVar = this.q0;
            if (z3) {
                i12 = 0;
                l9aVar.f();
            } else {
                i12 = 0;
                r68.a(new z62(this, arrayList15, (byte) 6), false).c(l9aVar);
            }
            if (j9aVar.K1) {
                j9aVar.A0(i12);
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
        tL_emojiList = qy6.d0(i20).O1;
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
        v6b D2 = e7b.v(i20, false).D(getDialogId(), true);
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
        j9aVar = this.i0;
        if (z9) {
        }
        l9a l9aVar2 = this.q0;
        if (z3) {
        }
        if (j9aVar.K1) {
        }
    }

    public final void C() {
        d9a d9aVar = this.g0;
        if (d9aVar == null) {
            return;
        }
        if (this.A1) {
            d9aVar.clearAnimation();
            d9aVar.setVisibility(0);
            d9aVar.animate().translationY(0.0f).start();
            return;
        }
        j9a j9aVar = this.i0;
        if (j9aVar.getChildCount() <= 0) {
            d9aVar.setTranslationY(-bm.M(52.0f));
            return;
        }
        View childAt = j9aVar.getChildAt(0);
        if (RecyclerView.T(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            d9aVar.setTranslationY(-bm.M(52.0f));
        } else {
            d9aVar.setVisibility(0);
            d9aVar.setTranslationY(childAt.getY());
        }
    }

    public final void E(float f) {
        View view = this.n0;
        if (view != null) {
            float interpolation = f73.g.getInterpolation(o4f.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (m() ? -1 : 1));
        }
        n82 n82Var = this.o0;
        if (n82Var != null) {
            float a = o4f.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            n82Var.setAlpha(a);
            n82Var.setScaleX(a);
            n82Var.setScaleY(a * (m() ? -1 : 1));
        }
        float f2 = 800.0f * f;
        float f3 = f2 - 40.0f;
        float a2 = o4f.a(f3 / 700.0f, 0.0f, 1.0f);
        float a3 = o4f.a((f2 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = o4f.a(f3 / 750.0f, 0.0f, 1.0f);
        float a5 = o4f.a((f2 - 30.0f) / 120.0f, 0.0f, 1.0f);
        f73 f73Var = f73.h;
        float interpolation2 = f73Var.getInterpolation(a2);
        float interpolation3 = f73Var.getInterpolation(a3);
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
        g9a g9aVar = this.b0;
        g9aVar.setTranslationY(bm.M(-5.0f) * f4);
        if (n82Var != null) {
            n82Var.setTranslationY(bm.M(-5.0f) * f4);
        }
        this.b1 = (interpolation2 * 0.85f) + 0.15f;
        this.c1 = (interpolation3 * 0.925f) + 0.075f;
        g9aVar.invalidateOutline();
        if (n82Var != null) {
            n82Var.setAlpha(a5);
        }
        e9a e9aVar = this.f0;
        e9aVar.setAlpha(a5);
        e9aVar.setScaleX(Math.min(this.b1, 1.0f));
        float pivotX = e9aVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(g9aVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(g9aVar.getHeight(), 2.0d) + Math.pow(g9aVar.getWidth() - pivotX, 2.0d)));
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
            float s = bm.s(a4, (float) Math.sqrt(o40.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            j9a j9aVar = this.i0;
            if (i >= j9aVar.getChildCount()) {
                this.l0.invalidate();
                j9aVar.invalidate();
                return;
            }
            View childAt2 = j9aVar.getChildAt(i);
            if (childAt2 instanceof v9a) {
                v9a v9aVar = (v9a) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (m()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = bm.s(a4, (float) Math.sqrt(o40.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                v9aVar.setAnimatedScale(s2);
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

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.z0;
        p8a p8aVar = this.U1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.R)) {
                bm.r(p8aVar);
                bm.f3(p8aVar);
                return;
            }
            return;
        }
        if (i == sv7.C0) {
            bm.r(p8aVar);
            bm.f3(p8aVar);
            return;
        }
        if (i == sv7.E1) {
            bm.r(p8aVar);
            bm.f3(p8aVar);
            return;
        }
        if (i == sv7.D0) {
            bm.r(p8aVar);
            bm.f3(p8aVar);
            return;
        }
        if (i != sv7.n4) {
            if (i == sv7.J3 && ((Long) objArr[0]).longValue() == glc.h(this.W).e()) {
                bm.r(p8aVar);
                bm.f3(p8aVar);
                return;
            }
            return;
        }
        jn0 jn0Var = new jn0((byte) 12);
        j9a j9aVar = this.i0;
        bm.e0(j9aVar, jn0Var);
        if (j9aVar != null) {
            j9aVar.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        om omVar = this.p1;
        if (omVar != null && (num = this.Z0) != null) {
            Rect bounds = omVar.getBounds();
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
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + (!m ? bm.M(b) : getMeasuredHeight() - (bm.M(b) / 2.0f));
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.q1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            om omVar2 = this.p1;
            Rect rect = this.q1;
            int i = rect.left;
            Rect rect2 = this.q1;
            omVar2.setBounds(i, rect.top, (int) ((rect.width() / scaleY) + i), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.q1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.p1.draw(canvas);
            om omVar3 = this.p1;
            omVar3.w = alpha;
            omVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        v9a v9aVar = this.t1;
        if (v9aVar == null || this.u1 == null || v9aVar.F == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.t1.F.setAlpha((int) (this.s1 * 255.0f));
        this.t1.F.setBounds(this.u1);
        this.t1.F.setColorFilter(new PorterDuffColorFilter(hp2.f(1.0f - this.n1, this.g1, this.o1), PorterDuff.Mode.SRC_IN));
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
            dt8.t(this.p0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
        }
    }

    public final boolean g() {
        if (this.U) {
            return true;
        }
        ValueAnimator valueAnimator = this.W1;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public v9b getCollectionParticles() {
        v9b v9bVar = this.S1;
        if (v9bVar != null) {
            return v9bVar;
        }
        v9b v9bVar2 = new v9b(1, 8);
        this.S1 = v9bVar2;
        return v9bVar2;
    }

    public long getDialogId() {
        return glc.h(this.W).e();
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
                d44 d44Var = (d44) arrayList.get(i6);
                if (d44Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.y0.get(i6);
                this.B0.add(Long.valueOf(d44Var.b.id));
                boolean z4 = d44Var.h;
                ArrayList arrayList2 = d44Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = d44Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                d44Var.h = true;
                i5 = d44Var.c.size();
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
                    post(new y34(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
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
            String l = o40.l(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = mj7.e1().getInt(l, 0);
            if (i2 <= 3) {
                mj7.e1().edit().putInt(l, i2 + 1).apply();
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
    public final void n(View view, bn bnVar) {
        k();
        if (bnVar != null) {
            int i = this.a0;
            if (i == 0 || i == 12 || i == 9 || i == 10) {
            }
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = bnVar.getDocumentId();
            TLRPC.Document document = bnVar.document;
            int i2 = this.W;
            if (document == null) {
                document = qm.e(i2, bnVar.documentId);
            }
            if (!(view instanceof v9a)) {
                o(view, Long.valueOf(bnVar.documentId), document, null, null);
                return;
            }
            final v9a v9aVar = (v9a) view;
            if (v9aVar.w == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                qy6.d0(i2).F1(tL_emojiStatus);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                o(view, Long.valueOf(bnVar.documentId), document, v9aVar.w, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!F(v9aVar.w)) {
                o(view, Long.valueOf(bnVar.documentId), document2, v9aVar.w, null);
                return;
            }
            final c98 c98Var = new c98((Object) this, (Object) view, (Object) bnVar, (Object) document2, (Object) v9aVar, (byte) 18);
            if (this.w1 != null || this.p1 == null) {
                c98Var.run();
                return;
            }
            v9aVar.b = true;
            final Rect rect = new Rect();
            g9a g9aVar = this.b0;
            int left = g9aVar.getLeft();
            j9a j9aVar = this.i0;
            rect.set(v9aVar.getLeft() + j9aVar.getLeft() + left, v9aVar.getTop() + j9aVar.getTop() + g9aVar.getTop(), v9aVar.getRight() + j9aVar.getLeft() + g9aVar.getLeft(), v9aVar.getBottom() + j9aVar.getTop() + g9aVar.getTop());
            Drawable drawable = v9aVar.F;
            final qm m = drawable instanceof qm ? qm.m(i2, ((qm) drawable).h(), null, 7) : null;
            this.t1 = v9aVar;
            Rect rect2 = new Rect();
            this.u1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: r8a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    om omVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float i3 = ds1.i(floatValue, floatValue, floatValue, 1.0f);
                    naa naaVar = naa.this;
                    naaVar.n1 = i3;
                    naaVar.s1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    bm.Z1(rect, naaVar.q1, floatValue, naaVar.u1);
                    float scaleX = v9aVar.getScaleX() * Math.max(1.0f, naaVar.v1.getInterpolation(o4f.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    naaVar.u1.set((int) qs9.w(naaVar.u1.width(), 2.0f, scaleX, r0.centerX()), (int) qs9.w(naaVar.u1.height(), 2.0f, scaleX, naaVar.u1.centerY()), (int) o40.B(naaVar.u1.width(), 2.0f, scaleX, naaVar.u1.centerX()), (int) o40.B(naaVar.u1.height(), 2.0f, scaleX, naaVar.u1.centerY()));
                    naaVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        c98Var.run();
                        if (m == null || (omVar = naaVar.p1) == null) {
                            return;
                        }
                        omVar.f();
                    }
                }
            });
            this.w1.addListener(new k8(this, zArr, c98Var, (byte) 11));
            this.w1.setInterpolator(f73.h);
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
        sv7.f(i).b(this, sv7.C0);
        sv7.f(i).b(this, sv7.z0);
        sv7.f(i).b(this, sv7.E1);
        sv7.f(i).b(this, sv7.D0);
        sv7.e().b(this, sv7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            sv7.f(i).b(this, sv7.J3);
        }
        om omVar = this.p1;
        if (omVar != null) {
            omVar.n = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.J = false;
        int i = this.W;
        sv7.f(i).n(this, sv7.C0);
        sv7.f(i).n(this, sv7.z0);
        sv7.f(i).n(this, sv7.E1);
        sv7.f(i).n(this, sv7.D0);
        sv7.e().n(this, sv7.n4);
        int i2 = this.a0;
        if (i2 == 0 || i2 == 12) {
            sv7.f(i).n(this, sv7.J3);
        }
        om omVar = this.p1;
        if (omVar != null) {
            omVar.n = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.a0 == 6) {
            this.s0.x1((getMeasuredWidth() / bm.M(42.0f)) * 5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.R0;
        int i3 = this.a0;
        if (z && i3 != 3 && i3 != 4) {
            float M = bm.M(324.0f);
            Point point = bm.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(M, point.x * 0.95f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.min(bm.M(330.0f), point.y * 0.75f), TLObject.FLAG_31));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (bm.q.y * 0.35f), TLObject.FLAG_31));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(baa baaVar) {
        Integer num = this.a2;
        if (num != null) {
        }
        this.V1 = baaVar;
        boolean z = this.R0;
        j9a j9aVar = this.i0;
        if (!z) {
            f();
            for (int i = 0; i < j9aVar.getChildCount(); i++) {
                View childAt = j9aVar.getChildAt(i);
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
        ofFloat.addUpdateListener(new o8a(this, null == true ? 1 : 0));
        this.W1.addListener(new a19((Object) this, (byte) 16));
        p8a p8aVar = new p8a(this, null == true ? 1 : 0);
        bp5.f = true;
        bp5.e = true;
        bp5.g = false;
        if (bp5.d) {
            bp5.d = false;
        }
        bp5.c = p8aVar;
        sv7.e().k(sv7.l1, 512);
        this.Y1.d();
        this.W1.setDuration(800L);
        j9aVar.setLayerType(2, null);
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

    public void setBackgroundDelegate(m9a m9aVar) {
        this.V = m9aVar;
    }

    public void setDrawBackground(boolean z) {
        this.R0 = z;
        this.b0.setClipToOutline(z);
        n91 n91Var = this.c0;
        if (z) {
            n91Var.setVisibility(0);
        } else {
            n91Var.setVisibility(8);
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
        bm.e0(this.i0, new jn0((byte) 25));
        int i = 0;
        while (true) {
            int childCount = this.e0.b.getChildCount();
            y14 y14Var = this.e0;
            if (i >= childCount) {
                y14Var.b.invalidate();
                return;
            }
            View childAt = y14Var.b.getChildAt(i);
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
        v9a v9aVar = this.P;
        if (v9aVar != null) {
            v9aVar.h.g0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.i1 = z;
    }

    public void setOnLongPressedListener(laa laaVar) {
        this.I = laaVar;
    }

    public void setRecentReactions(List<yd9> list) {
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
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            for (int i = 0; i < j9aVar.getChildCount(); i++) {
                if (j9aVar.getChildAt(i) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i);
                    bn bnVar = v9aVar.e;
                    if (bnVar != null) {
                        v9aVar.d(hashSet.contains(Long.valueOf(bnVar.getDocumentId())), true);
                    } else {
                        v9aVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            j9aVar.invalidate();
        }
    }

    public void setSelectedReaction(yd9 yd9Var) {
        this.K.clear();
        this.K.add(yd9Var);
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            for (int i = 0; i < j9aVar.getChildCount(); i++) {
                if (j9aVar.getChildAt(i) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i);
                    v9aVar.d(this.K.contains(v9aVar.y), true);
                }
            }
            j9aVar.invalidate();
        }
        z8a z8aVar = this.j0;
        if (z8aVar != null) {
            for (int i2 = 0; i2 < z8aVar.getChildCount(); i2++) {
                if (z8aVar.getChildAt(i2) instanceof v9a) {
                    v9a v9aVar2 = (v9a) z8aVar.getChildAt(i2);
                    v9aVar2.d(this.K.contains(v9aVar2.y), true);
                }
            }
            z8aVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.K.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.K.add(yd9.b(str));
        }
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            for (int i2 = 0; i2 < j9aVar.getChildCount(); i2++) {
                if (j9aVar.getChildAt(i2) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i2);
                    v9aVar.d(this.K.contains(v9aVar.y), true);
                }
            }
            j9aVar.invalidate();
        }
    }

    public boolean t() {
        return false;
    }

    public final void u(int i, int i2) {
        a9a a9aVar = this.s0;
        View m = a9aVar.m(i);
        int K0 = a9aVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && hoa.c()) {
            dz3 dz3Var = new dz3((byte) 4, this.i0.getContext(), this);
            dz3Var.a = i;
            dz3Var.p = i2;
            a9aVar.v0(dz3Var);
            return;
        }
        int i3 = a9aVar.K0() < i ? 0 : 1;
        l27 l27Var = this.t0;
        l27Var.b = i3;
        l27Var.d(i, i2, false, false);
    }

    @Override // xxb
    public final void updateColors() {
        int u0;
        try {
            if (!this.m1 || (u0 = eyb.u0(eyb.p6, this.a1)) == this.g1) {
                return;
            }
            this.g1 = u0;
            this.N.setColor(hp2.o(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.g1, PorterDuff.Mode.SRC_IN);
            this.l1 = porterDuffColorFilter;
            qm qmVar = this.X0;
            if (qmVar != null) {
                qmVar.setColorFilter(porterDuffColorFilter);
            }
            j9a j9aVar = this.i0;
            if (j9aVar != null) {
                j9aVar.invalidate();
            }
            z8a z8aVar = this.j0;
            if (z8aVar != null) {
                z8aVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void v(String str, boolean z, boolean z2) {
        p8a p8aVar = this.K1;
        if (p8aVar != null) {
            bm.r(p8aVar);
            this.K1 = null;
        }
        s47 s47Var = this.L1;
        if (s47Var != null) {
            bm.r(s47Var);
            this.L1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        w9a w9aVar = this.r0;
        d9a d9aVar = this.g0;
        byte b = 1;
        if (isEmpty) {
            this.z1 = false;
            this.A1 = false;
            z(false, z);
            if (d9aVar != null) {
                d9aVar.d(true);
                d9aVar.c(false);
            }
            w9aVar.E(true);
            this.B1 = null;
        } else {
            boolean z3 = this.z1;
            boolean z4 = !z3;
            this.z1 = true;
            this.A1 = false;
            if (d9aVar != null) {
                d9aVar.f.b(2);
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
                w9aVar.E(false);
            } else if (!str.equals(this.B1)) {
                p8a p8aVar2 = new p8a(this, b);
                this.K1 = p8aVar2;
                bm.g3(p8aVar2, 120L);
            }
            this.B1 = str;
            String[] G0 = bm.G0();
            if (!Arrays.equals(G0, c2)) {
                qy6.d0(this.W).O(G0, false);
            }
            c2 = G0;
            s47 s47Var2 = new s47(this, str, z, z4, G0, (byte) 4);
            this.L1 = s47Var2;
            bm.g3(s47Var2, z2 ? 425L : 0L);
            if (d9aVar != null) {
                d9aVar.f.b(2);
                d9aVar.c(z);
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
        ofFloat.addUpdateListener(new o8a(this, (byte) 3));
        this.j1.setDuration(200L);
        this.j1.setInterpolator(f73.f);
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
        j9a j9aVar = this.i0;
        if (j9aVar != null) {
            for (int i = 0; i < j9aVar.getChildCount(); i++) {
                if (j9aVar.getChildAt(i) instanceof v9a) {
                    v9a v9aVar = (v9a) j9aVar.getChildAt(i);
                    bn bnVar = v9aVar.e;
                    if (bnVar == null || bnVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = v9aVar.d;
                        if (document != null && document.id == l.longValue()) {
                            v9aVar.e(z2, z);
                        }
                    } else {
                        v9aVar.e(z2, z);
                    }
                }
            }
            j9aVar.invalidate();
        }
    }

    public final void y(om omVar, View view) {
        Integer num;
        this.o1 = (omVar == null || (num = omVar.G) == null) ? 0 : num.intValue();
        this.p1 = omVar;
        this.r1 = view;
        if (this.J && omVar != null) {
            omVar.n = this;
        }
        invalidate();
    }

    public final void z(boolean z, boolean z2) {
        if (this.H1 == z) {
            return;
        }
        this.H1 = z;
        j9a j9aVar = this.i0;
        byte b = 0;
        j9aVar.setVisibility(0);
        z8a z8aVar = this.j0;
        z8aVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new s8a(this, z, b));
        this.G1.addListener(new f9a(this, z, b));
        this.G1.setDuration(320L);
        this.G1.setInterpolator(f73.h);
        this.G1.start();
        dt8.u(((View) j9aVar.getParent()).animate().translationY((this.H1 && z2) ? -bm.M(36.0f) : 0.0f).setUpdateListener(new o8a(this, b3)), f73.f, 160L);
        if (this.H1 && z2) {
            z8aVar.setPadding(bm.M(5.0f), bm.M(54.0f), bm.M(5.0f), bm.M(38.0f));
        } else {
            z8aVar.setPadding(bm.M(5.0f), bm.M(54.0f), bm.M(5.0f), bm.M(38.0f));
        }
        f();
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void l() {
    }

    public void p() {
    }

    public void setOnRecentClearedListener(maa maaVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void q(v9a v9aVar, yd9 yd9Var) {
    }

    public void setSelectedReactions(HashSet<yd9> hashSet) {
        this.K = hashSet;
        HashSet hashSet2 = this.L;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((yd9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((yd9) arrayList.get(i)).g));
            }
        }
    }

    public naa(e eVar, Context context, boolean z, Integer num, int i, boolean z2, ayb aybVar, int i2) {
        this(eVar, context, z, num, i, z2, aybVar, i2, eyb.u0(eyb.p6, aybVar));
    }

    public naa(e eVar, Context context, boolean z, Integer num, int i, ayb aybVar) {
        this(eVar, context, z, num, i, true, aybVar, 16);
    }
}
