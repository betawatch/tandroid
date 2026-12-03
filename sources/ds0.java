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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ds0 extends FrameLayout {
    public final s8b E;
    public final t8 F;
    public final a61 G;
    public final hy5 H;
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
    public jbb a;
    public final /* synthetic */ pla a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final vr0 f;
    public final nfc h;
    public final yd3 n;
    public final mna r;
    public final xr0 s;
    public final yr0 w;
    public final cs0 x;
    public final zr0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds0(pla plaVar, Context context) {
        super(context);
        this.a0 = plaVar;
        this.d = Utilities.j(lka.p1, 6, 2);
        this.e = Utilities.j(lka.p1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        nfc nfcVar = new nfc();
        this.h = nfcVar;
        byte b2 = 1;
        nfcVar.O = new ur0(this, b2);
        nfcVar.x1(this.d);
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
        vr0Var.setLayoutManager(nfcVar);
        addView(vr0Var, sye.c(-1.0f, -1));
        vr0Var.i(new wr0(this, b));
        vr0Var.setOnItemClickListener(new u(this, (byte) 7));
        vr0Var.setOnItemLongClickListener(new ah0(this, (byte) 11));
        mna mnaVar = new mna(context, null);
        this.r = mnaVar;
        xr0 xr0Var = new xr0(this, b);
        this.s = xr0Var;
        mnaVar.setLayoutManager(xr0Var);
        mnaVar.i(new wr0(this, b2));
        xr0Var.x1(this.e);
        mnaVar.setVisibility(8);
        addView(mnaVar, sye.c(-1.0f, -1));
        yr0 yr0Var = new yr0(this, context);
        this.w = yr0Var;
        vr0Var.setAdapter(yr0Var);
        cs0 cs0Var = new cs0(this, getContext());
        yr0Var.f = cs0Var;
        this.x = cs0Var;
        mnaVar.setAdapter(cs0Var);
        zr0 zr0Var = new zr0(this, context);
        this.y = zr0Var;
        zr0Var.x = false;
        s8b s8bVar = new s8b(context, zr0Var, 1, null);
        this.E = s8bVar;
        s8bVar.setVisibility(8);
        s8bVar.setAnimateLayoutChange(true);
        addView(s8bVar, sye.c(-1.0f, -1));
        s8bVar.setOnTouchListener(new p8((byte) 18));
        s8bVar.e(true, false);
        s8bVar.b.setVisibility(8);
        s8bVar.d.setText(of6.M0(2131746412, null));
        s8bVar.e.setText(of6.G(yg7.s1(plaVar.b).l4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = of6.M0(2131746416, null);
        a61 a61Var = s8bVar.f;
        a61Var.i(M0, false, true);
        a61Var.setVisibility(0);
        a61Var.setOnClickListener(new tr0(this, b));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = wtb.y6;
        rtb rtbVar = plaVar.c;
        uub.X(t8Var, i, rtbVar);
        t8Var.setText(of6.M0(2131746417, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(ol.o());
        LinearLayout.LayoutParams t = sye.t(ds7.u2, -2, 17, 0, 17, 0, 12);
        kub kubVar = s8bVar.a;
        kubVar.addView(t8Var, t);
        a61 a61Var2 = new a61(rtbVar, context, false);
        this.G = a61Var2;
        a61Var2.setMinWidth(ol.M(200.0f));
        kubVar.addView(a61Var2, sye.r(-2, 44, 17));
        s8bVar.addView(zr0Var, 0, sye.c(-1.0f, -1));
        vr0Var.setEmptyView(s8bVar);
        vr0Var.X1 = true;
        vr0Var.Y1 = false;
        hy5 hy5Var = new hy5(new p20(this, b2));
        this.H = hy5Var;
        hy5Var.h(vr0Var);
        as0 as0Var = new as0(context, rtbVar);
        this.K = as0Var;
        addView(as0Var, sye.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            mna mnaVar = this.r;
            vr0 vr0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    mnaVar.setVisibility(8);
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
            lka.E(i);
            yr0 yr0Var = this.w;
            int b2 = yr0Var.b();
            mnaVar.setVisibility(8);
            int i2 = this.d;
            nfc nfcVar = this.h;
            nfcVar.x1(i2);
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
                nfcVar.g1(this.T, (-vr0Var.getPaddingTop()) + this.U);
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
        mna mnaVar = this.r;
        mnaVar.setVisibility(0);
        mnaVar.setAdapter(this.x);
        mnaVar.setPadding(mnaVar.getPaddingLeft(), 0, mnaVar.getPaddingRight(), this.K.getMeasuredHeight() + ol.M(42.0f));
        xr0 xr0Var = this.s;
        xr0Var.x1(j);
        mnaVar.c0();
        xr0Var.O = new ur0(this, (byte) 0);
        ol.W3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            xr0Var.g1(i2, this.U - mnaVar.getPaddingTop());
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
        jbb jbbVar = this.a;
        int size = jbbVar == null ? 0 : jbbVar.i.size();
        jbb jbbVar2 = this.a;
        byte b = 1;
        boolean z = jbbVar2 == null || TextUtils.isEmpty(jbbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        as0 as0Var = this.K;
        as0Var.setVisibility(i3);
        String M02 = z ? of6.M0(2131746409, null) : of6.a0(null, null, 2131746408, o9c.E0(this.a.E, null, null));
        String M03 = of6.M0(2131746431, null);
        e00 e00Var = new e00(this, (byte) 25);
        if (z) {
            i = 2131746411;
        } else {
            if (size > 0) {
                M0 = null;
                wgc wgcVar = (!z || size <= 0) ? new wgc((byte) 4, this, z) : null;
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
                    a61Var.setOnClickListener(new k1(wgcVar, (byte) 20));
                }
                t8 t8Var2 = this.F;
                a61 a61Var2 = this.G;
                s8b s8bVar = this.E;
                if (z) {
                    s8bVar.d.setVisibility(8);
                    s8bVar.e.setText(of6.a0(null, null, 2131746408, o9c.E0(this.a.E, null, null)));
                    s8bVar.f.i(of6.M0(2131746416, null), false, true);
                    t8Var2.setVisibility(0);
                    a61Var2.setVisibility(0);
                    a61Var2.i(of6.M0(2131746410, null), false, true);
                    a61Var2.setOnClickListener(new tr0(this, b));
                } else {
                    s8bVar.d.setVisibility(0);
                    s8bVar.d.setText(of6.M0(2131746412, null));
                    s8bVar.e.setText(of6.G(yg7.s1(i2).l4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    s8bVar.f.i(of6.M0(2131746416, null), false, true);
                    t8Var2.setVisibility(8);
                    a61Var2.setVisibility(8);
                }
                s8bVar.f.setVisibility(this.w.b() >= yg7.s1(i2).l4.C2.f() ? 8 : 0);
            }
            i = 2131746410;
        }
        M0 = of6.M0(i, null);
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
        s8b s8bVar2 = this.E;
        if (z) {
        }
        s8bVar2.f.setVisibility(this.w.b() >= yg7.s1(i2).l4.C2.f() ? 8 : 0);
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

    public void setList(jbb jbbVar) {
        if (this.a != jbbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = jbbVar;
        yr0 yr0Var = this.w;
        yr0Var.e = jbbVar;
        if (yr0Var != yr0Var.s.x) {
            yr0Var.M();
        }
        yr0Var.f();
        cs0 cs0Var = this.x;
        cs0Var.e = jbbVar;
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
