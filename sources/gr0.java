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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gr0 extends FrameLayout {
    public final u6b E;
    public final t8 F;
    public final d51 G;
    public final pw5 H;
    public boolean I;
    public boolean J;
    public final dr0 K;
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
    public m9b a;
    public final /* synthetic */ vja a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final yq0 f;
    public final mdc h;
    public final lc3 n;
    public final sla r;
    public final ar0 s;
    public final br0 w;
    public final fr0 x;
    public final cr0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr0(vja vjaVar, Context context) {
        super(context);
        this.a0 = vjaVar;
        this.d = Utilities.j(qia.q1, 6, 2);
        this.e = Utilities.j(qia.q1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        mdc mdcVar = new mdc();
        this.h = mdcVar;
        byte b2 = 1;
        mdcVar.O = new xq0(this, b2);
        mdcVar.x1(this.d);
        lc3 lc3Var = new lc3();
        this.n = lc3Var;
        lc3Var.n(280L);
        lc3Var.o(v43.h);
        lc3Var.m = false;
        yq0 yq0Var = new yq0(this, context);
        this.f = yq0Var;
        yq0Var.setScrollingTouchSlop(1);
        yq0Var.setPinnedSectionOffsetY(-hl.M(2.0f));
        yq0Var.setPadding(0, 0, 0, 0);
        yq0Var.setItemAnimator(null);
        yq0Var.setClipToPadding(false);
        yq0Var.setSectionsType(2);
        yq0Var.setLayoutManager(mdcVar);
        addView(yq0Var, rwe.c(-1.0f, -1));
        yq0Var.i(new zq0(this, b));
        yq0Var.setOnItemClickListener(new u(this, (byte) 7));
        yq0Var.setOnItemLongClickListener(new tg0(this, (byte) 10));
        sla slaVar = new sla(context, null);
        this.r = slaVar;
        ar0 ar0Var = new ar0(this, b);
        this.s = ar0Var;
        slaVar.setLayoutManager(ar0Var);
        slaVar.i(new zq0(this, b2));
        ar0Var.x1(this.e);
        slaVar.setVisibility(8);
        addView(slaVar, rwe.c(-1.0f, -1));
        br0 br0Var = new br0(this, context);
        this.w = br0Var;
        yq0Var.setAdapter(br0Var);
        fr0 fr0Var = new fr0(this, getContext());
        br0Var.f = fr0Var;
        this.x = fr0Var;
        slaVar.setAdapter(fr0Var);
        cr0 cr0Var = new cr0(this, context);
        this.y = cr0Var;
        cr0Var.x = false;
        u6b u6bVar = new u6b(context, cr0Var, 1, null);
        this.E = u6bVar;
        u6bVar.setVisibility(8);
        u6bVar.setAnimateLayoutChange(true);
        addView(u6bVar, rwe.c(-1.0f, -1));
        u6bVar.setOnTouchListener(new p8((byte) 18));
        u6bVar.e(true, false);
        u6bVar.b.setVisibility(8);
        u6bVar.d.setText(xd6.M0(2131746417, null));
        u6bVar.e.setText(xd6.G(ef7.s1(vjaVar.b).l4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = xd6.M0(2131746421, null);
        d51 d51Var = u6bVar.f;
        d51Var.i(M0, false, true);
        d51Var.setVisibility(0);
        d51Var.setOnClickListener(new wq0(this, b));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = xrb.y6;
        trb trbVar = vjaVar.c;
        vsb.X(t8Var, i, trbVar);
        t8Var.setText(xd6.M0(2131746422, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(hl.o());
        LinearLayout.LayoutParams t = rwe.t(lq7.u2, -2, 17, 0, 17, 0, 12);
        lsb lsbVar = u6bVar.a;
        lsbVar.addView(t8Var, t);
        d51 d51Var2 = new d51(trbVar, context, false);
        this.G = d51Var2;
        d51Var2.setMinWidth(hl.M(200.0f));
        lsbVar.addView(d51Var2, rwe.r(-2, 44, 17));
        u6bVar.addView(cr0Var, 0, rwe.c(-1.0f, -1));
        yq0Var.setEmptyView(u6bVar);
        yq0Var.X1 = true;
        yq0Var.Y1 = false;
        pw5 pw5Var = new pw5(new r10(this, b2));
        this.H = pw5Var;
        pw5Var.h(yq0Var);
        dr0 dr0Var = new dr0(context, trbVar);
        this.K = dr0Var;
        addView(dr0Var, rwe.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            sla slaVar = this.r;
            yq0 yq0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    slaVar.setVisibility(8);
                    yq0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new ce0(this, b));
                ofFloat.addListener(new y7((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(v43.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            qia.E(i);
            br0 br0Var = this.w;
            int b2 = br0Var.b();
            slaVar.setVisibility(8);
            int i2 = this.d;
            mdc mdcVar = this.h;
            mdcVar.x1(i2);
            yq0Var.c0();
            yq0Var.invalidate();
            if (br0Var.b() == b2) {
                hl.W3(yq0Var);
            } else {
                br0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                mdcVar.g1(this.T, (-yq0Var.getPaddingTop()) + this.U);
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
        sla slaVar = this.r;
        slaVar.setVisibility(0);
        slaVar.setAdapter(this.x);
        slaVar.setPadding(slaVar.getPaddingLeft(), 0, slaVar.getPaddingRight(), this.K.getMeasuredHeight() + hl.M(42.0f));
        ar0 ar0Var = this.s;
        ar0Var.x1(j);
        slaVar.c0();
        ar0Var.O = new xq0(this, (byte) 0);
        hl.W3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            ar0Var.g1(i2, this.U - slaVar.getPaddingTop());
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
        m9b m9bVar = this.a;
        int size = m9bVar == null ? 0 : m9bVar.i.size();
        m9b m9bVar2 = this.a;
        byte b = 1;
        boolean z = m9bVar2 == null || TextUtils.isEmpty(m9bVar2.E);
        int i3 = size > 0 ? 0 : 8;
        dr0 dr0Var = this.K;
        dr0Var.setVisibility(i3);
        String M02 = z ? xd6.M0(2131746414, null) : xd6.a0(null, null, 2131746413, p7c.K0(this.a.E, null, null));
        String M03 = xd6.M0(2131746436, null);
        oz ozVar = new oz(this, (byte) 23);
        if (z) {
            i = 2131746416;
        } else {
            if (size > 0) {
                M0 = null;
                vec vecVar = (!z || size <= 0) ? new vec((byte) 4, this, z) : null;
                d51 d51Var = (d51) dr0Var.e;
                ((TextView) dr0Var.b).setText(M02);
                ub ubVar = (ub) dr0Var.c;
                ubVar.i(M03, false, true);
                ubVar.setOnClickListener(new k1(ozVar, (byte) 19));
                t8 t8Var = (t8) dr0Var.d;
                if (M0 != null) {
                    t8Var.setVisibility(8);
                    d51Var.setVisibility(8);
                } else {
                    t8Var.setVisibility(0);
                    d51Var.setVisibility(0);
                    d51Var.i(M0, false, true);
                    d51Var.setOnClickListener(new k1(vecVar, (byte) 20));
                }
                t8 t8Var2 = this.F;
                d51 d51Var2 = this.G;
                u6b u6bVar = this.E;
                if (z) {
                    u6bVar.d.setVisibility(8);
                    u6bVar.e.setText(xd6.a0(null, null, 2131746413, p7c.K0(this.a.E, null, null)));
                    u6bVar.f.i(xd6.M0(2131746421, null), false, true);
                    t8Var2.setVisibility(0);
                    d51Var2.setVisibility(0);
                    d51Var2.i(xd6.M0(2131746415, null), false, true);
                    d51Var2.setOnClickListener(new wq0(this, b));
                } else {
                    u6bVar.d.setVisibility(0);
                    u6bVar.d.setText(xd6.M0(2131746417, null));
                    u6bVar.e.setText(xd6.G(ef7.s1(i2).l4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    u6bVar.f.i(xd6.M0(2131746421, null), false, true);
                    t8Var2.setVisibility(8);
                    d51Var2.setVisibility(8);
                }
                u6bVar.f.setVisibility(this.w.b() >= ef7.s1(i2).l4.B2.f() ? 8 : 0);
            }
            i = 2131746415;
        }
        M0 = xd6.M0(i, null);
        if (z) {
        }
        d51 d51Var3 = (d51) dr0Var.e;
        ((TextView) dr0Var.b).setText(M02);
        ub ubVar2 = (ub) dr0Var.c;
        ubVar2.i(M03, false, true);
        ubVar2.setOnClickListener(new k1(ozVar, (byte) 19));
        t8 t8Var3 = (t8) dr0Var.d;
        if (M0 != null) {
        }
        t8 t8Var22 = this.F;
        d51 d51Var22 = this.G;
        u6b u6bVar2 = this.E;
        if (z) {
        }
        u6bVar2.f.setVisibility(this.w.b() >= ef7.s1(i2).l4.B2.f() ? 8 : 0);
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
        yq0 yq0Var = this.f;
        yq0Var.setPadding(yq0Var.getPaddingLeft(), yq0Var.f3, yq0Var.getPaddingRight(), this.K.getMeasuredHeight() + hl.M(42.0f));
    }

    public void setList(m9b m9bVar) {
        if (this.a != m9bVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = m9bVar;
        br0 br0Var = this.w;
        br0Var.e = m9bVar;
        if (br0Var != br0Var.s.x) {
            br0Var.M();
        }
        br0Var.f();
        fr0 fr0Var = this.x;
        fr0Var.e = m9bVar;
        if (fr0Var != fr0Var.s.x) {
            fr0Var.M();
        }
        fr0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, hl.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
