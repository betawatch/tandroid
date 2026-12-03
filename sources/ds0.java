// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ds0 extends FrameLayout {
    public final t8b E;
    public final t8 F;
    public final a61 G;
    public final iy5 H;
    public boolean I;
    public boolean J;
    public final as0 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public float Q;
    public float R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public final Rect W;
    public kbb a;
    public final /* synthetic */ qla a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final vr0 f;
    public final ofc h;
    public final yd3 n;
    public final nna r;
    public final xr0 s;
    public final yr0 w;
    public final cs0 x;
    public final zr0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds0(qla qlaVar, Context context) {
        super(context);
        this.a0 = qlaVar;
        this.d = Utilities.j(mka.p1, 6, 2);
        this.e = Utilities.j(mka.p1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        ofc ofcVar = new ofc();
        this.h = ofcVar;
        byte b2 = 1;
        ofcVar.O = new ur0(this, b2);
        ofcVar.x1(this.d);
        yd3 yd3Var = new yd3();
        this.n = yd3Var;
        yd3Var.n(280L);
        yd3Var.o(j63.h);
        yd3Var.m = false;
        vr0 vr0Var = new vr0(this, context);
        this.f = vr0Var;
        vr0Var.setScrollingTouchSlop(1);
        vr0Var.setPinnedSectionOffsetY(-ol.M(2.0f));
        vr0Var.setPadding(0, 0, 0, 0);
        vr0Var.setItemAnimator(null);
        vr0Var.setClipToPadding(false);
        vr0Var.setSectionsType(2);
        vr0Var.setLayoutManager(ofcVar);
        addView(vr0Var, tye.c(-1.0f, -1));
        vr0Var.i(new wr0(this, b));
        vr0Var.setOnItemClickListener(new u(this, (byte) 7));
        vr0Var.setOnItemLongClickListener(new ah0(this, (byte) 11));
        nna nnaVar = new nna(context, null);
        this.r = nnaVar;
        xr0 xr0Var = new xr0(this, b);
        this.s = xr0Var;
        nnaVar.setLayoutManager(xr0Var);
        nnaVar.i(new wr0(this, b2));
        xr0Var.x1(this.e);
        nnaVar.setVisibility(8);
        addView(nnaVar, tye.c(-1.0f, -1));
        yr0 yr0Var = new yr0(this, context);
        this.w = yr0Var;
        vr0Var.setAdapter(yr0Var);
        cs0 cs0Var = new cs0(this, getContext());
        yr0Var.f = cs0Var;
        this.x = cs0Var;
        nnaVar.setAdapter(cs0Var);
        zr0 zr0Var = new zr0(this, context);
        this.y = zr0Var;
        zr0Var.x = false;
        t8b t8bVar = new t8b(context, zr0Var, 1, null);
        this.E = t8bVar;
        t8bVar.setVisibility(8);
        t8bVar.setAnimateLayoutChange(true);
        addView(t8bVar, tye.c(-1.0f, -1));
        t8bVar.setOnTouchListener(new p8((byte) 18));
        t8bVar.e(true, false);
        t8bVar.b.setVisibility(8);
        t8bVar.d.setText(pf6.M0(2131746412, null));
        t8bVar.e.setText(pf6.G(zg7.s1(qlaVar.b).l4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = pf6.M0(2131746416, null);
        a61 a61Var = t8bVar.f;
        a61Var.i(M0, false, true);
        a61Var.setVisibility(0);
        a61Var.setOnClickListener(new tr0(this, b));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = xtb.y6;
        stb stbVar = qlaVar.c;
        vub.X(t8Var, i, stbVar);
        t8Var.setText(pf6.M0(2131746417, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(ol.o());
        LinearLayout.LayoutParams t = tye.t(es7.u2, -2, 17, 0, 17, 0, 12);
        lub lubVar = t8bVar.a;
        lubVar.addView(t8Var, t);
        a61 a61Var2 = new a61(stbVar, context, false);
        this.G = a61Var2;
        a61Var2.setMinWidth(ol.M(200.0f));
        lubVar.addView(a61Var2, tye.r(-2, 44, 17));
        t8bVar.addView(zr0Var, 0, tye.c(-1.0f, -1));
        vr0Var.setEmptyView(t8bVar);
        vr0Var.X1 = true;
        vr0Var.Y1 = false;
        iy5 iy5Var = new iy5(new p20(this, b2));
        this.H = iy5Var;
        iy5Var.h(vr0Var);
        as0 as0Var = new as0(context, stbVar);
        this.K = as0Var;
        addView(as0Var, tye.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            nna nnaVar = this.r;
            vr0 vr0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    nnaVar.setVisibility(8);
                    vr0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new ze0(this, b));
                ofFloat.addListener(new y7((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(j63.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            mka.E(i);
            yr0 yr0Var = this.w;
            int b2 = yr0Var.b();
            nnaVar.setVisibility(8);
            int i2 = this.d;
            ofc ofcVar = this.h;
            ofcVar.x1(i2);
            vr0Var.c0();
            vr0Var.invalidate();
            if (yr0Var.b() == b2) {
                ol.W3(vr0Var);
            } else {
                yr0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                ofcVar.g1(this.T, (-vr0Var.getPaddingTop()) + this.U);
            }
        }
    }

    public final void b(boolean z) {
        if (this.b || this.a0.H.F1) {
            return;
        }
        int i = this.d + (!z ? 1 : -1);
        if (i > 6) {
            i = !z ? 9 : 6;
        }
        int j = Utilities.j(i, 6, this.I ? 1 : 2);
        this.e = j;
        if (j == this.d || this.I) {
            return;
        }
        nna nnaVar = this.r;
        nnaVar.setVisibility(0);
        nnaVar.setAdapter(this.x);
        nnaVar.setPadding(nnaVar.getPaddingLeft(), 0, nnaVar.getPaddingRight(), this.K.getMeasuredHeight() + ol.M(42.0f));
        xr0 xr0Var = this.s;
        xr0Var.x1(j);
        nnaVar.c0();
        xr0Var.O = new ur0(this, (byte) 0);
        ol.W3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            xr0Var.g1(i2, this.U - nnaVar.getPaddingTop());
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
        int i2 = this.a0.b;
        kbb kbbVar = this.a;
        int size = kbbVar == null ? 0 : kbbVar.i.size();
        kbb kbbVar2 = this.a;
        byte b = 1;
        boolean z = kbbVar2 == null || TextUtils.isEmpty(kbbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        as0 as0Var = this.K;
        as0Var.setVisibility(i3);
        String M02 = z ? pf6.M0(2131746409, null) : pf6.a0(null, null, 2131746408, p9c.E0(this.a.E, null, null));
        String M03 = pf6.M0(2131746431, null);
        e00 e00Var = new e00(this, (byte) 25);
        if (z) {
            i = 2131746411;
        } else {
            if (size > 0) {
                M0 = null;
                xgc xgcVar = (!z || size <= 0) ? new xgc((byte) 4, this, z) : null;
                a61 a61Var = (a61) as0Var.e;
                ((TextView) as0Var.b).setText(M02);
                ub ubVar = (ub) as0Var.c;
                ubVar.i(M03, false, true);
                ubVar.setOnClickListener(new k1(e00Var, (byte) 19));
                t8 t8Var = (t8) as0Var.d;
                if (M0 != null) {
                    t8Var.setVisibility(8);
                    a61Var.setVisibility(8);
                } else {
                    t8Var.setVisibility(0);
                    a61Var.setVisibility(0);
                    a61Var.i(M0, false, true);
                    a61Var.setOnClickListener(new k1(xgcVar, (byte) 20));
                }
                t8 t8Var2 = this.F;
                a61 a61Var2 = this.G;
                t8b t8bVar = this.E;
                if (z) {
                    t8bVar.d.setVisibility(8);
                    t8bVar.e.setText(pf6.a0(null, null, 2131746408, p9c.E0(this.a.E, null, null)));
                    t8bVar.f.i(pf6.M0(2131746416, null), false, true);
                    t8Var2.setVisibility(0);
                    a61Var2.setVisibility(0);
                    a61Var2.i(pf6.M0(2131746410, null), false, true);
                    a61Var2.setOnClickListener(new tr0(this, b));
                } else {
                    t8bVar.d.setVisibility(0);
                    t8bVar.d.setText(pf6.M0(2131746412, null));
                    t8bVar.e.setText(pf6.G(zg7.s1(i2).l4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    t8bVar.f.i(pf6.M0(2131746416, null), false, true);
                    t8Var2.setVisibility(8);
                    a61Var2.setVisibility(8);
                }
                t8bVar.f.setVisibility(this.w.b() >= zg7.s1(i2).l4.B2.f() ? 8 : 0);
            }
            i = 2131746410;
        }
        M0 = pf6.M0(i, null);
        if (z) {
        }
        a61 a61Var3 = (a61) as0Var.e;
        ((TextView) as0Var.b).setText(M02);
        ub ubVar2 = (ub) as0Var.c;
        ubVar2.i(M03, false, true);
        ubVar2.setOnClickListener(new k1(e00Var, (byte) 19));
        t8 t8Var3 = (t8) as0Var.d;
        if (M0 != null) {
        }
        t8 t8Var22 = this.F;
        a61 a61Var22 = this.G;
        t8b t8bVar2 = this.E;
        if (z) {
        }
        t8bVar2.f.setVisibility(this.w.b() >= zg7.s1(i2).l4.B2.f() ? 8 : 0);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        vr0 vr0Var = this.f;
        vr0Var.setPadding(vr0Var.getPaddingLeft(), vr0Var.f3, vr0Var.getPaddingRight(), this.K.getMeasuredHeight() + ol.M(42.0f));
    }

    public void setList(kbb kbbVar) {
        if (this.a != kbbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = kbbVar;
        yr0 yr0Var = this.w;
        yr0Var.e = kbbVar;
        if (yr0Var != yr0Var.s.x) {
            yr0Var.M();
        }
        yr0Var.f();
        cs0 cs0Var = this.x;
        cs0Var.e = kbbVar;
        if (cs0Var != cs0Var.s.x) {
            cs0Var.M();
        }
        cs0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, ol.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
