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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class pja extends FrameLayout implements a38, hrd {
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
    public uia K;
    public final ArrayList K0;
    public boolean K1;
    public nja L;
    public final ArrayList L0;
    public boolean L1;
    public boolean M;
    public final ArrayList M0;
    public ValueAnimator M1;
    public HashSet N;
    public ArrayList N0;
    public tha N1;
    public final HashSet O;
    public final ArrayList O0;
    public ob7 O1;
    public final Paint P;
    public ArrayList P0;
    public boolean P1;
    public final Paint Q;
    public final ArrayList Q0;
    public boolean Q1;
    public Drawable R;
    public final boolean R0;
    public View R1;
    public zia S;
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
    public hjb V1;
    public final ArrayList W;
    public zia W0;
    public final tha W1;
    public boolean X0;
    public final tha X1;
    public float Y0;
    public fja Y1;
    public final ImageReceiver Z0;
    public ValueAnimator Z1;
    public int a;
    public boolean a0;
    public pn a1;
    public ValueAnimator a2;
    public int b;
    public qia b0;
    public fia b1;
    public final pp b2;
    public int c;
    public final int c0;
    public final Integer c1;
    public final Paint c2;
    public int d;
    public final int d0;
    public final krd d1;
    public Integer d2;
    public int e;
    public final kia e0;
    public float e1;
    public int f;
    public final ya1 f0;
    public float f1;
    public final u54[] g0;
    public final e g1;
    public int h;
    public u54 h0;
    public final byte h1;
    public final iia i0;
    public final oia i1;
    public final hia j0;
    public int j1;
    public final k79 k0;
    public boolean k1;
    public final nia l0;
    public boolean l1;
    public final dia m0;
    public ValueAnimator m1;
    public int n;
    public final FrameLayout n0;
    public Drawable n1;
    public final pga o0;
    public PorterDuffColorFilter o1;
    public final vg0 p0;
    public final boolean p1;
    public final View q0;
    public float q1;
    public int r;
    public final ga2 r0;
    public int r1;
    public int s;
    public final View s0;
    public nn s1;
    public final pia t0;
    public Rect t1;
    public final aja u0;
    public View u1;
    public final eia v0;
    public float v1;
    public int w;
    public final j97 w0;
    public zia w1;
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
    public pja(e eVar, Context context, boolean z, Integer num, int i, boolean z2, krd krdVar, int i2, int i3) {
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
        this.c0 = mfe.w0;
        this.g0 = new u54[2];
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
        this.W1 = new tha(this, (byte) 3);
        this.X1 = new tha(this, (byte) 4);
        this.b2 = new pp((int[]) null);
        this.c2 = new Paint();
        this.d1 = krdVar;
        this.d0 = i6;
        this.R0 = z;
        this.g1 = eVar;
        SharedPreferences g1 = kq7.g1();
        StringBuilder sb = new StringBuilder("emoji");
        sb.append((i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10) ? "status" : "reaction");
        sb.append("usehint");
        this.S0 = g1.getInt(sb.toString(), 0) < 3;
        this.j1 = i7;
        this.p1 = i7 == ord.u0(ord.p6, krdVar);
        paint.setColor(ord.u0(ord.c6, krdVar));
        paint2.setColor(gr2.p(i7, 30));
        this.o1 = new PorterDuffColorFilter(i7, PorterDuff.Mode.SRC_IN);
        this.c1 = num;
        Integer valueOf = num == null ? null : Integer.valueOf(x0h.b(num.intValue(), an.M(26.0f), an.M(292.0f)));
        boolean z6 = valueOf != null && valueOf.intValue() > an.M(170.0f);
        setFocusableInTouchMode(true);
        byte b = 14;
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 7) {
            this.h1 = i2;
            setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            setOnTouchListener(new c7(this, b));
        }
        if (valueOf != null) {
            View view = new View(context);
            this.q0 = view;
            Drawable mutate = getResources().getDrawable(R.drawable.shadowed_bubble1).mutate();
            qsd.x(this, mutate, ord.A8, krdVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(mutate);
            addView(view, tzg.d(10, 10.0f, (l() ? 80 : 48) | 3, (valueOf.intValue() / an.p) + (z6 ? -12 : 4), l() ? (byte) 0 : this.h1, 0.0f, l() ? this.h1 : (byte) 0));
        }
        ya1 ya1Var = new ya1((Object) this, context, (Object) krdVar, (byte) 16);
        this.f0 = ya1Var;
        boolean z7 = i6 == 3 || i6 == 4;
        Integer num5 = valueOf;
        kia kiaVar = new kia(this, context, z7, z7, krdVar, num5);
        Integer num6 = num5;
        krd krdVar2 = krdVar;
        this.e0 = kiaVar;
        if (!z7) {
            kiaVar.setOutlineProvider(new lia(this, num6));
            kiaVar.setClipToOutline(true);
            if (z7) {
                kiaVar.setElevation(2.0f);
            }
        }
        if (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 10 || i6 == 2 || i6 == 5 || i6 == 15) {
            kiaVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        }
        kiaVar.addView(ya1Var, tzg.c(-1.0f, -1));
        byte b2 = 6;
        addView(kiaVar, tzg.d(-1, -1.0f, e38.D1, 0.0f, (i6 == 0 || i6 == 12 || i6 == 9 || i6 == 2 || i6 == 7) ? this.h1 + 6 : 0.0f, 0.0f, l() ? this.h1 + 6 : 0.0f));
        if (num6 != null) {
            ga2 ga2Var = new ga2(context, (byte) 24);
            this.r0 = ga2Var;
            Drawable drawable = getResources().getDrawable(R.drawable.shadowed_bubble2_half);
            qsd.x(this, drawable, ord.A8, krdVar2, PorterDuff.Mode.MULTIPLY);
            ga2Var.setBackground(drawable);
            i4 = 3;
            int i8 = (l() ? 80 : 48) | 3;
            float intValue = (num6.intValue() / an.p) + (z6 ? -25 : 10);
            float f4 = l() ? 0.0f : this.h1 + 5;
            if (l()) {
                i5 = 14;
                f3 = this.h1 + 14;
            } else {
                i5 = 14;
                f3 = 0.0f;
            }
            addView(ga2Var, tzg.d(17, 9.0f, i8, intValue, f4, 0.0f, f3));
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
            krd krdVar3 = krdVar2;
            int i11 = i6;
            mia miaVar = new mia(this, context, krdVar3, z4, z5, i11, z8 ? new wy9(this, eVar, (byte) 29) : null, i7, i);
            r54 r54Var = miaVar.y;
            if (r54Var != null) {
                r54Var.setOnLongClickListener(new yu(this, (byte) 16));
            }
            miaVar.a0 = false;
            if (i11 == 4) {
                miaVar.setAnimatedEmojiCacheType(13);
            } else {
                miaVar.setAnimatedEmojiCacheType((i11 == 0 || i11 == 12 || i11 == 2) ? 6 : 5);
            }
            miaVar.R = num8 == null;
            miaVar.setPaddingLeft(i11 == 6 ? 10.0f : 5.0f);
            if (i11 != 14 && i11 != 8 && i11 != 13) {
                this.e0.addView(miaVar, tzg.c(36.0f, -1));
            }
            this.g0[i10] = miaVar;
            i6 = i11;
            i5 = 14;
            i7 = i3;
            krdVar2 = krdVar3;
            i9 = i10 + 1;
            num6 = num8;
        }
        Integer num9 = num6;
        krd krdVar4 = krdVar2;
        int i12 = i6;
        int i13 = i5;
        u54[] u54VarArr = this.g0;
        this.h0 = u54VarArr[0];
        u54VarArr[1].setVisibility(8);
        iia iiaVar = new iia(context, num9, (byte) 1);
        this.i0 = iiaVar;
        qsd.h(ord.X6, krdVar4, iiaVar);
        if (i12 == i13 || i12 == 8 || i12 == 13) {
            f = 1.0f;
        } else {
            f = 1.0f;
            this.e0.addView(iiaVar, tzg.d(-1, 1.0f / an.p, 48, 0.0f, 36.0f, 0.0f, 0.0f));
        }
        an.Y3(iiaVar, true, f, true, false);
        nia niaVar = new nia(this, context, i12);
        this.l0 = niaVar;
        oia oiaVar = new oia();
        this.i1 = oiaVar;
        oiaVar.c = (short) 220;
        oiaVar.e = (short) 260;
        oiaVar.f = (short) 160;
        oiaVar.g = (short) 160;
        oiaVar.m = false;
        d93 d93Var = d93.h;
        oiaVar.i = d93Var;
        oiaVar.C = false;
        niaVar.setItemAnimator(oiaVar);
        float f5 = f;
        niaVar.setPadding(an.M(5.0f), an.M(2.0f), an.M(5.0f), an.M(38.0f));
        pia piaVar = new pia(this);
        this.t0 = piaVar;
        niaVar.setAdapter(piaVar);
        eia eiaVar = new eia(this, (byte) 1);
        this.v0 = eiaVar;
        niaVar.setLayoutManager(eiaVar);
        eiaVar.O = new cia(this, (byte) 0);
        k79 k79Var = new k79(context, b2);
        this.k0 = k79Var;
        pga pgaVar = new pga(this, context);
        this.o0 = pgaVar;
        pgaVar.addView(niaVar, tzg.d(-1, -1.0f, e38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        k79Var.addView(pgaVar, tzg.d(-1, -1.0f, e38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        dia diaVar = new dia(this, context);
        this.m0 = diaVar;
        if (diaVar.getItemAnimator() != null) {
            num2 = num9;
            diaVar.getItemAnimator().n(180L);
            diaVar.getItemAnimator().i = d93Var;
        } else {
            num2 = num9;
        }
        TextView textView = new TextView(context);
        if (i12 == 4) {
            textView.setText(qo6.M0(2131747781, null));
        } else if (i12 == 0 || i12 == 13 || i12 == 12 || i12 == 11 || i12 == 9 || i12 == 10) {
            textView.setText(qo6.M0(2131747782, null));
        } else if (i12 == 1 || i12 == 2) {
            textView.setText(qo6.M0(2131747743, null));
        } else if (i12 == i13) {
            textView.setText(qo6.M0(2131747783, null));
        } else {
            textView.setText(qo6.M0(2131747772, null));
        }
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.xf, krdVar4);
        vg0 vg0Var = new vg0(context);
        this.p0 = vg0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n0 = frameLayout;
        frameLayout.addView(vg0Var, tzg.d(36, 36.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 49, 0.0f, 60.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        k79Var.addView(frameLayout, tzg.d(-1, -2.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        diaVar.setPadding(an.M(5.0f), an.M(54.0f), an.M(5.0f), an.M(38.0f));
        aja ajaVar = new aja(this);
        this.u0 = ajaVar;
        diaVar.setAdapter(ajaVar);
        eia eiaVar2 = new eia(this, (byte) 0);
        diaVar.setLayoutManager(eiaVar2);
        eiaVar2.O = new cia(this, (byte) 1);
        diaVar.setVisibility(8);
        k79Var.addView(diaVar, tzg.d(-1, -1.0f, e38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.e0.addView(k79Var, tzg.d(-1, -1.0f, 48, 0.0f, (i12 == 8 || i12 == 13 || i12 == i13) ? 0.0f : (f5 / an.p) + 36.0f, 0.0f, 0.0f));
        j97 j97Var = new j97(niaVar, eiaVar);
        this.w0 = j97Var;
        j97Var.i = new z24(this, (byte) 3);
        j97Var.h = new uha(this);
        gia giaVar = new gia(this, i12, context, krdVar4, num);
        niaVar.a1 = giaVar;
        l45 l45Var = (l45) niaVar.O1.b;
        l45Var.t = true;
        l45Var.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        diaVar.a1 = giaVar;
        l45 l45Var2 = (l45) diaVar.O1.b;
        l45Var2.t = true;
        l45Var2.u = (long) (ViewConfiguration.getLongPressTimeout() * 0.25f);
        sda sdaVar = new sda(this, i12, (byte) 1);
        niaVar.setOnItemClickListener(sdaVar);
        diaVar.setOnItemClickListener(sdaVar);
        hia hiaVar = new hia(this, context, z2);
        this.j0 = hiaVar;
        hiaVar.setTranslationY(-an.M(52.0f));
        hiaVar.setVisibility(4);
        k79Var.addView(hiaVar, tzg.d(-1, 52.0f, 48, 0.0f, -4.0f, 0.0f, 0.0f));
        iia iiaVar2 = new iia(context, num2, (byte) 0);
        Drawable drawable2 = getResources().getDrawable(R.drawable.gradient_top);
        int i14 = ord.A8;
        msd K = qsd.K(0.8f, i14);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.k(iiaVar2, drawable2, K.a, -1, 2, K.d, krdVar, mode);
        iiaVar2.setBackground(drawable2);
        iiaVar2.setAlpha(0.0f);
        this.e0.addView(iiaVar2, tzg.d(-1, 20.0f, 55, 0.0f, (f5 / an.p) + 36.0f, 0.0f, 0.0f));
        View view2 = new View(context);
        this.s0 = view2;
        Drawable drawable3 = getResources().getDrawable(R.drawable.gradient_bottom);
        qsd.x(this, drawable3, i14, krdVar, mode);
        if (i12 == i13) {
            view2.setBackground(drawable3);
        }
        view2.setAlpha(0.0f);
        this.e0.addView(view2, tzg.e(-1, 20, 87));
        View view3 = new View(context);
        this.x0 = view3;
        view3.setAlpha(0.0f);
        view3.setBackgroundColor(-16777216);
        this.e0.addView(view3, tzg.c(-1.0f, -1));
        int i15 = this.c0;
        q57.e0(i15);
        q57.e0(i15).E(5);
        if (i12 == i13) {
            kq7.w1(this.c0).G0();
        } else if (i12 == 1 || i12 == 11 || i12 == 2 || i12 == 6 || i12 == 13) {
            q57.e0(i15).D();
        } else if (i12 == 9 || i12 == 10) {
            if (kq7.w1(i15).d4.getBoolean("resetemojipacks", true)) {
                q57.e0(i15).d1(5, false, false);
                kq7.w1(i15).d4.edit().putBoolean("resetemojipacks", false).commit();
            }
            q57.e0(i15).O(2, false);
            q57.e0(i15).b1();
            q57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), false);
        } else if (i12 == 0 || i12 == 12) {
            q57.e0(i15).O(0, true);
            q57.e0(i15).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        } else if (i12 == 3) {
            q57.e0(i15).y();
        } else if (i12 == 4) {
            q57.e0(i15).Z0(false, true, false, 0);
            q57.e0(i15).E(0);
        }
        this.Z0.l0(7);
        int i16 = this.d0;
        if (i16 == 3 || i16 == 4 || i16 == 6) {
            z3 = true;
        } else {
            i13 i13Var = nz5.z().p;
            if (((CountDownLatch) i13Var.c) == null) {
                z3 = true;
                i13Var.c = new CountDownLatch(1);
            } else {
                z3 = true;
            }
            tu5.g = z3;
        }
        A(z3, false, z3);
    }

    public static void C(int i, vg0 vg0Var) {
        List list;
        oz5 b;
        String str;
        if (vg0Var != null) {
            ArrayList arrayList = new ArrayList(q57.e0(i).w0[1]);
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
                if ((arrayList.get(i2) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents != null) {
                    ArrayList arrayList2 = new ArrayList(((TLRPC.TL_stickerSetFullCovered) arrayList.get(i2)).documents);
                    Collections.shuffle(arrayList2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
                        if (document2 != null && list.contains(vh7.W(document2, null, null))) {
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
                ArrayList arrayList3 = new ArrayList(q57.e0(i).u0(5));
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
                            if (document3 != null && list.contains(vh7.W(document3, null, null))) {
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
                j0c d = bw3.d(document.thumbs, ord.g6, 0.2f, false);
                TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = oz5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str = "36_36_g";
                } else {
                    if (d != null && vh7.U2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = oz5.b(document);
                    str = "36_36";
                }
                vg0Var.setLayerNum(7);
                vg0Var.setRoundRadius(an.M(4.0f));
                vg0Var.k(b, str, oz5.c(y, document), "36_36", d, document);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCacheType() {
        int i = 13;
        int i2 = this.d0;
        if (i2 != 5 && i2 != 7) {
            if (i2 == 6) {
                return pn.f();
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
                e = w50.e(a.b, R.drawable.msg_filled_blocked);
                this.n1 = e;
            } else {
                e = w50.e(a.b, R.drawable.msg_settings_premium);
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

    public static TLRPC.Document i(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        long j;
        if (tL_messages_stickerSet == null) {
            return null;
        }
        String c = p24.c(str);
        int i = 0;
        while (true) {
            if (i >= tL_messages_stickerSet.packs.size()) {
                j = 0;
                break;
            }
            if (!tL_messages_stickerSet.packs.get(i).documents.isEmpty() && TextUtils.equals(p24.c(tL_messages_stickerSet.packs.get(i).emoticon), c)) {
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

    public static void r(int i) {
        boolean[] zArr = g2;
        if (zArr[i]) {
            return;
        }
        q57.e0(i);
        zArr[i] = true;
        q57.e0(i).E(5);
        q57.e0(i).O(0, true);
        q57.e0(i).D();
        q57.e0(i).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        q57.e0(i).S();
        q57.e0(i).y();
        bmb.I3.c(i, 1, new mm3(i, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigReactionAnimatedEmoji(pn pnVar) {
        pn pnVar2;
        if (!this.M || (pnVar2 = this.a1) == pnVar) {
            return;
        }
        if (pnVar2 != null) {
            pnVar2.o(this);
        }
        this.a1 = pnVar;
        if (pnVar != null) {
            pnVar.setColorFilter(this.o1);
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
        TLRPC.TL_emojiList tL_emojiList;
        ArrayList<Long> arrayList3;
        int i2;
        int i3;
        int i4;
        TLRPC.TL_emojiList tL_emojiList2;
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
        nia niaVar;
        int i12;
        int i13;
        ArrayList arrayList7;
        HashSet hashSet2;
        SparseIntArray sparseIntArray3;
        q57 q57Var;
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
        boolean z8 = !this.T ? false : z2;
        int i20 = this.c0;
        q57 e0 = q57.e0(i20);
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
        q57 q57Var2 = e0;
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
                tL_emojiList = q57.e0(i20).R1;
                if (tL_emojiList != null && (arrayList3 = tL_emojiList.document_id) != null && !arrayList3.isEmpty()) {
                    i2 = 0;
                    while (i2 < tL_emojiList.document_id.size()) {
                        arrayList16.add(new ao(tL_emojiList.document_id.get(i2).longValue(), (Paint.FontMetricsInt) null));
                        i2++;
                        tL_emojiList = tL_emojiList;
                    }
                    for (i3 = 0; i3 < arrayList16.size(); i3++) {
                        arrayList14.add(Long.valueOf((((ao) arrayList16.get(i3)).getDocumentId() * 13) + 43223));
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
                    ArrayList arrayList24 = q57.e0(i20).n;
                    for (int i23 = 0; i23 < arrayList24.size(); i23++) {
                        arrayList20.add(((TLRPC.TL_availableReaction) arrayList24.get(i23)).activate_animation);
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
                    String str = mfe.h(i20).i0;
                    if (str != null) {
                        TLRPC.TL_messages_stickerSet r0 = q57.e0(i20).r0(str);
                        tL_messages_stickerSet = r0 == null ? q57.e0(i20).p0(str) : r0;
                    } else {
                        tL_messages_stickerSet = null;
                    }
                    if (tL_messages_stickerSet != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        ArrayList<TLRPC.Document> arrayList25 = tL_messages_stickerSet.documents;
                        if (arrayList25 != null && !arrayList25.isEmpty()) {
                            int i27 = 0;
                            while (i27 < tL_messages_stickerSet.documents.size()) {
                                arrayList16.add(new ao(tL_messages_stickerSet.documents.get(i27), (Paint.FontMetricsInt) null));
                                i27++;
                                tL_messages_stickerSet = tL_messages_stickerSet;
                            }
                        }
                        for (int i28 = 0; i28 < arrayList16.size(); i28++) {
                            arrayList14.add(Long.valueOf((((ao) arrayList16.get(i28)).getDocumentId() * 13) + 43223));
                            this.y0++;
                        }
                    }
                }
            } else if (this.U) {
                arrayList20.addAll(q57.e0(i20).j0[0]);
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
                TLRPC.TL_emojiList tL_emojiList3 = this.V ? q57.e0(i20).P1 : q57.e0(i20).Q1;
                if (tL_emojiList3 != null && (arrayList12 = tL_emojiList3.document_id) != null && !arrayList12.isEmpty()) {
                    x74 x74Var = new x74();
                    x74Var.f = true;
                    x74Var.g = false;
                    x74Var.h = true;
                    x74Var.e = true;
                    x74Var.b = new TLRPC.TL_stickerSet();
                    x74Var.a = tL_emojiList3.document_id.get(0);
                    arrayList19.size();
                    arrayList19.add(x74Var);
                    int i30 = 0;
                    while (i30 < tL_emojiList3.document_id.size()) {
                        arrayList16.add(new ao(tL_emojiList3.document_id.get(i30).longValue(), (Paint.FontMetricsInt) null));
                        i30++;
                        tL_emojiList3 = tL_emojiList3;
                    }
                    for (int i31 = 0; i31 < arrayList16.size(); i31++) {
                        arrayList14.add(Long.valueOf((((ao) arrayList16.get(i31)).getDocumentId() * 13) + 43223));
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
            if ((i21 != 9 || i21 == 10) && (tL_emojiList2 = q57.e0(i20).S1) != null) {
                HashSet hashSet3 = new HashSet();
                hashSet3.addAll(tL_emojiList2.document_id);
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
                        if (((jm9) arrayList26.get(i33)).e) {
                            arrayList11.add((jm9) arrayList26.remove(i33));
                            i33--;
                        }
                        i33++;
                    }
                    if (i21 != 8 || i21 == 11 || i21 == 13) {
                        arrayList17.addAll(arrayList26);
                    } else {
                        for (int i34 = 0; i34 < 16; i34++) {
                            if (!arrayList26.isEmpty()) {
                                arrayList17.add((jm9) arrayList26.remove(0));
                            }
                        }
                    }
                    i16 = 0;
                    while (i16 < arrayList17.size()) {
                        arrayList14.add(Long.valueOf((((jm9) arrayList17.get(i16)).hashCode() * 13) - 5632));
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
                                if (((jm9) arrayList26.get(i18)).g != 0) {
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
                            } else if (mfe.h(i20).p()) {
                                int i36 = this.y0;
                                this.y0 = i36 + 1;
                                this.h = i36;
                                arrayList14.add(5L);
                            }
                        }
                        this.b = this.y0;
                        arrayList18.addAll(arrayList26);
                        for (i19 = 0; i19 < arrayList18.size(); i19++) {
                            arrayList14.add(Long.valueOf((((jm9) arrayList18.get(i19)).h * 13) + (z7 ? 4235 : -3142)));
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
                            arrayList14.add(Long.valueOf(((jm9) arrayList11.get(i17)).c * 19));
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
                    q57 e02 = q57.e0(i20);
                    Long[] lArr = e02.J0;
                    ArrayList[] arrayListArr = e02.I0;
                    if (!e02.K0[0]) {
                        e02.O(0, true);
                    } else if (arrayListArr[0] == null || (lArr[0] != null && (System.currentTimeMillis() / 1000) - lArr[0].longValue() > 1800)) {
                        e02.O(0, false);
                    }
                    ArrayList arrayList27 = arrayListArr[0];
                    TLRPC.TL_messages_stickerSet o0 = q57.e0(i20).o0((i21 == 0 || i21 == 12) ? new TLRPC.TL_inputStickerSetEmojiDefaultStatuses() : new TLRPC.TL_inputStickerSetEmojiChannelDefaultStatuses(), true);
                    if (o0 != null) {
                        if (i != 0) {
                            this.y0++;
                            arrayList14.add(2L);
                        }
                        if (i21 == 0 || i21 == 12) {
                            S = q57.e0(i20).S();
                        } else {
                            q57 e03 = q57.e0(i20);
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
                                arrayList16.add(new ao(o0.documents.get(i38), (Paint.FontMetricsInt) null));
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
                                Long h = zfe.h((TLRPC.EmojiStatus) obj);
                                if (h != null) {
                                    while (true) {
                                        if (i5 >= arrayList16.size()) {
                                            ArrayList arrayList29 = arrayList27;
                                            int i40 = size5;
                                            arrayList16.add(new ao(h.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                            arrayList27 = arrayList29;
                                            size5 = i40;
                                        } else {
                                            i5 = ((ao) arrayList16.get(i5)).getDocumentId() != h.longValue() ? i5 + 1 : 0;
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
                                Long h3 = zfe.h((TLRPC.EmojiStatus) obj2);
                                if (h3 != null) {
                                    while (true) {
                                        if (i7 >= arrayList16.size()) {
                                            arrayList16.add(new ao(h3.longValue(), (Paint.FontMetricsInt) null));
                                            if (arrayList16.size() + i >= 104) {
                                                break;
                                            }
                                        } else {
                                            i7 = ((ao) arrayList16.get(i7)).getDocumentId() != h3.longValue() ? i7 + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                        if (arrayList16.size() <= 40 - i || this.G0) {
                            for (int i42 = 0; i42 < arrayList16.size(); i42++) {
                                arrayList14.add(Long.valueOf((((ao) arrayList16.get(i42)).getDocumentId() * 13) + 43223));
                                this.y0++;
                            }
                        } else {
                            for (int i43 = 0; i43 < 39 - i; i43++) {
                                arrayList14.add(Long.valueOf((((ao) arrayList16.get(i43)).getDocumentId() * 13) + 43223));
                                this.y0++;
                            }
                            arrayList14.add(Long.valueOf(((((arrayList16.size() - 40) + i) + 1) * 13) - 5531));
                            uia uiaVar = this.K;
                            if (uiaVar != null) {
                                TextView textView = uiaVar.a;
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
                jgb D = sgb.v(i20, false).D(getDialogId(), true);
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
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                        arrayList14.add(Long.valueOf((tL_starGiftUnique.id * 322) + 13334));
                        this.y0++;
                        arrayList22.add(tL_starGiftUnique);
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
                String[][] strArr = i44.e;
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
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList32.get(i15);
                    if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null) {
                        if (i21 == 5 || i21 == 7) {
                            if (stickerSet2 != null) {
                                if (stickerSet2.text_color) {
                                    z6 = true;
                                } else {
                                    ArrayList<TLRPC.Document> arrayList33 = tL_messages_stickerSet2.documents;
                                    if (arrayList33 != null && !arrayList33.isEmpty()) {
                                        z6 = vh7.N4(tL_messages_stickerSet2.documents.get(0));
                                    }
                                }
                            }
                            z6 = false;
                        }
                        long j4 = (i21 == 10 || i21 == 9) ? 9211L : 9211L;
                        TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet2.set;
                        if ((stickerSet3.emojis || this.U) && !arrayList31.contains(Long.valueOf(stickerSet3.id))) {
                            sparseIntArray8 = sparseIntArray2;
                            sparseIntArray8.put(this.y0, arrayList19.size());
                            sparseIntArray7 = sparseIntArray;
                            sparseIntArray7.put(arrayList19.size(), this.y0);
                            this.y0++;
                            arrayList14.add(Long.valueOf((tL_messages_stickerSet2.set.id * 13) + j4));
                            x74 x74Var2 = new x74();
                            x74Var2.f = true;
                            x74Var2.g = false;
                            x74Var2.h = true;
                            if (i21 == 4) {
                                x74Var2.e = false;
                            } else {
                                x74Var2.e = !vh7.g4(tL_messages_stickerSet2);
                            }
                            x74Var2.b = tL_messages_stickerSet2.set;
                            x74Var2.c = h(tL_messages_stickerSet2.documents, hashSet);
                            arrayList19.size();
                            arrayList19.add(x74Var2);
                            this.y0 = x74Var2.c.size() + this.y0;
                            for (int i48 = 0; i48 < x74Var2.c.size(); i48++) {
                                arrayList14.add(Long.valueOf((((TLRPC.Document) x74Var2.c.get(i48)).id * 13) + 3212));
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
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList34.get(i49);
                        TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                        int i50 = 0;
                        while (true) {
                            if (i50 < arrayList19.size()) {
                                int i51 = i50;
                                i13 = i49;
                                arrayList7 = arrayList34;
                                if (((x74) arrayList19.get(i50)).b.id == stickerSet4.id) {
                                    arrayList10 = arrayList19;
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    sparseIntArray4 = sparseIntArray14;
                                    q57Var = q57Var2;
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
                                    q57Var = q57Var2;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    sparseIntArray3 = sparseIntArray11;
                                    i14 = 10;
                                    TLRPC.TL_messages_stickerSet n0 = q57Var.n0(q57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    if (n0 != null) {
                                        arrayList9 = n0.documents;
                                        z5 = vh7.g4(n0);
                                        tL_inputStickerSetID = null;
                                        if (arrayList9 != null || (((i21 == 5 || i21 == 7) && (arrayList9.isEmpty() || !vh7.N4(arrayList9.get(0)))) || ((i21 == i14 || i21 == 9) && !stickerSet.channel_emoji_status))) {
                                            arrayList10 = arrayList8;
                                        } else {
                                            sparseIntArray15.put(this.y0, arrayList8.size());
                                            sparseIntArray4.put(arrayList8.size(), this.y0);
                                            this.y0++;
                                            arrayList14.add(Long.valueOf((stickerSet.id * 13) + 9211));
                                            x74 x74Var3 = new x74();
                                            x74Var3.d = tL_inputStickerSetID;
                                            x74Var3.f = arrayList31.contains(Long.valueOf(stickerSet.id));
                                            x74Var3.g = true;
                                            if (i21 == 4) {
                                                x74Var3.e = false;
                                            } else {
                                                x74Var3.e = !z5;
                                            }
                                            x74Var3.b = stickerSet;
                                            x74Var3.c = h(arrayList9, hashSet2);
                                            arrayList8.size();
                                            x74Var3.h = this.E0.contains(Long.valueOf(x74Var3.b.id));
                                            if (x74Var3.c.size() <= 24 || x74Var3.h) {
                                                sparseIntArray5 = sparseIntArray3;
                                                this.y0 = x74Var3.c.size() + this.y0;
                                                for (int i52 = 0; i52 < x74Var3.c.size(); i52++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) x74Var3.c.get(i52)).id * 13) + 3212));
                                                }
                                            } else {
                                                this.y0 += 24;
                                                for (int i53 = 0; i53 < 23; i53++) {
                                                    arrayList14.add(Long.valueOf((((TLRPC.Document) x74Var3.c.get(i53)).id * 13) + 3212));
                                                }
                                                arrayList14.add(Long.valueOf(((x74Var3.c.size() - 23) * 169) + ((stickerSet.id * 13) - 5531)));
                                                sparseIntArray5 = sparseIntArray3;
                                                sparseIntArray5.put(this.y0 - 1, arrayList8.size());
                                            }
                                            if (x74Var3.f || i21 == 4 || i21 == 5 || i21 == 7 || i21 == 6) {
                                                sparseIntArray3 = sparseIntArray5;
                                                sparseIntArray6 = sparseIntArray13;
                                            } else {
                                                sparseIntArray6 = sparseIntArray13;
                                                sparseIntArray6.put(this.y0, arrayList8.size());
                                                this.y0++;
                                                sparseIntArray3 = sparseIntArray5;
                                                arrayList14.add(Long.valueOf((stickerSet.id * 13) + 3321));
                                            }
                                            arrayList10 = arrayList8;
                                            arrayList10.add(x74Var3);
                                        }
                                    } else {
                                        tL_inputStickerSetID = q57.c0(stickerSetCovered.set);
                                        arrayList9 = new ArrayList<>();
                                        z5 = true;
                                        if (arrayList9 != null) {
                                        }
                                        arrayList10 = arrayList8;
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    sparseIntArray3 = sparseIntArray11;
                                    q57Var = q57Var2;
                                    i14 = 10;
                                    arrayList8 = arrayList19;
                                    sparseIntArray4 = sparseIntArray14;
                                    stickerSet = stickerSet4;
                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                        ArrayList<TLRPC.Document> arrayList35 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                        z5 = vh7.f4(stickerSetCovered);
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
                        q57Var2 = q57Var;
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
            niaVar = this.l0;
            if (z9) {
                niaVar.setItemAnimator(null);
            } else {
                niaVar.setItemAnimator(this.i1);
            }
            pia piaVar = this.t0;
            if (z3) {
                i12 = 0;
                piaVar.f();
            } else {
                i12 = 0;
                re8.a(new s82(this, arrayList15, (byte) 5), false).c(piaVar);
            }
            if (niaVar.N1) {
                niaVar.B0(i12);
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
        tL_emojiList = q57.e0(i20).R1;
        if (tL_emojiList != null) {
            i2 = 0;
            while (i2 < tL_emojiList.document_id.size()) {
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
        hashSet32.addAll(tL_emojiList2.document_id);
        hashSet = hashSet32;
        if (this.V0 == null) {
        }
        arrayList22.clear();
        long j22 = 13334;
        if (i21 != 0) {
        }
        jgb D2 = sgb.v(i20, false).D(getDialogId(), true);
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
        niaVar = this.l0;
        if (z9) {
        }
        pia piaVar2 = this.t0;
        if (z3) {
        }
        if (niaVar.N1) {
        }
    }

    public final void B() {
        hia hiaVar = this.j0;
        if (hiaVar == null) {
            return;
        }
        if (this.D1) {
            hiaVar.clearAnimation();
            hiaVar.setVisibility(0);
            hiaVar.animate().translationY(0.0f).start();
            return;
        }
        nia niaVar = this.l0;
        if (niaVar.getChildCount() <= 0) {
            hiaVar.setTranslationY(-an.M(52.0f));
            return;
        }
        View childAt = niaVar.getChildAt(0);
        if (RecyclerView.U(childAt) != this.a || !"searchbox".equals(childAt.getTag())) {
            hiaVar.setTranslationY(-an.M(52.0f));
        } else {
            hiaVar.setVisibility(0);
            hiaVar.setTranslationY(childAt.getY());
        }
    }

    public final void D(float f) {
        View view = this.q0;
        if (view != null) {
            float interpolation = d93.g.getInterpolation(x0h.a((((f * 800.0f) - 0.0f) / 120.0f) / 1.0f, 0.0f, 1.0f));
            view.setAlpha(interpolation);
            view.setScaleX(interpolation);
            view.setScaleY(interpolation * (l() ? -1 : 1));
        }
        ga2 ga2Var = this.r0;
        if (ga2Var != null) {
            float a = x0h.a((((f * 800.0f) - 30.0f) / 120.0f) / 1.0f, 0.0f, 1.0f);
            ga2Var.setAlpha(a);
            ga2Var.setScaleX(a);
            ga2Var.setScaleY(a * (l() ? -1 : 1));
        }
        float f3 = 800.0f * f;
        float f4 = f3 - 40.0f;
        float a2 = x0h.a(f4 / 700.0f, 0.0f, 1.0f);
        float a3 = x0h.a((f3 - 80.0f) / 700.0f, 0.0f, 1.0f);
        float a4 = x0h.a(f4 / 750.0f, 0.0f, 1.0f);
        float a5 = x0h.a((f3 - 30.0f) / 120.0f, 0.0f, 1.0f);
        d93 d93Var = d93.h;
        float interpolation2 = d93Var.getInterpolation(a2);
        float interpolation3 = d93Var.getInterpolation(a3);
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
        kia kiaVar = this.e0;
        kiaVar.setTranslationY(an.M(-5.0f) * f5);
        if (ga2Var != null) {
            ga2Var.setTranslationY(an.M(-5.0f) * f5);
        }
        this.e1 = (interpolation2 * 0.85f) + 0.15f;
        this.f1 = (interpolation3 * 0.925f) + 0.075f;
        kiaVar.invalidateOutline();
        if (ga2Var != null) {
            ga2Var.setAlpha(a5);
        }
        iia iiaVar = this.i0;
        iiaVar.setAlpha(a5);
        iiaVar.setScaleX(Math.min(this.e1, 1.0f));
        float pivotX = iiaVar.getPivotX();
        float sqrt = (float) Math.sqrt(Math.max(Math.pow(kiaVar.getHeight(), 2.0d) + (pivotX * pivotX), Math.pow(kiaVar.getHeight(), 2.0d) + Math.pow(kiaVar.getWidth() - pivotX, 2.0d)));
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
            float s = an.s(a4, (float) Math.sqrt(w50.y(height, height, 0.4f, width * width)), sqrt, childAt.getHeight() * 1.75f);
            if (Float.isNaN(s)) {
                s = 0.0f;
            }
            childAt.setScaleX(s);
            childAt.setScaleY(s);
        }
        while (true) {
            nia niaVar = this.l0;
            if (i >= niaVar.getChildCount()) {
                this.o0.invalidate();
                niaVar.invalidate();
                return;
            }
            View childAt2 = niaVar.getChildAt(i);
            if (childAt2 instanceof zia) {
                zia ziaVar = (zia) childAt2;
                float width2 = ((childAt2.getWidth() / 2.0f) + childAt2.getLeft()) - pivotX;
                float height2 = (childAt2.getHeight() / 2.0f) + childAt2.getTop();
                if (l()) {
                    height2 = getMeasuredHeight() - height2;
                }
                float s2 = an.s(a4, (float) Math.sqrt(w50.y(height2, height2, 0.2f, width2 * width2)), sqrt, childAt2.getHeight() * 1.75f);
                if (Float.isNaN(s2)) {
                    s2 = 0.0f;
                }
                ziaVar.setAnimatedScale(s2);
            }
            i++;
        }
    }

    public boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        return true;
    }

    public final long d() {
        return Math.max(450L, Math.min(55, this.T1 - this.S1) * 30);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.z0;
        tha thaVar = this.X1;
        if (i == i3) {
            if (((Integer) objArr[0]).intValue() == 5 || (((Integer) objArr[0]).intValue() == 0 && this.U)) {
                an.r(thaVar);
                an.h3(thaVar);
                return;
            }
            return;
        }
        if (i == e38.C0) {
            an.r(thaVar);
            an.h3(thaVar);
            return;
        }
        if (i == e38.E1) {
            an.r(thaVar);
            an.h3(thaVar);
            return;
        }
        if (i == e38.D0) {
            an.r(thaVar);
            an.h3(thaVar);
            return;
        }
        if (i != e38.r4) {
            if (i == e38.M3 && ((Long) objArr[0]).longValue() == mfe.h(this.c0).e()) {
                an.r(thaVar);
                an.h3(thaVar);
                return;
            }
            return;
        }
        wo0 wo0Var = new wo0((byte) 12);
        nia niaVar = this.l0;
        an.e0(niaVar, wo0Var);
        if (niaVar != null) {
            niaVar.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Integer num;
        nn nnVar = this.s1;
        if (nnVar != null && (num = this.c1) != null) {
            Rect bounds = nnVar.getBounds();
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
            float scrimDrawableTranslationY = getScrimDrawableTranslationY() + centerY + (!l ? an.M(b) : getMeasuredHeight() - (an.M(b) / 2.0f));
            float width = (bounds.width() * scaleY) / 2.0f;
            float height = (bounds.height() * scaleY) / 2.0f;
            this.t1.set((int) (intValue - width), (int) (scrimDrawableTranslationY - height), (int) (intValue + width), (int) (scrimDrawableTranslationY + height));
            nn nnVar2 = this.s1;
            Rect rect = this.t1;
            int i = rect.left;
            Rect rect2 = this.t1;
            nnVar2.setBounds(i, rect.top, (int) ((rect.width() / scaleY) + i), (int) ((rect2.height() / scaleY) + rect2.top));
            Rect rect3 = this.t1;
            canvas.scale(scaleY, scaleY, rect3.left, rect3.top);
            this.s1.draw(canvas);
            nn nnVar3 = this.s1;
            nnVar3.w = alpha;
            nnVar3.setBounds(bounds);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        zia ziaVar = this.w1;
        if (ziaVar == null || this.x1 == null || ziaVar.H == null) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, -getTranslationY());
        this.w1.H.setAlpha((int) (this.v1 * 255.0f));
        this.w1.H.setBounds(this.x1);
        this.w1.H.setColorFilter(new PorterDuffColorFilter(gr2.f(1.0f - this.q1, this.j1, this.r1), PorterDuff.Mode.SRC_IN));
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
            g19.t(this.s0.animate(), canScrollVertically ? 1.0f : 0.0f, 200L);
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
                x74 x74Var = (x74) arrayList.get(i6);
                if (x74Var.h) {
                    return;
                }
                boolean z3 = i6 + 1 == arrayList.size();
                i4 = this.B0.get(i6);
                this.E0.add(Long.valueOf(x74Var.b.id));
                boolean z4 = x74Var.h;
                ArrayList arrayList2 = x74Var.c;
                i2 = 24;
                i3 = z4 ? arrayList2.size() : Math.min(24, arrayList2.size());
                num = x74Var.c.size() > 24 ? Integer.valueOf(i4 + 1 + i3) : null;
                x74Var.h = true;
                i5 = x74Var.c.size();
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
                    post(new t74(this, num2.intValue() > i2 / 2 ? 1.5f : 3.5f, num.intValue(), b));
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

    public hjb getCollectionParticles() {
        hjb hjbVar = this.V1;
        if (hjbVar != null) {
            return hjbVar;
        }
        hjb hjbVar2 = new hjb(1, 8);
        this.V1 = hjbVar2;
        return hjbVar2;
    }

    public long getDialogId() {
        return mfe.h(this.c0).e();
    }

    public float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    public final void j() {
        int i = this.d0;
        if (i != 2) {
            String k = w50.k(new StringBuilder("emoji"), (i == 0 || i == 12 || i == 9 || i == 10) ? "status" : "reaction", "usehint");
            int i2 = kq7.g1().getInt(k, 0);
            if (i2 <= 3) {
                kq7.g1().edit().putInt(k, i2 + 1).apply();
            }
        }
    }

    public final boolean l() {
        int i = this.d0;
        return i == 5 || i == 10 || i == 12 || i == 15;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0022, code lost:
    
        if (r13.O.contains(java.lang.Long.valueOf(r15.documentId)) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, ao aoVar) {
        j();
        if (aoVar != null) {
            int i = this.d0;
            if (i == 0 || i == 12 || i == 9 || i == 10) {
            }
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = aoVar.getDocumentId();
            TLRPC.Document document = aoVar.document;
            int i2 = this.c0;
            if (document == null) {
                document = pn.e(i2, aoVar.documentId);
            }
            if (!(view instanceof zia)) {
                n(view, Long.valueOf(aoVar.documentId), document, null, null);
                return;
            }
            final zia ziaVar = (zia) view;
            if (ziaVar.s == null && (i == 0 || i == 12 || i == 9 || i == 10)) {
                q57.e0(i2).G1(tL_emojiStatus);
            }
            if (i != 0 && i != 12 && i != 9 && i != 10 && i != 2) {
                n(view, Long.valueOf(aoVar.documentId), document, ziaVar.s, null);
                return;
            }
            TLRPC.Document document2 = document;
            if (!E(ziaVar.s)) {
                n(view, Long.valueOf(aoVar.documentId), document2, ziaVar.s, null);
                return;
            }
            final qs7 qs7Var = new qs7(this, view, aoVar, document2, ziaVar, (byte) 20);
            if (this.z1 != null || this.s1 == null) {
                qs7Var.run();
                return;
            }
            ziaVar.b = true;
            final Rect rect = new Rect();
            kia kiaVar = this.e0;
            int left = kiaVar.getLeft();
            nia niaVar = this.l0;
            rect.set(ziaVar.getLeft() + niaVar.getLeft() + left, ziaVar.getTop() + niaVar.getTop() + kiaVar.getTop(), ziaVar.getRight() + niaVar.getLeft() + kiaVar.getLeft(), ziaVar.getBottom() + niaVar.getTop() + kiaVar.getTop());
            Drawable drawable = ziaVar.H;
            final pn m = drawable instanceof pn ? pn.m(i2, ((pn) drawable).h(), null, 7) : null;
            this.w1 = ziaVar;
            Rect rect2 = new Rect();
            this.x1 = rect2;
            rect2.set(rect);
            final boolean[] zArr = new boolean[1];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.z1 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vha
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    nn nnVar;
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float f = xr1.f(floatValue, floatValue, floatValue, 1.0f);
                    pja pjaVar = pja.this;
                    pjaVar.q1 = f;
                    pjaVar.v1 = 1.0f - ((float) Math.pow(floatValue, 10.0d));
                    an.a2(rect, pjaVar.t1, floatValue, pjaVar.x1);
                    float scaleX = ziaVar.getScaleX() * Math.max(1.0f, pjaVar.y1.getInterpolation(x0h.a((3.0f * floatValue) - 2.0f, 0.0f, 1.0f)));
                    pjaVar.x1.set((int) ayb.x(pjaVar.x1.width(), 2.0f, scaleX, r0.centerX()), (int) ayb.x(pjaVar.x1.height(), 2.0f, scaleX, pjaVar.x1.centerY()), (int) w50.B(pjaVar.x1.width(), 2.0f, scaleX, pjaVar.x1.centerX()), (int) w50.B(pjaVar.x1.height(), 2.0f, scaleX, pjaVar.x1.centerY()));
                    pjaVar.invalidate();
                    if (floatValue > 0.85f) {
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            return;
                        }
                        zArr2[0] = true;
                        qs7Var.run();
                        if (m == null || (nnVar = pjaVar.s1) == null) {
                            return;
                        }
                        nnVar.f();
                    }
                }
            });
            this.z1.addListener(new k8(this, zArr, qs7Var, (byte) 11));
            this.z1.setInterpolator(d93.h);
            this.z1.setDuration(260L);
            this.z1.start();
            return;
        }
        n(view, null, null, null, null);
    }

    public abstract void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num);

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
        int i = this.c0;
        e38.f(i).b(this, e38.C0);
        e38.f(i).b(this, e38.z0);
        e38.f(i).b(this, e38.E1);
        e38.f(i).b(this, e38.D0);
        e38.e().b(this, e38.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            e38.f(i).b(this, e38.M3);
        }
        nn nnVar = this.s1;
        if (nnVar != null) {
            nnVar.n = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setBigReactionAnimatedEmoji(null);
        this.M = false;
        int i = this.c0;
        e38.f(i).n(this, e38.C0);
        e38.f(i).n(this, e38.z0);
        e38.f(i).n(this, e38.E1);
        e38.f(i).n(this, e38.D0);
        e38.e().n(this, e38.r4);
        int i2 = this.d0;
        if (i2 == 0 || i2 == 12) {
            e38.f(i).n(this, e38.M3);
        }
        nn nnVar = this.s1;
        if (nnVar != null) {
            nnVar.n = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.d0 == 6) {
            this.v0.x1((getMeasuredWidth() / an.M(42.0f)) * 5);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = this.U0;
        int i3 = this.d0;
        if (z && i3 != 3 && i3 != 4) {
            float M = an.M(324.0f);
            Point point = an.q;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(M, point.x * 0.95f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.min(an.M(330.0f), point.y * 0.75f), TLObject.FLAG_31));
        } else if (i3 == 6) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (an.q.y * 0.35f), TLObject.FLAG_31));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(fja fjaVar) {
        Integer num = this.d2;
        if (num != null) {
        }
        this.Y1 = fjaVar;
        boolean z = this.U0;
        nia niaVar = this.l0;
        if (!z) {
            f();
            for (int i = 0; i < niaVar.getChildCount(); i++) {
                View childAt = niaVar.getChildAt(i);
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
        ofFloat.addUpdateListener(new sha(this, null == true ? 1 : 0));
        this.Z1.addListener(new e59((Object) this, (byte) 19));
        tha thaVar = new tha(this, null == true ? 1 : 0);
        tu5.f = true;
        tu5.e = true;
        tu5.g = false;
        if (tu5.d) {
            tu5.d = false;
        }
        tu5.c = thaVar;
        e38.e().k(e38.l1, 512);
        this.b2.d();
        this.Z1.setDuration(800L);
        niaVar.setLayerType(2, null);
        this.j0.setLayerType(2, null);
        this.i0.setLayerType(2, null);
        this.f0.setLayerType(2, null);
        ga2 ga2Var = this.r0;
        if (ga2Var != null) {
            ga2Var.setLayerType(2, null);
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

    public void setBackgroundDelegate(qia qiaVar) {
        this.b0 = qiaVar;
    }

    public void setDrawBackground(boolean z) {
        this.U0 = z;
        this.e0.setClipToOutline(z);
        ya1 ya1Var = this.f0;
        if (z) {
            ya1Var.setVisibility(0);
        } else {
            ya1Var.setVisibility(8);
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
        an.e0(this.l0, new wo0((byte) 25));
        int i = 0;
        while (true) {
            int childCount = this.h0.b.getChildCount();
            u54 u54Var = this.h0;
            if (i >= childCount) {
                u54Var.b.invalidate();
                return;
            }
            View childAt = u54Var.b.getChildAt(i);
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
        zia ziaVar = this.S;
        if (ziaVar != null) {
            ziaVar.f.f0(drawable);
        }
    }

    public void setLongPressEnabled(boolean z) {
        this.l1 = z;
    }

    public void setOnLongPressedListener(nja njaVar) {
        this.L = njaVar;
    }

    public void setRecentReactions(List<jm9> list) {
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
        nia niaVar = this.l0;
        if (niaVar != null) {
            for (int i = 0; i < niaVar.getChildCount(); i++) {
                if (niaVar.getChildAt(i) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i);
                    ao aoVar = ziaVar.e;
                    if (aoVar != null) {
                        ziaVar.d(hashSet.contains(Long.valueOf(aoVar.getDocumentId())), true);
                    } else {
                        ziaVar.d(hashSet.contains(0L), true);
                    }
                }
            }
            niaVar.invalidate();
        }
    }

    public void setSelectedReaction(jm9 jm9Var) {
        this.N.clear();
        this.N.add(jm9Var);
        nia niaVar = this.l0;
        if (niaVar != null) {
            for (int i = 0; i < niaVar.getChildCount(); i++) {
                if (niaVar.getChildAt(i) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i);
                    ziaVar.d(this.N.contains(ziaVar.x), true);
                }
            }
            niaVar.invalidate();
        }
        dia diaVar = this.m0;
        if (diaVar != null) {
            for (int i2 = 0; i2 < diaVar.getChildCount(); i2++) {
                if (diaVar.getChildAt(i2) instanceof zia) {
                    zia ziaVar2 = (zia) diaVar.getChildAt(i2);
                    ziaVar2.d(this.N.contains(ziaVar2.x), true);
                }
            }
            diaVar.invalidate();
        }
    }

    public void setSelectedReactions(ArrayList<String> arrayList) {
        this.N.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            this.N.add(jm9.b(str));
        }
        nia niaVar = this.l0;
        if (niaVar != null) {
            for (int i2 = 0; i2 < niaVar.getChildCount(); i2++) {
                if (niaVar.getChildAt(i2) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i2);
                    ziaVar.d(this.N.contains(ziaVar.x), true);
                }
            }
            niaVar.invalidate();
        }
    }

    public final void t(int i, int i2) {
        eia eiaVar = this.v0;
        View m = eiaVar.m(i);
        int K0 = eiaVar.K0();
        if ((m != null || Math.abs(i - K0) <= 72.0f) && pxa.c()) {
            a34 a34Var = new a34((byte) 4, this.l0.getContext(), this);
            a34Var.a = i;
            a34Var.p = i2;
            eiaVar.v0(a34Var);
            return;
        }
        int i3 = eiaVar.K0() < i ? 0 : 1;
        j97 j97Var = this.w0;
        j97Var.b = i3;
        j97Var.d(i, i2, false, false);
    }

    public final void u(String str, boolean z, boolean z2) {
        tha thaVar = this.N1;
        if (thaVar != null) {
            an.r(thaVar);
            this.N1 = null;
        }
        ob7 ob7Var = this.O1;
        if (ob7Var != null) {
            an.r(ob7Var);
            this.O1 = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        aja ajaVar = this.u0;
        hia hiaVar = this.j0;
        byte b = 1;
        if (isEmpty) {
            this.C1 = false;
            this.D1 = false;
            y(false, z);
            if (hiaVar != null) {
                hiaVar.d(true);
                hiaVar.c(false);
            }
            ajaVar.E(true);
            this.E1 = null;
        } else {
            boolean z3 = this.C1;
            boolean z4 = !z3;
            this.C1 = true;
            this.D1 = false;
            if (hiaVar != null) {
                hiaVar.f.b(2);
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
                ajaVar.E(false);
            } else if (!str.equals(this.E1)) {
                tha thaVar2 = new tha(this, b);
                this.N1 = thaVar2;
                an.i3(thaVar2, 120L);
            }
            this.E1 = str;
            String[] H0 = an.H0();
            if (!Arrays.equals(H0, f2)) {
                q57.e0(this.c0).P(H0, false);
            }
            f2 = H0;
            ob7 ob7Var2 = new ob7(this, str, z, z4, H0, (byte) 4);
            this.O1 = ob7Var2;
            an.i3(ob7Var2, z2 ? 425L : 0L);
            if (hiaVar != null) {
                hiaVar.f.b(2);
                hiaVar.c(z);
            }
        }
        B();
    }

    @Override // hrd
    public final void updateColors() {
        int u0;
        try {
            if (!this.p1 || (u0 = ord.u0(ord.p6, this.d1)) == this.j1) {
                return;
            }
            this.j1 = u0;
            this.Q.setColor(gr2.p(u0, 30));
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.j1, PorterDuff.Mode.SRC_IN);
            this.o1 = porterDuffColorFilter;
            pn pnVar = this.a1;
            if (pnVar != null) {
                pnVar.setColorFilter(porterDuffColorFilter);
            }
            nia niaVar = this.l0;
            if (niaVar != null) {
                niaVar.invalidate();
            }
            dia diaVar = this.m0;
            if (diaVar != null) {
                diaVar.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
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
        ofFloat.addUpdateListener(new sha(this, (byte) 3));
        this.m1.setDuration(200L);
        this.m1.setInterpolator(d93.f);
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
        nia niaVar = this.l0;
        if (niaVar != null) {
            for (int i = 0; i < niaVar.getChildCount(); i++) {
                if (niaVar.getChildAt(i) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i);
                    ao aoVar = ziaVar.e;
                    if (aoVar == null || aoVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = ziaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            ziaVar.e(z2, z);
                        }
                    } else {
                        ziaVar.e(z2, z);
                    }
                }
            }
            niaVar.invalidate();
        }
    }

    public final void x(nn nnVar, View view) {
        Integer num;
        this.r1 = (nnVar == null || (num = nnVar.J) == null) ? 0 : num.intValue();
        this.s1 = nnVar;
        this.u1 = view;
        if (this.M && nnVar != null) {
            nnVar.n = this;
        }
        invalidate();
    }

    public final void y(boolean z, boolean z2) {
        if (this.K1 == z) {
            return;
        }
        this.K1 = z;
        nia niaVar = this.l0;
        byte b = 0;
        niaVar.setVisibility(0);
        dia diaVar = this.m0;
        diaVar.setVisibility(0);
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
        ofFloat.addUpdateListener(new wha(this, z, b));
        this.J1.addListener(new jia(this, z, b));
        this.J1.setDuration(320L);
        this.J1.setInterpolator(d93.h);
        this.J1.start();
        g19.u(((View) niaVar.getParent()).animate().translationY((this.K1 && z2) ? -an.M(36.0f) : 0.0f).setUpdateListener(new sha(this, b2)), d93.f, 160L);
        if (this.K1 && z2) {
            diaVar.setPadding(an.M(5.0f), an.M(54.0f), an.M(5.0f), an.M(38.0f));
        } else {
            diaVar.setPadding(an.M(5.0f), an.M(54.0f), an.M(5.0f), an.M(38.0f));
        }
        f();
    }

    public final void z(Long l) {
        this.O.remove(l);
        nia niaVar = this.l0;
        if (niaVar != null) {
            int i = 0;
            boolean z = false;
            for (int i2 = 0; i2 < niaVar.getChildCount(); i2++) {
                if (niaVar.getChildAt(i2) instanceof zia) {
                    zia ziaVar = (zia) niaVar.getChildAt(i2);
                    ao aoVar = ziaVar.e;
                    if (aoVar == null || aoVar.getDocumentId() != l.longValue()) {
                        TLRPC.Document document = ziaVar.d;
                        if (document != null && document.id == l.longValue()) {
                            ziaVar.f();
                        }
                    } else {
                        ziaVar.f();
                    }
                    z = true;
                }
            }
            niaVar.invalidate();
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
            pia piaVar = this.t0;
            if (piaVar != null) {
                piaVar.g(i);
            }
        }
    }

    public void k() {
    }

    public void o() {
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setOnRecentClearedListener(oja ojaVar) {
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public void p(zia ziaVar, jm9 jm9Var) {
    }

    public void setSelectedReactions(HashSet<jm9> hashSet) {
        this.N = hashSet;
        HashSet hashSet2 = this.O;
        hashSet2.clear();
        ArrayList arrayList = new ArrayList(hashSet);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) != null && ((jm9) arrayList.get(i)).g != 0) {
                hashSet2.add(Long.valueOf(((jm9) arrayList.get(i)).g));
            }
        }
    }

    public pja(e eVar, Context context, boolean z, Integer num, int i, boolean z2, krd krdVar, int i2) {
        this(eVar, context, z, num, i, z2, krdVar, i2, ord.u0(ord.p6, krdVar));
    }

    public pja(e eVar, Context context, boolean z, Integer num, int i, krd krdVar) {
        this(eVar, context, z, num, i, true, krdVar, 16);
    }
}
