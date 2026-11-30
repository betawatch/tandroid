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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gr0 extends FrameLayout {
    public final o5b E;
    public final t8 F;
    public final d51 G;
    public final mv5 H;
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
    public f8b a;
    public final /* synthetic */ oia a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final yq0 f;
    public final fcc h;
    public final ic3 n;
    public final mka r;
    public final ar0 s;
    public final br0 w;
    public final fr0 x;
    public final cr0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr0(oia oiaVar, Context context) {
        super(context);
        this.a0 = oiaVar;
        this.d = Utilities.j(kha.q1, 6, 2);
        this.e = Utilities.j(kha.q1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        fcc fccVar = new fcc();
        this.h = fccVar;
        byte b2 = 1;
        fccVar.O = new xq0(this, b2);
        fccVar.x1(this.d);
        ic3 ic3Var = new ic3();
        this.n = ic3Var;
        ic3Var.n(280L);
        ic3Var.o(t43.h);
        ic3Var.m = false;
        yq0 yq0Var = new yq0(this, context);
        this.f = yq0Var;
        yq0Var.setScrollingTouchSlop(1);
        yq0Var.setPinnedSectionOffsetY(-gl.M(2.0f));
        yq0Var.setPadding(0, 0, 0, 0);
        yq0Var.setItemAnimator(null);
        yq0Var.setClipToPadding(false);
        yq0Var.setSectionsType(2);
        yq0Var.setLayoutManager(fccVar);
        addView(yq0Var, que.c(-1.0f, -1));
        yq0Var.i(new zq0(this, b));
        yq0Var.setOnItemClickListener(new u(this, (byte) 7));
        yq0Var.setOnItemLongClickListener(new tg0(this, (byte) 10));
        mka mkaVar = new mka(context, null);
        this.r = mkaVar;
        ar0 ar0Var = new ar0(this, b);
        this.s = ar0Var;
        mkaVar.setLayoutManager(ar0Var);
        mkaVar.i(new zq0(this, b2));
        ar0Var.x1(this.e);
        mkaVar.setVisibility(8);
        addView(mkaVar, que.c(-1.0f, -1));
        br0 br0Var = new br0(this, context);
        this.w = br0Var;
        yq0Var.setAdapter(br0Var);
        fr0 fr0Var = new fr0(this, getContext());
        br0Var.f = fr0Var;
        this.x = fr0Var;
        mkaVar.setAdapter(fr0Var);
        cr0 cr0Var = new cr0(this, context);
        this.y = cr0Var;
        cr0Var.x = false;
        o5b o5bVar = new o5b(context, cr0Var, 1, null);
        this.E = o5bVar;
        o5bVar.setVisibility(8);
        o5bVar.setAnimateLayoutChange(true);
        addView(o5bVar, que.c(-1.0f, -1));
        o5bVar.setOnTouchListener(new p8((byte) 18));
        o5bVar.e(true, false);
        o5bVar.b.setVisibility(8);
        o5bVar.d.setText(sc6.M0(2131746417, null));
        o5bVar.e.setText(sc6.G(ce7.s1(oiaVar.b).l4.A2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = sc6.M0(2131746421, null);
        d51 d51Var = o5bVar.f;
        d51Var.i(M0, false, true);
        d51Var.setVisibility(0);
        d51Var.setOnClickListener(new wq0(this, b));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = pqb.y6;
        kqb kqbVar = oiaVar.c;
        nrb.X(t8Var, i, kqbVar);
        t8Var.setText(sc6.M0(2131746422, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(gl.o());
        LinearLayout.LayoutParams t = que.t(ep7.u2, -2, 17, 0, 17, 0, 12);
        drb drbVar = o5bVar.a;
        drbVar.addView(t8Var, t);
        d51 d51Var2 = new d51(kqbVar, context, false);
        this.G = d51Var2;
        d51Var2.setMinWidth(gl.M(200.0f));
        drbVar.addView(d51Var2, que.r(-2, 44, 17));
        o5bVar.addView(cr0Var, 0, que.c(-1.0f, -1));
        yq0Var.setEmptyView(o5bVar);
        yq0Var.X1 = true;
        yq0Var.Y1 = false;
        mv5 mv5Var = new mv5(new r10(this, b2));
        this.H = mv5Var;
        mv5Var.h(yq0Var);
        dr0 dr0Var = new dr0(context, kqbVar);
        this.K = dr0Var;
        addView(dr0Var, que.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            mka mkaVar = this.r;
            yq0 yq0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    mkaVar.setVisibility(8);
                    yq0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new ce0(this, b));
                ofFloat.addListener(new y7((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(t43.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            kha.E(i);
            br0 br0Var = this.w;
            int b2 = br0Var.b();
            mkaVar.setVisibility(8);
            int i2 = this.d;
            fcc fccVar = this.h;
            fccVar.x1(i2);
            yq0Var.c0();
            yq0Var.invalidate();
            if (br0Var.b() == b2) {
                gl.W3(yq0Var);
            } else {
                br0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                fccVar.g1(this.T, (-yq0Var.getPaddingTop()) + this.U);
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
        mka mkaVar = this.r;
        mkaVar.setVisibility(0);
        mkaVar.setAdapter(this.x);
        mkaVar.setPadding(mkaVar.getPaddingLeft(), 0, mkaVar.getPaddingRight(), this.K.getMeasuredHeight() + gl.M(42.0f));
        ar0 ar0Var = this.s;
        ar0Var.x1(j);
        mkaVar.c0();
        ar0Var.O = new xq0(this, (byte) 0);
        gl.W3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            ar0Var.g1(i2, this.U - mkaVar.getPaddingTop());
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
        f8b f8bVar = this.a;
        int size = f8bVar == null ? 0 : f8bVar.i.size();
        f8b f8bVar2 = this.a;
        byte b = 1;
        boolean z = f8bVar2 == null || TextUtils.isEmpty(f8bVar2.E);
        int i3 = size > 0 ? 0 : 8;
        dr0 dr0Var = this.K;
        dr0Var.setVisibility(i3);
        String M02 = z ? sc6.M0(2131746414, null) : sc6.a0(null, null, 2131746413, i6c.K0(this.a.E, null, null));
        String M03 = sc6.M0(2131746436, null);
        oz ozVar = new oz(this, (byte) 23);
        if (z) {
            i = 2131746416;
        } else {
            if (size > 0) {
                M0 = null;
                odc odcVar = (!z || size <= 0) ? new odc((byte) 4, this, z) : null;
                d51 d51Var = (d51) dr0Var.e;
                ((TextView) dr0Var.b).setText(M02);
                tb tbVar = (tb) dr0Var.c;
                tbVar.i(M03, false, true);
                tbVar.setOnClickListener(new k1(ozVar, (byte) 19));
                t8 t8Var = (t8) dr0Var.d;
                if (M0 != null) {
                    t8Var.setVisibility(8);
                    d51Var.setVisibility(8);
                } else {
                    t8Var.setVisibility(0);
                    d51Var.setVisibility(0);
                    d51Var.i(M0, false, true);
                    d51Var.setOnClickListener(new k1(odcVar, (byte) 20));
                }
                t8 t8Var2 = this.F;
                d51 d51Var2 = this.G;
                o5b o5bVar = this.E;
                if (z) {
                    o5bVar.d.setVisibility(8);
                    o5bVar.e.setText(sc6.a0(null, null, 2131746413, i6c.K0(this.a.E, null, null)));
                    o5bVar.f.i(sc6.M0(2131746421, null), false, true);
                    t8Var2.setVisibility(0);
                    d51Var2.setVisibility(0);
                    d51Var2.i(sc6.M0(2131746415, null), false, true);
                    d51Var2.setOnClickListener(new wq0(this, b));
                } else {
                    o5bVar.d.setVisibility(0);
                    o5bVar.d.setText(sc6.M0(2131746417, null));
                    o5bVar.e.setText(sc6.G(ce7.s1(i2).l4.A2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    o5bVar.f.i(sc6.M0(2131746421, null), false, true);
                    t8Var2.setVisibility(8);
                    d51Var2.setVisibility(8);
                }
                o5bVar.f.setVisibility(this.w.b() >= ce7.s1(i2).l4.A2.f() ? 8 : 0);
            }
            i = 2131746415;
        }
        M0 = sc6.M0(i, null);
        if (z) {
        }
        d51 d51Var3 = (d51) dr0Var.e;
        ((TextView) dr0Var.b).setText(M02);
        tb tbVar2 = (tb) dr0Var.c;
        tbVar2.i(M03, false, true);
        tbVar2.setOnClickListener(new k1(ozVar, (byte) 19));
        t8 t8Var3 = (t8) dr0Var.d;
        if (M0 != null) {
        }
        t8 t8Var22 = this.F;
        d51 d51Var22 = this.G;
        o5b o5bVar2 = this.E;
        if (z) {
        }
        o5bVar2.f.setVisibility(this.w.b() >= ce7.s1(i2).l4.A2.f() ? 8 : 0);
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
        yq0Var.setPadding(yq0Var.getPaddingLeft(), yq0Var.f3, yq0Var.getPaddingRight(), this.K.getMeasuredHeight() + gl.M(42.0f));
    }

    public void setList(f8b f8bVar) {
        if (this.a != f8bVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = f8bVar;
        br0 br0Var = this.w;
        br0Var.e = f8bVar;
        if (br0Var != br0Var.s.x) {
            br0Var.M();
        }
        br0Var.f();
        fr0 fr0Var = this.x;
        fr0Var.e = f8bVar;
        if (fr0Var != fr0Var.s.x) {
            fr0Var.M();
        }
        fr0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, gl.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
