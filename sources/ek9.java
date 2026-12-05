// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ek9 extends e implements sa4 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public nj9 G;
    public nj9 H;
    public nj9 I;
    public usa J;
    public String K;
    public final si9 L;
    public nj9 M;
    public nj9 N;
    public vm4 O;
    public int P;
    public int Q;
    public float R;
    public FrameLayout S;
    public ValueAnimator T;
    public float U;
    public mm0 V;
    public w25 W;
    public di2 X;
    public boolean Y;
    public ValueAnimator Z;
    public final dn0 a;
    public int a0;
    public final long b;
    public LinearLayout b0;
    public final long c;
    public final String d;
    public final vj9 e;
    public fkc f;
    public h54 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public yx8 x;
    public boolean y;

    public ek9(long j, String str, long j2, hvb hvbVar) {
        super(null);
        this.a = new dn0(0, this, j63.h, 380L, false);
        this.L = new si9(this, (byte) 0);
        this.U = 1.0f;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = hvbVar;
        vj9 vj9Var = new vj9(this.currentAccount, j2, new ti9(this, 1 == true ? 1 : 0));
        boolean z = (j == 0 || j == nic.h(vj9Var.a).e()) ? false : true;
        vj9Var.w = z;
        if (z) {
            vj9Var.j();
        }
        this.e = vj9Var;
        vj9Var.o(false);
    }

    public static void o0(fhc fhcVar) {
        fhcVar.setVerticalFadingEdgeEnabled(true);
        fhcVar.setFadingEdgeLength(pl.M(24.0f));
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            this.s.setTranslationY((-pl.M(52.0f)) * f);
            at4.d(this.r, f);
        }
    }

    public final void Z(nj9 nj9Var, boolean z) {
        int M = pl.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        hm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(pl.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(nj9Var, j0f.c(40.0f, -2));
        frameLayout.setOnClickListener(new au8(nj9Var, (byte) 9));
        x6f.a(frameLayout);
        this.F.addView(frameLayout, j0f.t(-2, -2, 16, 0, 0, z ? 0 : -4, 0));
    }

    public final ArrayList a0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = o4b.v(this.currentAccount, false).H;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (starGift instanceof TL_stars.TL_starGift) {
                if (this.e.b.contains(Long.valueOf(starGift.id))) {
                    arrayList.add(starGift);
                } else if (starGift.availability_resale > 0) {
                    arrayList2.add(starGift);
                }
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean b0() {
        int M0;
        vj9 vj9Var = this.e;
        return (vj9Var.z || vj9Var.A || !(this.h.getLayoutManager() instanceof g96) || (M0 = ((g96) this.h.getLayoutManager()).M0()) == -1 || M0 < vj9Var.e.size() - 1) ? false : true;
    }

    public final void c0() {
        if (this.Y) {
            this.simpleActionBar.U(true, true);
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [vi9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 8));
        w0();
        v0();
        final byte b = 0;
        o4b.v(this.currentAccount, false).U();
        usa a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        this.J = a;
        a.setVisibility(8);
        usa usaVar = this.J;
        usaVar.N();
        usaVar.E0 = new p20(this, (byte) 21);
        this.J.setSearchFieldHint(ag6.M0(2131749945, null));
        bua buaVar = new bua(context, null);
        jwb.h(lvb.a7, getResourceProvider(), buaVar);
        this.fragmentView = buaVar;
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        h54 h54Var = new h54(this, new zo8(this, (byte) 10), new cj9(this), new ab8(this, (byte) 23), (byte) 2);
        this.h = h54Var;
        h54Var.g3.r = false;
        final byte b2 = 3;
        h54Var.setSpanCount(3);
        this.h.j(new qr7(this, (byte) 13));
        buaVar.addView(this.h, j0f.e(-1, -1, rt7.D1));
        yx8 yx8Var = new yx8(context, new View.OnClickListener(this) { // from class: vi9
            public final /* synthetic */ ek9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ek9 ek9Var = this.b;
                switch (b3) {
                    case 0:
                        vj9 vj9Var = ek9Var.e;
                        vj9Var.l.clear();
                        vj9Var.k.clear();
                        vj9Var.m.clear();
                        vj9Var.p();
                        break;
                    case 1:
                        ek9Var.j0();
                        break;
                    case 2:
                        ek9Var.c0();
                        break;
                    default:
                        ek9Var.d0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.x = yx8Var;
        this.y = false;
        yx8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        buaVar.addView(this.x, j0f.e(-1, -1, rt7.D1));
        vj9 vj9Var = this.e;
        if (vj9Var.e.isEmpty() && !vj9Var.z && vj9Var.A) {
            t0(true);
        }
        View view = new View(context);
        this.n = view;
        buaVar.addView(view, j0f.e(-1, 0, 48));
        baseSimpleGlass.j(buaVar, this.h, this.simpleActionBar, this.resourceProvider);
        jm0 jm0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        hj9 hj9Var = new hj9(this.currentAccount, this.resourceProvider, context);
        hm0 c = jm0Var.c(hj9Var, null, false);
        c.q(x1e.l(this.resourceProvider));
        c.s(pl.M(23.0f));
        c.r(pl.M(6.0f));
        hj9Var.setBackground(c);
        x6f.a(hj9Var);
        hj9Var.setOnClickListener(new o39(this, hj9Var, (byte) 5));
        hj9Var.setOnWidthChanged(new ti9(this, b));
        this.simpleActionBar.addView(hj9Var, j0f.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(hj9Var);
        this.V = x1e.l(this.resourceProvider);
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setOrientation(0);
        this.F.setClipChildren(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.E = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        this.E.setOverScrollMode(2);
        this.E.addView(this.F);
        this.E.setClipChildren(false);
        buaVar.addView(this.E, j0f.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(pl.M(4.0f), 0, pl.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final di2 di2Var = new di2(24, this.resourceProvider, context);
        this.X = di2Var;
        di2Var.b(lvb.h7, lvb.j7, lvb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(vj9Var.m(), false);
        di2Var.setDrawBackgroundAsArc(10);
        di2Var.setTranslationX(pl.M(4.0f));
        di2Var.setScaleX(0.8f);
        di2Var.setScaleY(0.8f);
        linearLayout2.addView(di2Var, j0f.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = lvb.G6;
        jwb.X(textView, i, this.resourceProvider);
        zt2.q(14.0f, 1, 2131749391, textView, null);
        linearLayout2.addView(textView, j0f.t(-2, -2, 16, 9, 0, 0, 0));
        int M = pl.M(20.0f);
        int i2 = lvb.Fi;
        int p1 = lvb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(lvb.i0(M, M, M, M, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        View view3 = this.s;
        hm0 c2 = jm0Var.c(view3, null, false);
        c2.q(x1e.l(this.resourceProvider));
        c2.r(pl.M(8.0f));
        c2.s(pl.M(20.0f));
        view3.setBackground(c2);
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: ui9
            public final /* synthetic */ ek9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                final byte b3 = 0;
                final byte b4 = 1;
                switch (b) {
                    case 0:
                        vj9 vj9Var2 = this.b.e;
                        if (vj9Var2 != null) {
                            if (vj9Var2.m()) {
                                vj9Var2.r(true, true, true);
                            } else {
                                vj9Var2.r(true, false, false);
                            }
                            di2Var.a(vj9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final ek9 ek9Var = this.b;
                        vj9 vj9Var3 = ek9Var.e;
                        if (ek9Var.Y) {
                            ny5 K = ny5.K(ek9Var, ek9Var.H);
                            K.b(R.drawable.menu_sort_value, ag6.M0(2131745810, null), new si9(ek9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, ag6.M0(2131745814, null), new si9(ek9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, ag6.M0(2131745812, null), new si9(ek9Var, (byte) 3), false);
                            boolean h = vj9Var3.h();
                            int i3 = (vj9Var3.f() ? 1 : 0) + (vj9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            b8[] b8VarArr = new b8[4];
                            final bw8 bw8Var = new bw8((Object) ek9Var, (Object) K, (Object) di2Var, (Object) b8VarArr, (byte) 11);
                            if (i3 > 1 && vj9Var3.h()) {
                                K.h(new Runnable() { // from class: bj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        bw8 bw8Var2 = bw8Var;
                                        ek9 ek9Var2 = ek9Var;
                                        switch (b6) {
                                            case 0:
                                                vj9 vj9Var4 = ek9Var2.e;
                                                vj9Var4.r(vj9Var4.s, !vj9Var4.t, vj9Var4.u);
                                                bw8Var2.run();
                                                break;
                                            case 1:
                                                vj9 vj9Var5 = ek9Var2.e;
                                                vj9Var5.r(!vj9Var5.s, vj9Var5.t, vj9Var5.u);
                                                bw8Var2.run();
                                                break;
                                            default:
                                                vj9 vj9Var6 = ek9Var2.e;
                                                vj9Var6.r(vj9Var6.s, vj9Var6.t, !vj9Var6.u);
                                                bw8Var2.run();
                                                break;
                                        }
                                    }
                                }, ag6.M0(2131749393, null), vj9Var3.t);
                                b8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && vj9Var3.g()) {
                                K.h(new Runnable() { // from class: bj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b4;
                                        bw8 bw8Var2 = bw8Var;
                                        ek9 ek9Var2 = ek9Var;
                                        switch (b6) {
                                            case 0:
                                                vj9 vj9Var4 = ek9Var2.e;
                                                vj9Var4.r(vj9Var4.s, !vj9Var4.t, vj9Var4.u);
                                                bw8Var2.run();
                                                break;
                                            case 1:
                                                vj9 vj9Var5 = ek9Var2.e;
                                                vj9Var5.r(!vj9Var5.s, vj9Var5.t, vj9Var5.u);
                                                bw8Var2.run();
                                                break;
                                            default:
                                                vj9 vj9Var6 = ek9Var2.e;
                                                vj9Var6.r(vj9Var6.s, vj9Var6.t, !vj9Var6.u);
                                                bw8Var2.run();
                                                break;
                                        }
                                    }
                                }, ag6.M0(2131749395, null), vj9Var3.s);
                                b8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && vj9Var3.f()) {
                                K.h(new Runnable() { // from class: bj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        bw8 bw8Var2 = bw8Var;
                                        ek9 ek9Var2 = ek9Var;
                                        switch (b6) {
                                            case 0:
                                                vj9 vj9Var4 = ek9Var2.e;
                                                vj9Var4.r(vj9Var4.s, !vj9Var4.t, vj9Var4.u);
                                                bw8Var2.run();
                                                break;
                                            case 1:
                                                vj9 vj9Var5 = ek9Var2.e;
                                                vj9Var5.r(!vj9Var5.s, vj9Var5.t, vj9Var5.u);
                                                bw8Var2.run();
                                                break;
                                            default:
                                                vj9 vj9Var6 = ek9Var2.e;
                                                vj9Var6.r(vj9Var6.s, vj9Var6.t, !vj9Var6.u);
                                                bw8Var2.run();
                                                break;
                                        }
                                    }
                                }, ag6.M0(2131749392, null), vj9Var3.u);
                                b8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.p0 = true;
                            K.d0(0.0f, pl.M(-8.0f));
                            ek9Var.q0(ek9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(linearLayout2, j0f.c(-1.0f, -2));
        x6f.b(this.s, 0.04f, 1.5f);
        buaVar.addView(this.s, j0f.e(-2, 56, 81));
        if (!vj9Var.g() || (!vj9Var.h() && !vj9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        View view4 = this.r;
        hm0 c3 = jm0Var.c(view4, null, false);
        c3.q(x1e.l(this.resourceProvider));
        c3.r(pl.M(8.0f));
        c3.s(pl.M(22.0f));
        view4.setBackground(c3);
        buaVar.addView(this.r, j0f.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new no2(R.drawable.msg_clearcache, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131749954, null));
        this.w.setText(spannableStringBuilder);
        jwb.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(pl.o());
        this.w.setPadding(pl.M(20.0f), 0, pl.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = pl.M(22.0f);
        int p12 = lvb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(lvb.i0(M2, M2, M2, M2, 0, p12, p12));
        this.w.setGravity(17);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: vi9
            public final /* synthetic */ ek9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b3 = b;
                ek9 ek9Var = this.b;
                switch (b3) {
                    case 0:
                        vj9 vj9Var2 = ek9Var.e;
                        vj9Var2.l.clear();
                        vj9Var2.k.clear();
                        vj9Var2.m.clear();
                        vj9Var2.p();
                        break;
                    case 1:
                        ek9Var.j0();
                        break;
                    case 2:
                        ek9Var.c0();
                        break;
                    default:
                        ek9Var.d0();
                        break;
                }
            }
        });
        this.r.addView(this.w, j0f.c(-1.0f, -2));
        this.r.setVisibility(8);
        x6f.b(this.r, 0.05f, 1.5f);
        onInsets(0, 0, 0, 0);
        int M3 = pl.M(6.0f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setPadding(M3, M3, M3, M3);
        hm0 c4 = getBaseSimpleGlass().c.c(frameLayout3, null, false);
        c4.q(this.V);
        c4.s(pl.M(20.0f));
        c4.r(M3);
        frameLayout3.setBackground(c4);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.outline_header_search);
        jwb.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, j0f.c(40.0f, 40));
        frameLayout3.setContentDescription(ag6.M0(2131745508, null));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: vi9
            public final /* synthetic */ ek9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b32 = b3;
                ek9 ek9Var = this.b;
                switch (b32) {
                    case 0:
                        vj9 vj9Var2 = ek9Var.e;
                        vj9Var2.l.clear();
                        vj9Var2.k.clear();
                        vj9Var2.m.clear();
                        vj9Var2.p();
                        break;
                    case 1:
                        ek9Var.j0();
                        break;
                    case 2:
                        ek9Var.c0();
                        break;
                    default:
                        ek9Var.d0();
                        break;
                }
            }
        });
        x6f.a(frameLayout3);
        this.F.addView(frameLayout3, j0f.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        final byte b4 = 1;
        nj9 nj9Var = new nj9(this.resourceProvider, context, true);
        this.G = nj9Var;
        Z(nj9Var, false);
        this.G.setOnClickListener(new View.OnClickListener(this) { // from class: vi9
            public final /* synthetic */ ek9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b32 = b4;
                ek9 ek9Var = this.b;
                switch (b32) {
                    case 0:
                        vj9 vj9Var2 = ek9Var.e;
                        vj9Var2.l.clear();
                        vj9Var2.k.clear();
                        vj9Var2.m.clear();
                        vj9Var2.p();
                        break;
                    case 1:
                        ek9Var.j0();
                        break;
                    case 2:
                        ek9Var.c0();
                        break;
                    default:
                        ek9Var.d0();
                        break;
                }
            }
        });
        s0();
        nj9 nj9Var2 = new nj9(this.resourceProvider, context, true);
        this.H = nj9Var2;
        nj9Var2.setSorting(vj9Var.q);
        Z(this.H, false);
        this.H.setOnClickListener(new View.OnClickListener(this) { // from class: ui9
            public final /* synthetic */ ek9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view42) {
                final byte b32 = 0;
                final byte b42 = 1;
                switch (b4) {
                    case 0:
                        vj9 vj9Var2 = this.b.e;
                        if (vj9Var2 != null) {
                            if (vj9Var2.m()) {
                                vj9Var2.r(true, true, true);
                            } else {
                                vj9Var2.r(true, false, false);
                            }
                            di2Var.a(vj9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final ek9 ek9Var = this.b;
                        vj9 vj9Var3 = ek9Var.e;
                        if (ek9Var.Y) {
                            ny5 K = ny5.K(ek9Var, ek9Var.H);
                            K.b(R.drawable.menu_sort_value, ag6.M0(2131745810, null), new si9(ek9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, ag6.M0(2131745814, null), new si9(ek9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, ag6.M0(2131745812, null), new si9(ek9Var, (byte) 3), false);
                            boolean h = vj9Var3.h();
                            int i3 = (vj9Var3.f() ? 1 : 0) + (vj9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            b8[] b8VarArr = new b8[4];
                            final bw8 bw8Var = new bw8((Object) ek9Var, (Object) K, (Object) di2Var, (Object) b8VarArr, (byte) 11);
                            if (i3 > 1 && vj9Var3.h()) {
                                K.h(new Runnable() { // from class: bj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b32;
                                        bw8 bw8Var2 = bw8Var;
                                        ek9 ek9Var2 = ek9Var;
                                        switch (b6) {
                                            case 0:
                                                vj9 vj9Var4 = ek9Var2.e;
                                                vj9Var4.r(vj9Var4.s, !vj9Var4.t, vj9Var4.u);
                                                bw8Var2.run();
                                                break;
                                            case 1:
                                                vj9 vj9Var5 = ek9Var2.e;
                                                vj9Var5.r(!vj9Var5.s, vj9Var5.t, vj9Var5.u);
                                                bw8Var2.run();
                                                break;
                                            default:
                                                vj9 vj9Var6 = ek9Var2.e;
                                                vj9Var6.r(vj9Var6.s, vj9Var6.t, !vj9Var6.u);
                                                bw8Var2.run();
                                                break;
                                        }
                                    }
                                }, ag6.M0(2131749393, null), vj9Var3.t);
                                b8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && vj9Var3.g()) {
                                K.h(new Runnable() { // from class: bj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b42;
                                        bw8 bw8Var2 = bw8Var;
                                        ek9 ek9Var2 = ek9Var;
                                        switch (b6) {
                                            case 0:
                                                vj9 vj9Var4 = ek9Var2.e;
                                                vj9Var4.r(vj9Var4.s, !vj9Var4.t, vj9Var4.u);
                                                bw8Var2.run();
                                                break;
                                            case 1:
                                                vj9 vj9Var5 = ek9Var2.e;
                                                vj9Var5.r(!vj9Var5.s, vj9Var5.t, vj9Var5.u);
                                                bw8Var2.run();
                                                break;
                                            default:
                                                vj9 vj9Var6 = ek9Var2.e;
                                                vj9Var6.r(vj9Var6.s, vj9Var6.t, !vj9Var6.u);
                                                bw8Var2.run();
                                                break;
                                        }
                                    }
                                }, ag6.M0(2131749395, null), vj9Var3.s);
                                b8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && vj9Var3.f()) {
                                K.h(new Runnable() { // from class: bj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        bw8 bw8Var2 = bw8Var;
                                        ek9 ek9Var2 = ek9Var;
                                        switch (b6) {
                                            case 0:
                                                vj9 vj9Var4 = ek9Var2.e;
                                                vj9Var4.r(vj9Var4.s, !vj9Var4.t, vj9Var4.u);
                                                bw8Var2.run();
                                                break;
                                            case 1:
                                                vj9 vj9Var5 = ek9Var2.e;
                                                vj9Var5.r(!vj9Var5.s, vj9Var5.t, vj9Var5.u);
                                                bw8Var2.run();
                                                break;
                                            default:
                                                vj9 vj9Var6 = ek9Var2.e;
                                                vj9Var6.r(vj9Var6.s, vj9Var6.t, !vj9Var6.u);
                                                bw8Var2.run();
                                                break;
                                        }
                                    }
                                }, ag6.M0(2131749392, null), vj9Var3.u);
                                b8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.p0 = true;
                            K.d0(0.0f, pl.M(-8.0f));
                            ek9Var.q0(ek9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        nj9 nj9Var3 = new nj9(this.resourceProvider, context, true);
        this.I = nj9Var3;
        nj9Var3.setValue(ag6.M0(2131750340, null));
        Z(this.I, false);
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: dj9
            public final /* synthetic */ ek9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b5 = b;
                Context context2 = context;
                ek9 ek9Var = this.b;
                switch (b5) {
                    case 0:
                        ek9Var.e0(context2);
                        break;
                    case 1:
                        ek9Var.f0(context2);
                        break;
                    default:
                        ek9Var.h0(context2);
                        break;
                }
            }
        });
        final byte b5 = 1;
        nj9 nj9Var4 = new nj9(this.resourceProvider, context, true);
        this.M = nj9Var4;
        nj9Var4.setValue(ag6.M0(2131750341, null));
        Z(this.M, false);
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: dj9
            public final /* synthetic */ ek9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b52 = b5;
                Context context2 = context;
                ek9 ek9Var = this.b;
                switch (b52) {
                    case 0:
                        ek9Var.e0(context2);
                        break;
                    case 1:
                        ek9Var.f0(context2);
                        break;
                    default:
                        ek9Var.h0(context2);
                        break;
                }
            }
        });
        nj9 nj9Var5 = new nj9(this.resourceProvider, context, true);
        this.N = nj9Var5;
        nj9Var5.setValue(ag6.M0(2131750333, null));
        Z(this.N, true);
        final byte b6 = 2;
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: dj9
            public final /* synthetic */ ek9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b52 = b6;
                Context context2 = context;
                ek9 ek9Var = this.b;
                switch (b52) {
                    case 0:
                        ek9Var.e0(context2);
                        break;
                    case 1:
                        ek9Var.f0(context2);
                        break;
                    default:
                        ek9Var.h0(context2);
                        break;
                }
            }
        });
        vm4 vm4Var = new vm4(getParentActivity());
        this.O = vm4Var;
        buaVar.addView(vm4Var, j0f.c(-1.0f, -1));
        n0(false, false);
        return buaVar;
    }

    public final void d0() {
        vj9 vj9Var = this.e;
        HashSet hashSet = vj9Var.l;
        HashSet hashSet2 = vj9Var.m;
        HashSet hashSet3 = vj9Var.k;
        boolean z = false;
        if (hashSet.isEmpty() && hashSet3.isEmpty() && hashSet2.isEmpty()) {
            boolean z2 = vj9Var.s;
            boolean z3 = vj9Var.t;
            boolean z4 = vj9Var.u;
            vj9Var.j();
            boolean z5 = (z2 == vj9Var.s && z3 == vj9Var.t && z4 == vj9Var.u) ? false : true;
            vj9Var.s = z2;
            vj9Var.t = z3;
            vj9Var.u = z4;
            if (!z5 && TextUtils.isEmpty(vj9Var.c)) {
                z = true;
            }
        }
        if (this.simpleActionBar.N) {
            pl.r(this.L);
            this.K = null;
            this.simpleActionBar.w(true);
        }
        vj9Var.s(null);
        vj9Var.l.clear();
        hashSet3.clear();
        hashSet2.clear();
        if (z) {
            vj9Var.s = vj9Var.g();
            vj9Var.t = vj9Var.h();
            vj9Var.u = vj9Var.f();
        } else {
            vj9Var.j();
        }
        di2 di2Var = this.X;
        if (di2Var != null) {
            di2Var.a(vj9Var.m(), true);
        }
        vj9Var.p();
    }

    public final void e0(Context context) {
        if (this.Y) {
            vj9 vj9Var = this.e;
            if (vj9Var.g.isEmpty()) {
                return;
            }
            ny5 ny5Var = new ny5(this, this.I, false, false);
            ny5Var.t = false;
            byte b = 1;
            ny5Var.p0 = true;
            ny5Var.d0(0.0f, pl.M(-8.0f));
            ny5Var.h0 = true;
            ny5Var.p = new oo1(ny5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(vj9Var.g);
            Collections.sort(arrayList, new wi9(this, b));
            h54 h54Var = new h54(this, new xi9(this, strArr, arrayList, b), new yi9(this, r13, b), null, (byte) 3);
            h54Var.g3.r = false;
            fhc[] fhcVarArr = {h54Var};
            o0(h54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            jwb.s(imageView, lvb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            bw3 bw3Var = new bw3(context, this.resourceProvider);
            bw3Var.setTextSize(1, 16.0f);
            bw3Var.setInputType(573441);
            bw3Var.setRawInputType(573441);
            jwb.D(bw3Var, lvb.A6, this.resourceProvider);
            jwb.l(bw3Var, 30, lvb.G6, this.resourceProvider);
            bw3Var.setCursorSize(pl.M(19.0f));
            bw3Var.setCursorWidth(1.5f);
            bw3Var.setHint(ag6.M0(2131749948, null));
            jwb.X(bw3Var, lvb.E8, this.resourceProvider);
            bw3Var.setBackground(null);
            frameLayout.addView(bw3Var, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            bw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                ny5Var.r(frameLayout, j0f.o(-1, 44));
                ny5Var.k();
            }
            if (!vj9Var.k.isEmpty()) {
                ny5Var.b(R.drawable.msg_select, ag6.M0(2131745342, null), new zi9(this, fhcVarArr, ny5Var, b), false);
            }
            ny5Var.q(h54Var);
            q0(this.I, ny5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(Context context) {
        if (this.Y) {
            vj9 vj9Var = this.e;
            if (vj9Var.h.isEmpty()) {
                return;
            }
            Object[] objArr = 0;
            ny5 ny5Var = new ny5(this, this.M, false, false);
            ny5Var.t = false;
            ny5Var.p0 = true;
            ny5Var.d0(0.0f, pl.M(-8.0f));
            ny5Var.h0 = true;
            ny5Var.p = new oo1(ny5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(vj9Var.h);
            Collections.sort(arrayList, new wi9(this, (byte) 0));
            h54 h54Var = new h54(this, new xi9(this, strArr, arrayList, 0 == true ? 1 : 0), new yi9(this, r13, 0 == true ? 1 : 0), null, (byte) 4);
            h54Var.g3.r = false;
            fhc[] fhcVarArr = {h54Var};
            o0(h54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            jwb.s(imageView, lvb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            bw3 bw3Var = new bw3(context, this.resourceProvider);
            bw3Var.setTextSize(1, 16.0f);
            bw3Var.setInputType(573441);
            bw3Var.setRawInputType(573441);
            jwb.D(bw3Var, lvb.A6, this.resourceProvider);
            jwb.l(bw3Var, 30, lvb.G6, this.resourceProvider);
            bw3Var.setCursorSize(pl.M(19.0f));
            bw3Var.setCursorWidth(1.5f);
            bw3Var.setHint(ag6.M0(2131749948, null));
            jwb.X(bw3Var, lvb.E8, this.resourceProvider);
            bw3Var.setBackground(null);
            frameLayout.addView(bw3Var, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            bw3Var.addTextChangedListener(new qz(strArr, h54Var, 0 == true ? 1 : 0, (byte) 14));
            if (arrayList.size() > 8) {
                ny5Var.r(frameLayout, j0f.o(-1, 44));
                ny5Var.k();
            }
            if (!vj9Var.l.isEmpty()) {
                ny5Var.b(R.drawable.msg_select, ag6.M0(2131745342, null), new zi9(this, fhcVarArr, ny5Var, objArr == true ? 1 : 0), false);
            }
            ny5Var.q(h54Var);
            q0(this.M, ny5Var);
        }
    }

    public final void g0(hj9 hj9Var) {
        if (this.simpleActionBar.N) {
            return;
        }
        ny5 K = ny5.K(this, hj9Var);
        hj9Var.b(K, new ti9(this, (byte) 2), new bc8((Object) this, (Object) hj9Var, (Object) K, (byte) 24));
    }

    public final void h0(Context context) {
        if (this.Y) {
            vj9 vj9Var = this.e;
            if (vj9Var.i.isEmpty()) {
                return;
            }
            ny5 ny5Var = new ny5(this, this.N, false, false);
            ny5Var.t = false;
            ny5Var.p0 = true;
            ny5Var.d0(0.0f, pl.M(-8.0f));
            ny5Var.h0 = true;
            ny5Var.p = new oo1(ny5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(vj9Var.i);
            Collections.sort(arrayList, new wi9(this, (byte) 2));
            byte b = 3;
            h54 h54Var = new h54(this, new xi9(this, strArr, arrayList, b), new yi9(this, r14, b), null, (byte) 5);
            h54Var.g3.r = false;
            fhc[] fhcVarArr = {h54Var};
            o0(h54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            jwb.s(imageView, lvb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            bw3 bw3Var = new bw3(context, this.resourceProvider);
            bw3Var.setTextSize(1, 16.0f);
            bw3Var.setInputType(573441);
            bw3Var.setRawInputType(573441);
            jwb.D(bw3Var, lvb.A6, this.resourceProvider);
            jwb.l(bw3Var, 30, lvb.G6, this.resourceProvider);
            bw3Var.setCursorSize(pl.M(19.0f));
            bw3Var.setCursorWidth(1.5f);
            bw3Var.setHint(ag6.M0(2131749948, null));
            jwb.X(bw3Var, lvb.E8, this.resourceProvider);
            bw3Var.setBackground(null);
            frameLayout.addView(bw3Var, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            bw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                ny5Var.r(frameLayout, j0f.o(-1, 44));
                ny5Var.k();
            }
            if (!vj9Var.m.isEmpty()) {
                ny5Var.b(R.drawable.msg_select, ag6.M0(2131745342, null), new zi9(this, fhcVarArr, ny5Var, (byte) 2), false);
            }
            ny5Var.q(h54Var);
            q0(this.N, ny5Var);
        }
    }

    public final /* synthetic */ void i0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(pl.M(6.0f) + num.intValue());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().H0) && mo2.h(getThemedColor(lvb.a7)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.Y) {
            ArrayList a0 = a0();
            if (a0.size() > 1 || this.e.b.size() > 1) {
                Activity parentActivity = getParentActivity();
                boolean z = false;
                ny5 ny5Var = new ny5(this, this.G, false, false);
                ny5Var.t = false;
                ny5Var.p0 = true;
                ny5Var.d0(0.0f, pl.M(-8.0f));
                ny5Var.h0 = true;
                ny5Var.p = new oo1(ny5Var, (byte) 5);
                String[] strArr = {""};
                byte b = 2;
                h54 h54Var = new h54(this, new xi9(this, strArr, a0, b), new yi9(this, r12, b), null, (byte) 1);
                h54Var.g3.r = false;
                fhc[] fhcVarArr = {h54Var};
                o0(h54Var);
                if (a0.size() > 8) {
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    ImageView imageView = new ImageView(parentActivity);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(R.drawable.smiles_inputsearch);
                    jwb.s(imageView, lvb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                    frameLayout.addView(imageView, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                    bw3 bw3Var = new bw3(parentActivity, this.resourceProvider);
                    bw3Var.setTextSize(1, 16.0f);
                    bw3Var.setInputType(573441);
                    bw3Var.setRawInputType(573441);
                    jwb.D(bw3Var, lvb.A6, this.resourceProvider);
                    jwb.l(bw3Var, 30, lvb.G6, this.resourceProvider);
                    bw3Var.setCursorSize(pl.M(19.0f));
                    bw3Var.setCursorWidth(1.5f);
                    bw3Var.setHint(ag6.M0(2131749948, null));
                    jwb.X(bw3Var, lvb.E8, this.resourceProvider);
                    bw3Var.setBackground(null);
                    frameLayout.addView(bw3Var, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                    bw3Var.addTextChangedListener(new qz(strArr, h54Var, z, (byte) 12));
                    ny5Var.r(frameLayout, j0f.o(-1, 44));
                    ny5Var.k();
                }
                ny5Var.q(h54Var);
                q0(this.G, ny5Var);
            }
        }
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == nic.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == nic.h(this.currentAccount).e()) {
                c41 b0 = c41.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = ag6.M0(2131752860, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                u31 O = b0.O(document, M0, ag6.a0(null, null, 2131752861, wx6.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                u31 O2 = c41.b0(this).O(tL_starGiftUnique.getDocument(), ag6.M0(2131752858, null), ag6.a0(null, null, 2131752859, uh3.r(this.currentAccount, j)));
                O2.s = false;
                O2.j();
            }
            this.O.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        ej9 ej9Var = new ej9(bundle, tL_starGiftUnique, j);
        zo5 zo5Var = this.parentLayout;
        if (zo5Var == null || !((ActionBarLayout) zo5Var).b) {
            presentFragment(ej9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof ly0) && z) {
                ((ly0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(ej9Var, false, z);
            }
        }
        fkc fkcVar = this.f;
        if (fkcVar != null) {
            fkcVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(fhc[] fhcVarArr, rfc rfcVar, View view) {
        Object obj = rfcVar.H;
        if (obj instanceof TL_stars.StarGift) {
            long j = ((TL_stars.StarGift) obj).id;
            vj9 vj9Var = this.e;
            ArrayList arrayList = new ArrayList(vj9Var.b);
            if (!arrayList.contains(Long.valueOf(j))) {
                int f = kh7.s1(this.currentAccount).n4.w.f();
                if (arrayList.size() >= f) {
                    pl.C3(-3.0f, view, null);
                    c41.b0(this).Q(R.raw.chats_infotip, 36, ag6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
                    return;
                }
                arrayList.add(Long.valueOf(j));
            } else {
                if (arrayList.size() <= 1) {
                    pl.C3(-3.0f, view, null);
                    return;
                }
                arrayList.remove(Long.valueOf(j));
            }
            ArrayList arrayList2 = vj9Var.b;
            if (!arrayList.isEmpty() && !arrayList.equals(arrayList2)) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                vj9Var.g.clear();
                vj9Var.h.clear();
                vj9Var.i.clear();
                vj9Var.k.clear();
                vj9Var.l.clear();
                vj9Var.m.clear();
                vj9Var.j = 0L;
                vj9Var.n();
                vj9Var.p();
            }
            w0();
            s0();
            fhc fhcVar = fhcVarArr[0];
            if (fhcVar != null) {
                fhcVar.g3.O(true);
            }
        }
    }

    public final void m0(rfc rfcVar) {
        Object obj = rfcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            d2b d2bVar = new d2b(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            d2bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            d2bVar.I2 = new cj9(this);
            showDialog(d2bVar);
        }
    }

    public final void n0(boolean z, boolean z2) {
        if (this.Y == z) {
            return;
        }
        this.Y = z;
        ValueAnimator valueAnimator = this.Z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z = null;
        }
        float f = z ? 0.0f : 1.0f;
        if (!z2) {
            this.R = f;
            u0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R, f);
        this.Z = ofFloat;
        ofFloat.addUpdateListener(new aj9(this, (byte) 0));
        this.Z.setInterpolator(j63.h);
        this.Z.setDuration(420L);
        this.Z.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null && nsaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, pl.m);
        }
        this.P = i2;
        this.Q = Math.max(i4, pl.n);
        if (this.h == null) {
            return;
        }
        int M = pl.M(40.0f) + dh0.h(this.P);
        int M2 = pl.M(47.0f);
        int i5 = -dh0.g(this.P);
        int i6 = (-dh0.g(this.Q)) - M2;
        pl.x3(this.h, pl.M(7.33f), i5, pl.M(7.33f), i6);
        this.h.setPadding(0, (pl.M(4.0f) + M) - i5, 0, (pl.M(56.0f) + this.Q) - i6);
        this.n.getLayoutParams().height = pl.M(6.0f) + M;
        this.n.requestLayout();
        pl.x3(this.x, 0, a.getCurrentActionBarHeight() + this.P, 0, 0);
        ((FrameLayout.LayoutParams) this.s.getLayoutParams()).bottomMargin = this.Q;
        ((FrameLayout.LayoutParams) this.r.getLayoutParams()).bottomMargin = this.Q;
        this.s.requestLayout();
        this.r.requestLayout();
        u0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int p1 = lvb.p1(0.1f, getThemedColor(lvb.Fi));
            if (p1 != this.a0) {
                this.a0 = p1;
                TextView textView = this.w;
                if (textView != null) {
                    lvb.F1(textView.getBackground(), p1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    lvb.F1(linearLayout.getBackground(), p1, true);
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void p0(boolean z) {
        if (this.S == null) {
            return;
        }
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, z ? 1.0f : 0.0f);
        this.T = ofFloat;
        ofFloat.addUpdateListener(new aj9(this, (byte) 1));
        this.T.setDuration(220L);
        this.T.setInterpolator(j63.f);
        this.T.start();
    }

    public final void q0(nj9 nj9Var, ny5 ny5Var) {
        if (nj9Var.getParent() instanceof FrameLayout) {
            r0((FrameLayout) nj9Var.getParent(), nj9Var, true, ny5Var);
        } else {
            ny5Var.c0();
        }
    }

    public final void r0(FrameLayout frameLayout, View view, boolean z, ny5 ny5Var) {
        wsa simpleMenuOverlay = getSimpleMenuOverlay();
        w25 w25Var = this.W;
        if (w25Var == null) {
            w25Var = new w25(getBaseSimpleGlass(), this.V, this.resourceProvider, pl.M(6.0f));
            this.W = w25Var;
        }
        if (w25Var.f(frameLayout, view, z, simpleMenuOverlay, ny5Var)) {
            simpleMenuOverlay.setOnClosed(new dd(ny5Var.G, (byte) 5));
        } else {
            ny5Var.c0();
        }
    }

    public final void s0() {
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        this.G.setValue(size <= 1 ? ag6.M0(2131749967, null) : ag6.H(',', "Gift2ResaleFilterCollections", size));
    }

    public final void t0(boolean z) {
        yx8 yx8Var = this.x;
        if (yx8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        yx8Var.setVisibility(0);
        this.x.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(j63.h).setDuration(320L).setListener(new ki4((byte) 27, this, z)).start();
    }

    public final void u0() {
        if (this.E == null) {
            return;
        }
        float f = this.R;
        float M = pl.M(47.0f) * f;
        this.E.setTranslationY((dh0.h(this.P) - pl.M(6.0f)) - M);
        this.E.setAlpha(1.0f - f);
        this.E.setVisibility(f >= 1.0f ? 8 : 0);
        float f2 = -M;
        this.h.setTranslationY(f2);
        this.n.setTranslationY(f2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar == null) {
            return;
        }
        int i = this.e.f;
        nsaVar.setSubtitle(i <= 0 ? ag6.M0(2131749946, null) : ag6.H(',', "Gift2ListingsCount", i));
    }

    public final void w0() {
        if (this.simpleActionBar == null) {
            return;
        }
        ArrayList arrayList = this.e.b;
        int size = arrayList.size();
        String str = null;
        String str2 = this.d;
        if (size == 1) {
            int i = 0;
            long longValue = ((Long) arrayList.get(0)).longValue();
            ArrayList arrayList2 = o4b.v(this.currentAccount, false).H;
            int size2 = arrayList2.size();
            while (true) {
                if (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    if (starGift.id == longValue && !TextUtils.isEmpty(starGift.title)) {
                        str = starGift.title;
                        break;
                    }
                } else if (longValue == this.c) {
                    str = str2;
                }
            }
        }
        if (str == null) {
            if (arrayList.size() != 1) {
                str2 = ag6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
