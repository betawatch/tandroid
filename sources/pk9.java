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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class pk9 extends e implements wa4 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public yj9 G;
    public yj9 H;
    public yj9 I;
    public hta J;
    public String K;
    public final dj9 L;
    public yj9 M;
    public yj9 N;
    public xm4 O;
    public int P;
    public int Q;
    public float R;
    public FrameLayout S;
    public ValueAnimator T;
    public float U;
    public rm0 V;
    public c35 W;
    public ii2 X;
    public boolean Y;
    public ValueAnimator Z;
    public final in0 a;
    public int a0;
    public final long b;
    public LinearLayout b0;
    public final long c;
    public final String d;
    public final gk9 e;
    public mkc f;
    public l54 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public gy8 x;
    public boolean y;

    public pk9(long j, String str, long j2, nvb nvbVar) {
        super(null);
        this.a = new in0(0, this, n63.h, 380L, false);
        this.L = new dj9(this, (byte) 0);
        this.U = 1.0f;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = nvbVar;
        gk9 gk9Var = new gk9(this.currentAccount, j2, new ej9(this, 1 == true ? 1 : 0));
        boolean z = (j == 0 || j == uic.h(gk9Var.a).e()) ? false : true;
        gk9Var.w = z;
        if (z) {
            gk9Var.j();
        }
        this.e = gk9Var;
        gk9Var.o(false);
    }

    public static void o0(mhc mhcVar) {
        mhcVar.setVerticalFadingEdgeEnabled(true);
        mhcVar.setFadingEdgeLength(ul.M(24.0f));
    }

    public final void Z(yj9 yj9Var, boolean z) {
        int M = ul.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        lm0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(ul.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(yj9Var, n0f.c(40.0f, -2));
        frameLayout.setOnClickListener(new gu8(yj9Var, (byte) 9));
        b7f.a(frameLayout);
        this.F.addView(frameLayout, n0f.t(-2, -2, 16, 0, 0, z ? 0 : -4, 0));
    }

    public final ArrayList a0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = x4b.v(this.currentAccount, false).H;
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
        gk9 gk9Var = this.e;
        return (gk9Var.z || gk9Var.A || !(this.h.getLayoutManager() instanceof l96) || (M0 = ((l96) this.h.getLayoutManager()).M0()) == -1 || M0 < gk9Var.e.size() - 1) ? false : true;
    }

    public final void c0() {
        if (this.Y) {
            this.simpleActionBar.V(true, true);
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [gj9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 8));
        w0();
        v0();
        final byte b = 0;
        x4b.v(this.currentAccount, false).U();
        hta a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
        this.J = a;
        a.setVisibility(8);
        hta htaVar = this.J;
        htaVar.N();
        htaVar.E0 = new u20(this, (byte) 21);
        this.J.setSearchFieldHint(fg6.M0(2131749946, null));
        kua kuaVar = new kua(context, null);
        qwb.h(svb.a7, getResourceProvider(), kuaVar);
        this.fragmentView = kuaVar;
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        l54 l54Var = new l54(this, new hp8(this, (byte) 10), new nj9(this), new hb8(this, (byte) 22), (byte) 2);
        this.h = l54Var;
        l54Var.h3.r = false;
        final byte b2 = 3;
        l54Var.setSpanCount(3);
        this.h.j(new wr7(this, (byte) 13));
        kuaVar.addView(this.h, n0f.e(-1, -1, yt7.D1));
        gy8 gy8Var = new gy8(context, new View.OnClickListener(this) { // from class: gj9
            public final /* synthetic */ pk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                pk9 pk9Var = this.b;
                switch (b3) {
                    case 0:
                        gk9 gk9Var = pk9Var.e;
                        gk9Var.l.clear();
                        gk9Var.k.clear();
                        gk9Var.m.clear();
                        gk9Var.p();
                        break;
                    case 1:
                        pk9Var.j0();
                        break;
                    case 2:
                        pk9Var.c0();
                        break;
                    default:
                        pk9Var.d0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.x = gy8Var;
        this.y = false;
        gy8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        kuaVar.addView(this.x, n0f.e(-1, -1, yt7.D1));
        gk9 gk9Var = this.e;
        if (gk9Var.e.isEmpty() && !gk9Var.z && gk9Var.A) {
            t0(true);
        }
        View view = new View(context);
        this.n = view;
        kuaVar.addView(view, n0f.e(-1, 0, 48));
        baseSimpleGlass.j(kuaVar, this.h, this.simpleActionBar, this.resourceProvider);
        nm0 nm0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        sj9 sj9Var = new sj9(this.currentAccount, this.resourceProvider, context);
        lm0 c = nm0Var.c(sj9Var, null, false);
        c.q(c2e.l(this.resourceProvider));
        c.s(ul.M(23.0f));
        c.r(ul.M(6.0f));
        sj9Var.setBackground(c);
        b7f.a(sj9Var);
        sj9Var.setOnClickListener(new x39(this, sj9Var, (byte) 5));
        sj9Var.setOnWidthChanged(new ej9(this, b));
        this.simpleActionBar.addView(sj9Var, n0f.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(sj9Var);
        this.V = c2e.l(this.resourceProvider);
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
        kuaVar.addView(this.E, n0f.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(ul.M(4.0f), 0, ul.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final ii2 ii2Var = new ii2(24, this.resourceProvider, context);
        this.X = ii2Var;
        ii2Var.b(svb.h7, svb.j7, svb.k7);
        ii2Var.setDrawUnchecked(true);
        ii2Var.a(gk9Var.m(), false);
        ii2Var.setDrawBackgroundAsArc(10);
        ii2Var.setTranslationX(ul.M(4.0f));
        ii2Var.setScaleX(0.8f);
        ii2Var.setScaleY(0.8f);
        linearLayout2.addView(ii2Var, n0f.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = svb.G6;
        qwb.X(textView, i, this.resourceProvider);
        gu2.q(14.0f, 1, 2131749392, textView, null);
        linearLayout2.addView(textView, n0f.t(-2, -2, 16, 9, 0, 0, 0));
        int M = ul.M(20.0f);
        int i2 = svb.Di;
        int r1 = svb.r1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(svb.i0(M, M, M, M, 0, r1, r1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        View view3 = this.s;
        lm0 c2 = nm0Var.c(view3, null, false);
        c2.q(c2e.l(this.resourceProvider));
        c2.r(ul.M(8.0f));
        c2.s(ul.M(20.0f));
        view3.setBackground(c2);
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: fj9
            public final /* synthetic */ pk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                final byte b3 = 0;
                final byte b4 = 1;
                switch (b) {
                    case 0:
                        gk9 gk9Var2 = this.b.e;
                        if (gk9Var2 != null) {
                            if (gk9Var2.m()) {
                                gk9Var2.r(true, true, true);
                            } else {
                                gk9Var2.r(true, false, false);
                            }
                            ii2Var.a(gk9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final pk9 pk9Var = this.b;
                        gk9 gk9Var3 = pk9Var.e;
                        if (pk9Var.Y) {
                            sy5 K = sy5.K(pk9Var, pk9Var.H);
                            K.b(R.drawable.menu_sort_value, fg6.M0(2131745811, null), new dj9(pk9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, fg6.M0(2131745815, null), new dj9(pk9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, fg6.M0(2131745813, null), new dj9(pk9Var, (byte) 3), false);
                            boolean h = gk9Var3.h();
                            int i3 = (gk9Var3.f() ? 1 : 0) + (gk9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            c8[] c8VarArr = new c8[4];
                            final iw8 iw8Var = new iw8((Object) pk9Var, (Object) K, (Object) ii2Var, (Object) c8VarArr, (byte) 11);
                            if (i3 > 1 && gk9Var3.h()) {
                                K.h(new Runnable() { // from class: mj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b3;
                                        iw8 iw8Var2 = iw8Var;
                                        pk9 pk9Var2 = pk9Var;
                                        switch (b6) {
                                            case 0:
                                                gk9 gk9Var4 = pk9Var2.e;
                                                gk9Var4.r(gk9Var4.s, !gk9Var4.t, gk9Var4.u);
                                                iw8Var2.run();
                                                break;
                                            case 1:
                                                gk9 gk9Var5 = pk9Var2.e;
                                                gk9Var5.r(!gk9Var5.s, gk9Var5.t, gk9Var5.u);
                                                iw8Var2.run();
                                                break;
                                            default:
                                                gk9 gk9Var6 = pk9Var2.e;
                                                gk9Var6.r(gk9Var6.s, gk9Var6.t, !gk9Var6.u);
                                                iw8Var2.run();
                                                break;
                                        }
                                    }
                                }, fg6.M0(2131749394, null), gk9Var3.t);
                                c8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && gk9Var3.g()) {
                                K.h(new Runnable() { // from class: mj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b4;
                                        iw8 iw8Var2 = iw8Var;
                                        pk9 pk9Var2 = pk9Var;
                                        switch (b6) {
                                            case 0:
                                                gk9 gk9Var4 = pk9Var2.e;
                                                gk9Var4.r(gk9Var4.s, !gk9Var4.t, gk9Var4.u);
                                                iw8Var2.run();
                                                break;
                                            case 1:
                                                gk9 gk9Var5 = pk9Var2.e;
                                                gk9Var5.r(!gk9Var5.s, gk9Var5.t, gk9Var5.u);
                                                iw8Var2.run();
                                                break;
                                            default:
                                                gk9 gk9Var6 = pk9Var2.e;
                                                gk9Var6.r(gk9Var6.s, gk9Var6.t, !gk9Var6.u);
                                                iw8Var2.run();
                                                break;
                                        }
                                    }
                                }, fg6.M0(2131749396, null), gk9Var3.s);
                                c8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && gk9Var3.f()) {
                                K.h(new Runnable() { // from class: mj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        iw8 iw8Var2 = iw8Var;
                                        pk9 pk9Var2 = pk9Var;
                                        switch (b6) {
                                            case 0:
                                                gk9 gk9Var4 = pk9Var2.e;
                                                gk9Var4.r(gk9Var4.s, !gk9Var4.t, gk9Var4.u);
                                                iw8Var2.run();
                                                break;
                                            case 1:
                                                gk9 gk9Var5 = pk9Var2.e;
                                                gk9Var5.r(!gk9Var5.s, gk9Var5.t, gk9Var5.u);
                                                iw8Var2.run();
                                                break;
                                            default:
                                                gk9 gk9Var6 = pk9Var2.e;
                                                gk9Var6.r(gk9Var6.s, gk9Var6.t, !gk9Var6.u);
                                                iw8Var2.run();
                                                break;
                                        }
                                    }
                                }, fg6.M0(2131749393, null), gk9Var3.u);
                                c8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.q0 = true;
                            K.d0(0.0f, ul.M(-8.0f));
                            pk9Var.q0(pk9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(linearLayout2, n0f.c(-1.0f, -2));
        b7f.b(this.s, 0.04f, 1.5f);
        kuaVar.addView(this.s, n0f.e(-2, 56, 81));
        if (!gk9Var.g() || (!gk9Var.h() && !gk9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        View view4 = this.r;
        lm0 c3 = nm0Var.c(view4, null, false);
        c3.q(c2e.l(this.resourceProvider));
        c3.r(ul.M(8.0f));
        c3.s(ul.M(22.0f));
        view4.setBackground(c3);
        kuaVar.addView(this.r, n0f.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new ro2(R.drawable.msg_clearcache, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131749955, null));
        this.w.setText(spannableStringBuilder);
        qwb.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(ul.o());
        this.w.setPadding(ul.M(20.0f), 0, ul.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = ul.M(22.0f);
        int r12 = svb.r1(0.1f, getThemedColor(i2));
        textView2.setBackground(svb.i0(M2, M2, M2, M2, 0, r12, r12));
        this.w.setGravity(17);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: gj9
            public final /* synthetic */ pk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b3 = b;
                pk9 pk9Var = this.b;
                switch (b3) {
                    case 0:
                        gk9 gk9Var2 = pk9Var.e;
                        gk9Var2.l.clear();
                        gk9Var2.k.clear();
                        gk9Var2.m.clear();
                        gk9Var2.p();
                        break;
                    case 1:
                        pk9Var.j0();
                        break;
                    case 2:
                        pk9Var.c0();
                        break;
                    default:
                        pk9Var.d0();
                        break;
                }
            }
        });
        this.r.addView(this.w, n0f.c(-1.0f, -2));
        this.r.setVisibility(8);
        b7f.b(this.r, 0.05f, 1.5f);
        onInsets(0, 0, 0, 0);
        int M3 = ul.M(6.0f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setPadding(M3, M3, M3, M3);
        lm0 c4 = getBaseSimpleGlass().c.c(frameLayout3, null, false);
        c4.q(this.V);
        c4.s(ul.M(20.0f));
        c4.r(M3);
        frameLayout3.setBackground(c4);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.outline_header_search);
        qwb.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, n0f.c(40.0f, 40));
        frameLayout3.setContentDescription(fg6.M0(2131745509, null));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: gj9
            public final /* synthetic */ pk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b32 = b3;
                pk9 pk9Var = this.b;
                switch (b32) {
                    case 0:
                        gk9 gk9Var2 = pk9Var.e;
                        gk9Var2.l.clear();
                        gk9Var2.k.clear();
                        gk9Var2.m.clear();
                        gk9Var2.p();
                        break;
                    case 1:
                        pk9Var.j0();
                        break;
                    case 2:
                        pk9Var.c0();
                        break;
                    default:
                        pk9Var.d0();
                        break;
                }
            }
        });
        b7f.a(frameLayout3);
        this.F.addView(frameLayout3, n0f.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        final byte b4 = 1;
        yj9 yj9Var = new yj9(this.resourceProvider, context, true);
        this.G = yj9Var;
        Z(yj9Var, false);
        this.G.setOnClickListener(new View.OnClickListener(this) { // from class: gj9
            public final /* synthetic */ pk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b32 = b4;
                pk9 pk9Var = this.b;
                switch (b32) {
                    case 0:
                        gk9 gk9Var2 = pk9Var.e;
                        gk9Var2.l.clear();
                        gk9Var2.k.clear();
                        gk9Var2.m.clear();
                        gk9Var2.p();
                        break;
                    case 1:
                        pk9Var.j0();
                        break;
                    case 2:
                        pk9Var.c0();
                        break;
                    default:
                        pk9Var.d0();
                        break;
                }
            }
        });
        s0();
        yj9 yj9Var2 = new yj9(this.resourceProvider, context, true);
        this.H = yj9Var2;
        yj9Var2.setSorting(gk9Var.q);
        Z(this.H, false);
        this.H.setOnClickListener(new View.OnClickListener(this) { // from class: fj9
            public final /* synthetic */ pk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view42) {
                final byte b32 = 0;
                final byte b42 = 1;
                switch (b4) {
                    case 0:
                        gk9 gk9Var2 = this.b.e;
                        if (gk9Var2 != null) {
                            if (gk9Var2.m()) {
                                gk9Var2.r(true, true, true);
                            } else {
                                gk9Var2.r(true, false, false);
                            }
                            ii2Var.a(gk9Var2.m(), true);
                            break;
                        }
                        break;
                    default:
                        final pk9 pk9Var = this.b;
                        gk9 gk9Var3 = pk9Var.e;
                        if (pk9Var.Y) {
                            sy5 K = sy5.K(pk9Var, pk9Var.H);
                            K.b(R.drawable.menu_sort_value, fg6.M0(2131745811, null), new dj9(pk9Var, (byte) 1), false);
                            final byte b5 = 2;
                            K.b(R.drawable.menu_sort_date, fg6.M0(2131745815, null), new dj9(pk9Var, (byte) 2), false);
                            K.b(R.drawable.menu_sort_number, fg6.M0(2131745813, null), new dj9(pk9Var, (byte) 3), false);
                            boolean h = gk9Var3.h();
                            int i3 = (gk9Var3.f() ? 1 : 0) + (gk9Var3.g() ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            c8[] c8VarArr = new c8[4];
                            final iw8 iw8Var = new iw8((Object) pk9Var, (Object) K, (Object) ii2Var, (Object) c8VarArr, (byte) 11);
                            if (i3 > 1 && gk9Var3.h()) {
                                K.h(new Runnable() { // from class: mj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b32;
                                        iw8 iw8Var2 = iw8Var;
                                        pk9 pk9Var2 = pk9Var;
                                        switch (b6) {
                                            case 0:
                                                gk9 gk9Var4 = pk9Var2.e;
                                                gk9Var4.r(gk9Var4.s, !gk9Var4.t, gk9Var4.u);
                                                iw8Var2.run();
                                                break;
                                            case 1:
                                                gk9 gk9Var5 = pk9Var2.e;
                                                gk9Var5.r(!gk9Var5.s, gk9Var5.t, gk9Var5.u);
                                                iw8Var2.run();
                                                break;
                                            default:
                                                gk9 gk9Var6 = pk9Var2.e;
                                                gk9Var6.r(gk9Var6.s, gk9Var6.t, !gk9Var6.u);
                                                iw8Var2.run();
                                                break;
                                        }
                                    }
                                }, fg6.M0(2131749394, null), gk9Var3.t);
                                c8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && gk9Var3.g()) {
                                K.h(new Runnable() { // from class: mj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b42;
                                        iw8 iw8Var2 = iw8Var;
                                        pk9 pk9Var2 = pk9Var;
                                        switch (b6) {
                                            case 0:
                                                gk9 gk9Var4 = pk9Var2.e;
                                                gk9Var4.r(gk9Var4.s, !gk9Var4.t, gk9Var4.u);
                                                iw8Var2.run();
                                                break;
                                            case 1:
                                                gk9 gk9Var5 = pk9Var2.e;
                                                gk9Var5.r(!gk9Var5.s, gk9Var5.t, gk9Var5.u);
                                                iw8Var2.run();
                                                break;
                                            default:
                                                gk9 gk9Var6 = pk9Var2.e;
                                                gk9Var6.r(gk9Var6.s, gk9Var6.t, !gk9Var6.u);
                                                iw8Var2.run();
                                                break;
                                        }
                                    }
                                }, fg6.M0(2131749396, null), gk9Var3.s);
                                c8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && gk9Var3.f()) {
                                K.h(new Runnable() { // from class: mj9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = b5;
                                        iw8 iw8Var2 = iw8Var;
                                        pk9 pk9Var2 = pk9Var;
                                        switch (b6) {
                                            case 0:
                                                gk9 gk9Var4 = pk9Var2.e;
                                                gk9Var4.r(gk9Var4.s, !gk9Var4.t, gk9Var4.u);
                                                iw8Var2.run();
                                                break;
                                            case 1:
                                                gk9 gk9Var5 = pk9Var2.e;
                                                gk9Var5.r(!gk9Var5.s, gk9Var5.t, gk9Var5.u);
                                                iw8Var2.run();
                                                break;
                                            default:
                                                gk9 gk9Var6 = pk9Var2.e;
                                                gk9Var6.r(gk9Var6.s, gk9Var6.t, !gk9Var6.u);
                                                iw8Var2.run();
                                                break;
                                        }
                                    }
                                }, fg6.M0(2131749393, null), gk9Var3.u);
                                c8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.q0 = true;
                            K.d0(0.0f, ul.M(-8.0f));
                            pk9Var.q0(pk9Var.H, K);
                            break;
                        }
                        break;
                }
            }
        });
        yj9 yj9Var3 = new yj9(this.resourceProvider, context, true);
        this.I = yj9Var3;
        yj9Var3.setValue(fg6.M0(2131750341, null));
        Z(this.I, false);
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: oj9
            public final /* synthetic */ pk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b5 = b;
                Context context2 = context;
                pk9 pk9Var = this.b;
                switch (b5) {
                    case 0:
                        pk9Var.e0(context2);
                        break;
                    case 1:
                        pk9Var.f0(context2);
                        break;
                    default:
                        pk9Var.h0(context2);
                        break;
                }
            }
        });
        final byte b5 = 1;
        yj9 yj9Var4 = new yj9(this.resourceProvider, context, true);
        this.M = yj9Var4;
        yj9Var4.setValue(fg6.M0(2131750342, null));
        Z(this.M, false);
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: oj9
            public final /* synthetic */ pk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b52 = b5;
                Context context2 = context;
                pk9 pk9Var = this.b;
                switch (b52) {
                    case 0:
                        pk9Var.e0(context2);
                        break;
                    case 1:
                        pk9Var.f0(context2);
                        break;
                    default:
                        pk9Var.h0(context2);
                        break;
                }
            }
        });
        yj9 yj9Var5 = new yj9(this.resourceProvider, context, true);
        this.N = yj9Var5;
        yj9Var5.setValue(fg6.M0(2131750334, null));
        Z(this.N, true);
        final byte b6 = 2;
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: oj9
            public final /* synthetic */ pk9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                byte b52 = b6;
                Context context2 = context;
                pk9 pk9Var = this.b;
                switch (b52) {
                    case 0:
                        pk9Var.e0(context2);
                        break;
                    case 1:
                        pk9Var.f0(context2);
                        break;
                    default:
                        pk9Var.h0(context2);
                        break;
                }
            }
        });
        xm4 xm4Var = new xm4(getParentActivity());
        this.O = xm4Var;
        kuaVar.addView(xm4Var, n0f.c(-1.0f, -1));
        n0(false, false);
        return kuaVar;
    }

    public final void d0() {
        gk9 gk9Var = this.e;
        HashSet hashSet = gk9Var.l;
        HashSet hashSet2 = gk9Var.m;
        HashSet hashSet3 = gk9Var.k;
        boolean z = false;
        if (hashSet.isEmpty() && hashSet3.isEmpty() && hashSet2.isEmpty()) {
            boolean z2 = gk9Var.s;
            boolean z3 = gk9Var.t;
            boolean z4 = gk9Var.u;
            gk9Var.j();
            boolean z5 = (z2 == gk9Var.s && z3 == gk9Var.t && z4 == gk9Var.u) ? false : true;
            gk9Var.s = z2;
            gk9Var.t = z3;
            gk9Var.u = z4;
            if (!z5 && TextUtils.isEmpty(gk9Var.c)) {
                z = true;
            }
        }
        if (this.simpleActionBar.N) {
            ul.r(this.L);
            this.K = null;
            this.simpleActionBar.x(true);
        }
        gk9Var.s(null);
        gk9Var.l.clear();
        hashSet3.clear();
        hashSet2.clear();
        if (z) {
            gk9Var.s = gk9Var.g();
            gk9Var.t = gk9Var.h();
            gk9Var.u = gk9Var.f();
        } else {
            gk9Var.j();
        }
        ii2 ii2Var = this.X;
        if (ii2Var != null) {
            ii2Var.a(gk9Var.m(), true);
        }
        gk9Var.p();
    }

    public final void e0(Context context) {
        if (this.Y) {
            gk9 gk9Var = this.e;
            if (gk9Var.g.isEmpty()) {
                return;
            }
            sy5 sy5Var = new sy5(this, this.I, false, false);
            sy5Var.t = false;
            byte b = 1;
            sy5Var.q0 = true;
            sy5Var.d0(0.0f, ul.M(-8.0f));
            sy5Var.i0 = true;
            sy5Var.p = new uo1(sy5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(gk9Var.g);
            Collections.sort(arrayList, new hj9(this, b));
            l54 l54Var = new l54(this, new ij9(this, strArr, arrayList, b), new jj9(this, r13, b), null, (byte) 3);
            l54Var.h3.r = false;
            mhc[] mhcVarArr = {l54Var};
            o0(l54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            qwb.s(imageView, svb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            fw3 fw3Var = new fw3(context, this.resourceProvider);
            fw3Var.setTextSize(1, 16.0f);
            fw3Var.setInputType(573441);
            fw3Var.setRawInputType(573441);
            qwb.D(fw3Var, svb.A6, this.resourceProvider);
            qwb.l(fw3Var, 30, svb.G6, this.resourceProvider);
            fw3Var.setCursorSize(ul.M(19.0f));
            fw3Var.setCursorWidth(1.5f);
            fw3Var.setHint(fg6.M0(2131749949, null));
            qwb.X(fw3Var, svb.E8, this.resourceProvider);
            fw3Var.setBackground(null);
            frameLayout.addView(fw3Var, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            fw3Var.addTextChangedListener(new vz(strArr, l54Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                sy5Var.r(frameLayout, n0f.o(-1, 44));
                sy5Var.k();
            }
            if (!gk9Var.k.isEmpty()) {
                sy5Var.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kj9(this, mhcVarArr, sy5Var, b), false);
            }
            sy5Var.q(l54Var);
            q0(this.I, sy5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0(Context context) {
        if (this.Y) {
            gk9 gk9Var = this.e;
            if (gk9Var.h.isEmpty()) {
                return;
            }
            Object[] objArr = 0;
            sy5 sy5Var = new sy5(this, this.M, false, false);
            sy5Var.t = false;
            sy5Var.q0 = true;
            sy5Var.d0(0.0f, ul.M(-8.0f));
            sy5Var.i0 = true;
            sy5Var.p = new uo1(sy5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(gk9Var.h);
            Collections.sort(arrayList, new hj9(this, (byte) 0));
            l54 l54Var = new l54(this, new ij9(this, strArr, arrayList, 0 == true ? 1 : 0), new jj9(this, r13, 0 == true ? 1 : 0), null, (byte) 4);
            l54Var.h3.r = false;
            mhc[] mhcVarArr = {l54Var};
            o0(l54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            qwb.s(imageView, svb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            fw3 fw3Var = new fw3(context, this.resourceProvider);
            fw3Var.setTextSize(1, 16.0f);
            fw3Var.setInputType(573441);
            fw3Var.setRawInputType(573441);
            qwb.D(fw3Var, svb.A6, this.resourceProvider);
            qwb.l(fw3Var, 30, svb.G6, this.resourceProvider);
            fw3Var.setCursorSize(ul.M(19.0f));
            fw3Var.setCursorWidth(1.5f);
            fw3Var.setHint(fg6.M0(2131749949, null));
            qwb.X(fw3Var, svb.E8, this.resourceProvider);
            fw3Var.setBackground(null);
            frameLayout.addView(fw3Var, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            fw3Var.addTextChangedListener(new vz(strArr, l54Var, 0 == true ? 1 : 0, (byte) 14));
            if (arrayList.size() > 8) {
                sy5Var.r(frameLayout, n0f.o(-1, 44));
                sy5Var.k();
            }
            if (!gk9Var.l.isEmpty()) {
                sy5Var.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kj9(this, mhcVarArr, sy5Var, objArr == true ? 1 : 0), false);
            }
            sy5Var.q(l54Var);
            q0(this.M, sy5Var);
        }
    }

    public final void g0(sj9 sj9Var) {
        if (this.simpleActionBar.N) {
            return;
        }
        sy5 K = sy5.K(this, sj9Var);
        sj9Var.b(K, new ej9(this, (byte) 2), new ic8((Object) this, (Object) sj9Var, (Object) K, (byte) 24));
    }

    public final void h0(Context context) {
        if (this.Y) {
            gk9 gk9Var = this.e;
            if (gk9Var.i.isEmpty()) {
                return;
            }
            sy5 sy5Var = new sy5(this, this.N, false, false);
            sy5Var.t = false;
            sy5Var.q0 = true;
            sy5Var.d0(0.0f, ul.M(-8.0f));
            sy5Var.i0 = true;
            sy5Var.p = new uo1(sy5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(gk9Var.i);
            Collections.sort(arrayList, new hj9(this, (byte) 2));
            byte b = 3;
            l54 l54Var = new l54(this, new ij9(this, strArr, arrayList, b), new jj9(this, r14, b), null, (byte) 5);
            l54Var.h3.r = false;
            mhc[] mhcVarArr = {l54Var};
            o0(l54Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.smiles_inputsearch);
            qwb.s(imageView, svb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            fw3 fw3Var = new fw3(context, this.resourceProvider);
            fw3Var.setTextSize(1, 16.0f);
            fw3Var.setInputType(573441);
            fw3Var.setRawInputType(573441);
            qwb.D(fw3Var, svb.A6, this.resourceProvider);
            qwb.l(fw3Var, 30, svb.G6, this.resourceProvider);
            fw3Var.setCursorSize(ul.M(19.0f));
            fw3Var.setCursorWidth(1.5f);
            fw3Var.setHint(fg6.M0(2131749949, null));
            qwb.X(fw3Var, svb.E8, this.resourceProvider);
            fw3Var.setBackground(null);
            frameLayout.addView(fw3Var, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            fw3Var.addTextChangedListener(new vz(strArr, l54Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                sy5Var.r(frameLayout, n0f.o(-1, 44));
                sy5Var.k();
            }
            if (!gk9Var.m.isEmpty()) {
                sy5Var.b(R.drawable.msg_select, fg6.M0(2131745343, null), new kj9(this, mhcVarArr, sy5Var, (byte) 2), false);
            }
            sy5Var.q(l54Var);
            q0(this.N, sy5Var);
        }
    }

    public final /* synthetic */ void i0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(ul.M(6.0f) + num.intValue());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().H0) && qo2.h(getThemedColor(svb.a7)) > 0.699999988079071d;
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
                sy5 sy5Var = new sy5(this, this.G, false, false);
                sy5Var.t = false;
                sy5Var.q0 = true;
                sy5Var.d0(0.0f, ul.M(-8.0f));
                sy5Var.i0 = true;
                sy5Var.p = new uo1(sy5Var, (byte) 5);
                String[] strArr = {""};
                byte b = 2;
                l54 l54Var = new l54(this, new ij9(this, strArr, a0, b), new jj9(this, r12, b), null, (byte) 1);
                l54Var.h3.r = false;
                mhc[] mhcVarArr = {l54Var};
                o0(l54Var);
                if (a0.size() > 8) {
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    ImageView imageView = new ImageView(parentActivity);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(R.drawable.smiles_inputsearch);
                    qwb.s(imageView, svb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                    frameLayout.addView(imageView, n0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                    fw3 fw3Var = new fw3(parentActivity, this.resourceProvider);
                    fw3Var.setTextSize(1, 16.0f);
                    fw3Var.setInputType(573441);
                    fw3Var.setRawInputType(573441);
                    qwb.D(fw3Var, svb.A6, this.resourceProvider);
                    qwb.l(fw3Var, 30, svb.G6, this.resourceProvider);
                    fw3Var.setCursorSize(ul.M(19.0f));
                    fw3Var.setCursorWidth(1.5f);
                    fw3Var.setHint(fg6.M0(2131749949, null));
                    qwb.X(fw3Var, svb.E8, this.resourceProvider);
                    fw3Var.setBackground(null);
                    frameLayout.addView(fw3Var, n0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                    fw3Var.addTextChangedListener(new vz(strArr, l54Var, z, (byte) 12));
                    sy5Var.r(frameLayout, n0f.o(-1, 44));
                    sy5Var.k();
                }
                sy5Var.q(l54Var);
                q0(this.G, sy5Var);
            }
        }
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == uic.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == uic.h(this.currentAccount).e()) {
                h41 b0 = h41.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = fg6.M0(2131752861, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                z31 O = b0.O(document, M0, fg6.a0(null, null, 2131752862, ez6.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                z31 O2 = h41.b0(this).O(tL_starGiftUnique.getDocument(), fg6.M0(2131752859, null), fg6.a0(null, null, 2131752860, ai3.r(this.currentAccount, j)));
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
        pj9 pj9Var = new pj9(bundle, tL_starGiftUnique, j);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var == null || !((ActionBarLayout) fp5Var).b) {
            presentFragment(pj9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof qy0) && z) {
                ((qy0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(pj9Var, false, z);
            }
        }
        mkc mkcVar = this.f;
        if (mkcVar != null) {
            mkcVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(mhc[] mhcVarArr, yfc yfcVar, View view) {
        Object obj = yfcVar.H;
        if (obj instanceof TL_stars.StarGift) {
            long j = ((TL_stars.StarGift) obj).id;
            gk9 gk9Var = this.e;
            ArrayList arrayList = new ArrayList(gk9Var.b);
            if (!arrayList.contains(Long.valueOf(j))) {
                int f = qh7.s1(this.currentAccount).n4.w.f();
                if (arrayList.size() >= f) {
                    ul.C3(-3.0f, view, null);
                    h41.b0(this).Q(R.raw.chats_infotip, 36, fg6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
                    return;
                }
                arrayList.add(Long.valueOf(j));
            } else {
                if (arrayList.size() <= 1) {
                    ul.C3(-3.0f, view, null);
                    return;
                }
                arrayList.remove(Long.valueOf(j));
            }
            ArrayList arrayList2 = gk9Var.b;
            if (!arrayList.isEmpty() && !arrayList.equals(arrayList2)) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                gk9Var.g.clear();
                gk9Var.h.clear();
                gk9Var.i.clear();
                gk9Var.k.clear();
                gk9Var.l.clear();
                gk9Var.m.clear();
                gk9Var.j = 0L;
                gk9Var.n();
                gk9Var.p();
            }
            w0();
            s0();
            mhc mhcVar = mhcVarArr[0];
            if (mhcVar != null) {
                mhcVar.h3.O(true);
            }
        }
    }

    public final void m0(yfc yfcVar) {
        Object obj = yfcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            m2b m2bVar = new m2b(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            m2bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            m2bVar.I2 = new nj9(this);
            showDialog(m2bVar);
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
        ofFloat.addUpdateListener(new lj9(this, (byte) 0));
        this.Z.setInterpolator(n63.h);
        this.Z.setDuration(420L);
        this.Z.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        ata ataVar = this.simpleActionBar;
        if (ataVar != null && ataVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, ul.m);
        }
        this.P = i2;
        this.Q = Math.max(i4, ul.n);
        if (this.h == null) {
            return;
        }
        int M = ul.M(40.0f) + hh0.h(this.P);
        int M2 = ul.M(47.0f);
        int i5 = -hh0.g(this.P);
        int i6 = (-hh0.g(this.Q)) - M2;
        ul.x3(this.h, ul.M(7.33f), i5, ul.M(7.33f), i6);
        this.h.setPadding(0, (ul.M(4.0f) + M) - i5, 0, (ul.M(56.0f) + this.Q) - i6);
        this.n.getLayoutParams().height = ul.M(6.0f) + M;
        this.n.requestLayout();
        ul.x3(this.x, 0, a.getCurrentActionBarHeight() + this.P, 0, 0);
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
            int r1 = svb.r1(0.1f, getThemedColor(svb.Di));
            if (r1 != this.a0) {
                this.a0 = r1;
                TextView textView = this.w;
                if (textView != null) {
                    svb.H1(textView.getBackground(), r1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    svb.H1(linearLayout.getBackground(), r1, true);
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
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
        ofFloat.addUpdateListener(new lj9(this, (byte) 1));
        this.T.setDuration(220L);
        this.T.setInterpolator(n63.f);
        this.T.start();
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            this.s.setTranslationY((-ul.M(52.0f)) * f);
            ct4.d(this.r, f);
        }
    }

    public final void q0(yj9 yj9Var, sy5 sy5Var) {
        if (yj9Var.getParent() instanceof FrameLayout) {
            r0((FrameLayout) yj9Var.getParent(), yj9Var, true, sy5Var);
        } else {
            sy5Var.c0();
        }
    }

    public final void r0(FrameLayout frameLayout, View view, boolean z, sy5 sy5Var) {
        jta simpleMenuOverlay = getSimpleMenuOverlay();
        c35 c35Var = this.W;
        if (c35Var == null) {
            c35Var = new c35(getBaseSimpleGlass(), this.V, this.resourceProvider, ul.M(6.0f));
            this.W = c35Var;
        }
        if (c35Var.f(frameLayout, view, z, simpleMenuOverlay, sy5Var)) {
            simpleMenuOverlay.setOnClosed(new gd(sy5Var.H, (byte) 5));
        } else {
            sy5Var.c0();
        }
    }

    public final void s0() {
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        this.G.setValue(size <= 1 ? fg6.M0(2131749968, null) : fg6.H(',', "Gift2ResaleFilterCollections", size));
    }

    public final void t0(boolean z) {
        gy8 gy8Var = this.x;
        if (gy8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        gy8Var.setVisibility(0);
        this.x.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(n63.h).setDuration(320L).setListener(new oi4((byte) 27, this, z)).start();
    }

    public final void u0() {
        if (this.E == null) {
            return;
        }
        float f = this.R;
        float M = ul.M(47.0f) * f;
        this.E.setTranslationY((hh0.h(this.P) - ul.M(6.0f)) - M);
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
        ata ataVar = this.simpleActionBar;
        if (ataVar == null) {
            return;
        }
        int i = this.e.f;
        ataVar.setSubtitle(i <= 0 ? fg6.M0(2131749947, null) : fg6.H(',', "Gift2ListingsCount", i));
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
            ArrayList arrayList2 = x4b.v(this.currentAccount, false).H;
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
                str2 = fg6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
