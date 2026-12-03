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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class es0 extends FrameLayout {
    public final t8b E;
    public final t8 F;
    public final b61 G;
    public final jy5 H;
    public boolean I;
    public boolean J;
    public final bs0 K;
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
    public final /* synthetic */ rla a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final wr0 f;
    public final ofc h;
    public final zd3 n;
    public final ona r;
    public final yr0 s;
    public final zr0 w;
    public final ds0 x;
    public final as0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es0(rla rlaVar, Context context) {
        super(context);
        this.a0 = rlaVar;
        this.d = Utilities.j(mka.p1, 6, 2);
        this.e = Utilities.j(mka.p1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        ofc ofcVar = new ofc();
        this.h = ofcVar;
        byte b2 = 1;
        ofcVar.O = new vr0(this, b2);
        ofcVar.x1(this.d);
        zd3 zd3Var = new zd3();
        this.n = zd3Var;
        zd3Var.n(280L);
        zd3Var.o(k63.h);
        zd3Var.m = false;
        wr0 wr0Var = new wr0(this, context);
        this.f = wr0Var;
        wr0Var.setScrollingTouchSlop(1);
        wr0Var.setPinnedSectionOffsetY(-pl.M(2.0f));
        wr0Var.setPadding(0, 0, 0, 0);
        wr0Var.setItemAnimator(null);
        wr0Var.setClipToPadding(false);
        wr0Var.setSectionsType(2);
        wr0Var.setLayoutManager(ofcVar);
        addView(wr0Var, sye.c(-1.0f, -1));
        wr0Var.i(new xr0(this, b));
        wr0Var.setOnItemClickListener(new u(this, (byte) 7));
        wr0Var.setOnItemLongClickListener(new bh0(this, (byte) 11));
        ona onaVar = new ona(context, null);
        this.r = onaVar;
        yr0 yr0Var = new yr0(this, b);
        this.s = yr0Var;
        onaVar.setLayoutManager(yr0Var);
        onaVar.i(new xr0(this, b2));
        yr0Var.x1(this.e);
        onaVar.setVisibility(8);
        addView(onaVar, sye.c(-1.0f, -1));
        zr0 zr0Var = new zr0(this, context);
        this.w = zr0Var;
        wr0Var.setAdapter(zr0Var);
        ds0 ds0Var = new ds0(this, getContext());
        zr0Var.f = ds0Var;
        this.x = ds0Var;
        onaVar.setAdapter(ds0Var);
        as0 as0Var = new as0(this, context);
        this.y = as0Var;
        as0Var.x = false;
        t8b t8bVar = new t8b(context, as0Var, 1, null);
        this.E = t8bVar;
        t8bVar.setVisibility(8);
        t8bVar.setAnimateLayoutChange(true);
        addView(t8bVar, sye.c(-1.0f, -1));
        t8bVar.setOnTouchListener(new p8((byte) 18));
        t8bVar.e(true, false);
        t8bVar.b.setVisibility(8);
        t8bVar.d.setText(qf6.M0(2131746412, null));
        t8bVar.e.setText(qf6.G(ah7.s1(rlaVar.b).n4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = qf6.M0(2131746416, null);
        b61 b61Var = t8bVar.f;
        b61Var.i(M0, false, true);
        b61Var.setVisibility(0);
        b61Var.setOnClickListener(new ur0(this, b));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = wtb.y6;
        stb stbVar = rlaVar.c;
        uub.X(t8Var, i, stbVar);
        t8Var.setText(qf6.M0(2131746417, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(pl.o());
        LinearLayout.LayoutParams t = sye.t(es7.u2, -2, 17, 0, 17, 0, 12);
        kub kubVar = t8bVar.a;
        kubVar.addView(t8Var, t);
        b61 b61Var2 = new b61(stbVar, context, false);
        this.G = b61Var2;
        b61Var2.setMinWidth(pl.M(200.0f));
        kubVar.addView(b61Var2, sye.r(-2, 44, 17));
        t8bVar.addView(as0Var, 0, sye.c(-1.0f, -1));
        wr0Var.setEmptyView(t8bVar);
        wr0Var.X1 = true;
        wr0Var.Y1 = false;
        jy5 jy5Var = new jy5(new q20(this, b2));
        this.H = jy5Var;
        jy5Var.h(wr0Var);
        bs0 bs0Var = new bs0(context, stbVar);
        this.K = bs0Var;
        addView(bs0Var, sye.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            ona onaVar = this.r;
            wr0 wr0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    onaVar.setVisibility(8);
                    wr0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new af0(this, b));
                ofFloat.addListener(new y7((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(k63.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            mka.E(i);
            zr0 zr0Var = this.w;
            int b2 = zr0Var.b();
            onaVar.setVisibility(8);
            int i2 = this.d;
            ofc ofcVar = this.h;
            ofcVar.x1(i2);
            wr0Var.c0();
            wr0Var.invalidate();
            if (zr0Var.b() == b2) {
                pl.X3(wr0Var);
            } else {
                zr0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                ofcVar.g1(this.T, (-wr0Var.getPaddingTop()) + this.U);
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
        ona onaVar = this.r;
        onaVar.setVisibility(0);
        onaVar.setAdapter(this.x);
        onaVar.setPadding(onaVar.getPaddingLeft(), 0, onaVar.getPaddingRight(), this.K.getMeasuredHeight() + pl.M(42.0f));
        yr0 yr0Var = this.s;
        yr0Var.x1(j);
        onaVar.c0();
        yr0Var.O = new vr0(this, (byte) 0);
        pl.X3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            yr0Var.g1(i2, this.U - onaVar.getPaddingTop());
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
        bs0 bs0Var = this.K;
        bs0Var.setVisibility(i3);
        String M02 = z ? qf6.M0(2131746409, null) : qf6.a0(null, null, 2131746408, p9c.E0(this.a.E, null, null));
        String M03 = qf6.M0(2131746431, null);
        f00 f00Var = new f00(this, (byte) 25);
        if (z) {
            i = 2131746411;
        } else {
            if (size > 0) {
                M0 = null;
                xgc xgcVar = (!z || size <= 0) ? new xgc((byte) 4, this, z) : null;
                b61 b61Var = (b61) bs0Var.e;
                ((TextView) bs0Var.b).setText(M02);
                ub ubVar = (ub) bs0Var.c;
                ubVar.i(M03, false, true);
                ubVar.setOnClickListener(new k1(f00Var, (byte) 19));
                t8 t8Var = (t8) bs0Var.d;
                if (M0 != null) {
                    t8Var.setVisibility(8);
                    b61Var.setVisibility(8);
                } else {
                    t8Var.setVisibility(0);
                    b61Var.setVisibility(0);
                    b61Var.i(M0, false, true);
                    b61Var.setOnClickListener(new k1(xgcVar, (byte) 20));
                }
                t8 t8Var2 = this.F;
                b61 b61Var2 = this.G;
                t8b t8bVar = this.E;
                if (z) {
                    t8bVar.d.setVisibility(8);
                    t8bVar.e.setText(qf6.a0(null, null, 2131746408, p9c.E0(this.a.E, null, null)));
                    t8bVar.f.i(qf6.M0(2131746416, null), false, true);
                    t8Var2.setVisibility(0);
                    b61Var2.setVisibility(0);
                    b61Var2.i(qf6.M0(2131746410, null), false, true);
                    b61Var2.setOnClickListener(new ur0(this, b));
                } else {
                    t8bVar.d.setVisibility(0);
                    t8bVar.d.setText(qf6.M0(2131746412, null));
                    t8bVar.e.setText(qf6.G(ah7.s1(i2).n4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    t8bVar.f.i(qf6.M0(2131746416, null), false, true);
                    t8Var2.setVisibility(8);
                    b61Var2.setVisibility(8);
                }
                t8bVar.f.setVisibility(this.w.b() >= ah7.s1(i2).n4.C2.f() ? 8 : 0);
            }
            i = 2131746410;
        }
        M0 = qf6.M0(i, null);
        if (z) {
        }
        b61 b61Var3 = (b61) bs0Var.e;
        ((TextView) bs0Var.b).setText(M02);
        ub ubVar2 = (ub) bs0Var.c;
        ubVar2.i(M03, false, true);
        ubVar2.setOnClickListener(new k1(f00Var, (byte) 19));
        t8 t8Var3 = (t8) bs0Var.d;
        if (M0 != null) {
        }
        t8 t8Var22 = this.F;
        b61 b61Var22 = this.G;
        t8b t8bVar2 = this.E;
        if (z) {
        }
        t8bVar2.f.setVisibility(this.w.b() >= ah7.s1(i2).n4.C2.f() ? 8 : 0);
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
        wr0 wr0Var = this.f;
        wr0Var.setPadding(wr0Var.getPaddingLeft(), wr0Var.f3, wr0Var.getPaddingRight(), this.K.getMeasuredHeight() + pl.M(42.0f));
    }

    public void setList(kbb kbbVar) {
        if (this.a != kbbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = kbbVar;
        zr0 zr0Var = this.w;
        zr0Var.e = kbbVar;
        if (zr0Var != zr0Var.s.x) {
            zr0Var.M();
        }
        zr0Var.f();
        ds0 ds0Var = this.x;
        ds0Var.e = kbbVar;
        if (ds0Var != ds0Var.s.x) {
            ds0Var.M();
        }
        ds0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, pl.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
