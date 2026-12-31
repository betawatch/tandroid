// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qs0 extends FrameLayout {
    public static final /* synthetic */ int K = 0;
    public boolean H;
    public final os0 I;
    public final /* synthetic */ rja J;
    public f8b a;
    public int b;
    public final ks0 c;
    public final ngf d;
    public final ad3 e;
    public final o12 f;
    public final bb5 h;
    public final ls0 n;
    public final ms0 r;
    public final r5b s;
    public final w8 w;
    public final k61 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs0(rja rjaVar, Context context) {
        super(context);
        this.J = rjaVar;
        this.b = Utilities.j(oia.q1, 6, 2);
        this.f = new o12();
        this.y = false;
        this.H = false;
        ngf ngfVar = new ngf();
        this.d = ngfVar;
        byte b = 1;
        ngfVar.O = new rv(this, b);
        ngfVar.x1(this.b);
        ad3 ad3Var = new ad3();
        this.e = ad3Var;
        ad3Var.n(280L);
        ad3Var.o(t43.h);
        ad3Var.m = false;
        ks0 ks0Var = new ks0(this, context);
        this.c = ks0Var;
        ks0Var.setScrollingTouchSlop(1);
        ks0Var.setPinnedSectionOffsetY(-pm.M(2.0f));
        ks0Var.setPadding(0, pm.M(2.0f), 0, 0);
        ks0Var.setItemAnimator(null);
        ks0Var.setClipToPadding(false);
        ks0Var.setSectionsType(2);
        ks0Var.setLayoutManager(ngfVar);
        addView(ks0Var, g2i.c(-1.0f, -1));
        ks0Var.i(new ys(this, (byte) 2));
        ks0Var.setOnItemClickListener(new t(this, (byte) 8));
        ks0Var.setOnItemLongClickListener(new uf0(this, (byte) 13));
        ls0 ls0Var = new ls0(this, context);
        this.n = ls0Var;
        ks0Var.setAdapter(ls0Var);
        ms0 ms0Var = new ms0(this, context);
        this.r = ms0Var;
        ms0Var.x = false;
        r5b r5bVar = new r5b(context, ms0Var, 1, null);
        this.s = r5bVar;
        r5bVar.setVisibility(8);
        r5bVar.setAnimateLayoutChange(true);
        addView(r5bVar, g2i.c(-1.0f, -1));
        r5bVar.setOnTouchListener(new s8((byte) 17));
        r5bVar.e(true, false);
        r5bVar.b.setVisibility(8);
        r5bVar.d.setText(rf6.M0(2131746229, null));
        r5bVar.e.setText(rf6.G(gg7.w1(rjaVar.b).r4.K2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = rf6.M0(2131746233, null);
        k61 k61Var = r5bVar.f;
        k61Var.i(M0, false, true);
        k61Var.setVisibility(0);
        k61Var.setOnClickListener(new js0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = ave.s6;
        wue wueVar = rjaVar.c;
        bwe.X(w8Var, i, wueVar);
        w8Var.setText(rf6.M0(2131746234, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(pm.o());
        LinearLayout.LayoutParams t = g2i.t(ws7.u2, -2, 17, 0, 17, 0, 12);
        nve nveVar = r5bVar.a;
        nveVar.addView(w8Var, t);
        k61 k61Var2 = new k61(wueVar, context, false);
        this.x = k61Var2;
        k61Var2.setMinWidth(pm.M(200.0f));
        nveVar.addView(k61Var2, g2i.r(-2, 44, 17));
        r5bVar.addView(ms0Var, 0, g2i.c(-1.0f, -1));
        ks0Var.setEmptyView(r5bVar);
        ks0Var.a2 = true;
        ks0Var.b2 = false;
        new cy5(new o30(this, b)).h(ks0Var);
        uh2 uh2Var = new uh2(this);
        bb5 bb5Var = new bb5(ks0Var, uh2Var, us0.K);
        this.h = bb5Var;
        fb5 fb5Var = new fb5(ks0Var, bb5Var, uh2Var);
        ks0Var.s3 = bb5Var;
        ks0Var.t3 = fb5Var;
        ks0Var.k(bb5Var.d);
        os0 os0Var = new os0(context, wueVar);
        this.I = os0Var;
        addView(os0Var, g2i.e(-1, -2, 48));
    }

    public final void a(wla wlaVar) {
        bb5 bb5Var = this.h;
        if (bb5Var != null && bb5Var.g()) {
            wlaVar.d0 = false;
            wlaVar.c0 = false;
            wlaVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(wlaVar);
        int i = this.d.J;
        wlaVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        wlaVar.c0 = i2 == 0;
        wlaVar.d0 = i2 == i - 1;
    }

    public final void b() {
        ks0 ks0Var = this.c;
        int childCount = ks0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ks0Var.getChildAt(i);
            if (childAt instanceof wla) {
                a((wla) childAt);
                childAt.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i;
        String M0;
        int i2 = this.J.b;
        f8b f8bVar = this.a;
        int size = f8bVar == null ? 0 : f8bVar.i.size();
        f8b f8bVar2 = this.a;
        byte b = 1;
        boolean z = f8bVar2 == null || TextUtils.isEmpty(f8bVar2.E);
        int i3 = size > 0 ? 0 : 8;
        os0 os0Var = this.I;
        os0Var.setVisibility(i3);
        String M02 = z ? rf6.M0(2131746226, null) : rf6.a0(null, null, 2131746225, paf.H0(this.a.E, null, null));
        String M03 = rf6.M0(2131746248, null);
        mz mzVar = new mz(this, (byte) 27);
        if (z) {
            i = 2131746228;
        } else {
            if (size > 0) {
                M0 = null;
                yhf yhfVar = (!z || size <= 0) ? new yhf(this, z, (byte) 4) : null;
                k61 k61Var = (k61) os0Var.e;
                ((TextView) os0Var.b).setText(M02);
                xb xbVar = (xb) os0Var.c;
                xbVar.i(M03, false, true);
                xbVar.setOnClickListener(new j1(mzVar, (byte) 21));
                ns0 ns0Var = (ns0) os0Var.d;
                if (M0 != null) {
                    ns0Var.setVisibility(8);
                    k61Var.setVisibility(8);
                } else {
                    ns0Var.setVisibility(0);
                    k61Var.setVisibility(0);
                    k61Var.i(M0, false, true);
                    k61Var.setOnClickListener(new j1(yhfVar, (byte) 22));
                }
                w8 w8Var = this.w;
                k61 k61Var2 = this.x;
                r5b r5bVar = this.s;
                if (z) {
                    r5bVar.d.setVisibility(8);
                    r5bVar.e.setText(rf6.a0(null, null, 2131746225, paf.H0(this.a.E, null, null)));
                    r5bVar.f.i(rf6.M0(2131746233, null), false, true);
                    w8Var.setVisibility(0);
                    k61Var2.setVisibility(0);
                    k61Var2.i(rf6.M0(2131746227, null), false, true);
                    k61Var2.setOnClickListener(new js0(this, b));
                } else {
                    r5bVar.d.setVisibility(0);
                    r5bVar.d.setText(rf6.M0(2131746229, null));
                    r5bVar.e.setText(rf6.G(gg7.w1(i2).r4.K2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    r5bVar.f.i(rf6.M0(2131746233, null), false, true);
                    w8Var.setVisibility(8);
                    k61Var2.setVisibility(8);
                }
                r5bVar.f.setVisibility(this.n.b() >= gg7.w1(i2).r4.K2.f() ? 8 : 0);
            }
            i = 2131746227;
        }
        M0 = rf6.M0(i, null);
        if (z) {
        }
        k61 k61Var3 = (k61) os0Var.e;
        ((TextView) os0Var.b).setText(M02);
        xb xbVar2 = (xb) os0Var.c;
        xbVar2.i(M03, false, true);
        xbVar2.setOnClickListener(new j1(mzVar, (byte) 21));
        ns0 ns0Var2 = (ns0) os0Var.d;
        if (M0 != null) {
        }
        w8 w8Var2 = this.w;
        k61 k61Var22 = this.x;
        r5b r5bVar2 = this.s;
        if (z) {
        }
        r5bVar2.f.setVisibility(this.n.b() >= gg7.w1(i2).r4.K2.f() ? 8 : 0);
    }

    public final void d(int i) {
        if (i > 0) {
            int M = pm.M(2.0f);
            int i2 = this.d.J;
            int M2 = pm.M(2.0f);
            o12 o12Var = this.f;
            o12Var.b(i, M, i2, M2);
            int i3 = o12Var.d;
            int i4 = o12Var.e;
            ks0 ks0Var = this.c;
            if (ks0Var.getPaddingLeft() == i3 && ks0Var.getPaddingRight() == i4) {
                return;
            }
            ks0Var.setPadding(i3, ks0Var.getPaddingTop(), i4, ks0Var.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ks0 ks0Var = this.c;
        ks0Var.setPadding(ks0Var.getPaddingLeft(), ks0Var.i3, ks0Var.getPaddingRight(), this.I.getMeasuredHeight() + pm.M(42.0f));
    }

    public void setList(f8b f8bVar) {
        if (this.a != f8bVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = f8bVar;
        ls0 ls0Var = this.n;
        ls0Var.e = f8bVar;
        ls0Var.M();
        ls0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, pm.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
