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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gs0 extends FrameLayout {
    public final v5b E;
    public final t8 F;
    public final c61 G;
    public final hw5 H;
    public boolean I;
    public boolean J;
    public final ds0 K;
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
    public m8b a;
    public final /* synthetic */ wia a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final yr0 f;
    public final qcc h;
    public final hd3 n;
    public final tka r;
    public final as0 s;
    public final bs0 w;
    public final fs0 x;
    public final cs0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs0(wia wiaVar, Context context) {
        super(context);
        this.a0 = wiaVar;
        this.d = Utilities.j(rha.q1, 6, 2);
        this.e = Utilities.j(rha.q1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        qcc qccVar = new qcc();
        this.h = qccVar;
        byte b2 = 1;
        qccVar.O = new xr0(this, b2);
        qccVar.x1(this.d);
        hd3 hd3Var = new hd3();
        this.n = hd3Var;
        hd3Var.n(280L);
        hd3Var.o(r53.h);
        hd3Var.m = false;
        yr0 yr0Var = new yr0(this, context);
        this.f = yr0Var;
        yr0Var.setScrollingTouchSlop(1);
        yr0Var.setPinnedSectionOffsetY(-hm.L(2.0f));
        yr0Var.setPadding(0, 0, 0, 0);
        yr0Var.setItemAnimator(null);
        yr0Var.setClipToPadding(false);
        yr0Var.setSectionsType(2);
        yr0Var.setLayoutManager(qccVar);
        addView(yr0Var, dve.c(-1.0f, -1));
        yr0Var.i(new zr0(this, b));
        yr0Var.setOnItemClickListener(new u(this, (byte) 8));
        yr0Var.setOnItemLongClickListener(new zg0(this, (byte) 12));
        tka tkaVar = new tka(context, null);
        this.r = tkaVar;
        as0 as0Var = new as0(this, b);
        this.s = as0Var;
        tkaVar.setLayoutManager(as0Var);
        tkaVar.i(new zr0(this, b2));
        as0Var.x1(this.e);
        tkaVar.setVisibility(8);
        addView(tkaVar, dve.c(-1.0f, -1));
        bs0 bs0Var = new bs0(this, context);
        this.w = bs0Var;
        yr0Var.setAdapter(bs0Var);
        fs0 fs0Var = new fs0(this, getContext());
        bs0Var.f = fs0Var;
        this.x = fs0Var;
        tkaVar.setAdapter(fs0Var);
        cs0 cs0Var = new cs0(this, context);
        this.y = cs0Var;
        cs0Var.x = false;
        v5b v5bVar = new v5b(context, cs0Var, 1, null);
        this.E = v5bVar;
        v5bVar.setVisibility(8);
        v5bVar.setAnimateLayoutChange(true);
        addView(v5bVar, dve.c(-1.0f, -1));
        v5bVar.setOnTouchListener(new p8((byte) 18));
        v5bVar.e(true, false);
        v5bVar.b.setVisibility(8);
        v5bVar.d.setText(nd6.M0(2131746393, null));
        v5bVar.e.setText(nd6.G(ye7.t1(wiaVar.b).m4.A2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = nd6.M0(2131746397, null);
        c61 c61Var = v5bVar.f;
        c61Var.i(M0, false, true);
        c61Var.setVisibility(0);
        c61Var.setOnClickListener(new wr0(this, b));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = brb.y6;
        wqb wqbVar = wiaVar.c;
        asb.X(t8Var, i, wqbVar);
        t8Var.setText(nd6.M0(2131746398, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(hm.o());
        LinearLayout.LayoutParams t = dve.t(op7.u2, -2, 17, 0, 17, 0, 12);
        qrb qrbVar = v5bVar.a;
        qrbVar.addView(t8Var, t);
        c61 c61Var2 = new c61(wqbVar, context, false);
        this.G = c61Var2;
        c61Var2.setMinWidth(hm.L(200.0f));
        qrbVar.addView(c61Var2, dve.r(-2, 44, 17));
        v5bVar.addView(cs0Var, 0, dve.c(-1.0f, -1));
        yr0Var.setEmptyView(v5bVar);
        yr0Var.X1 = true;
        yr0Var.Y1 = false;
        hw5 hw5Var = new hw5(new r20(this, b2));
        this.H = hw5Var;
        hw5Var.h(yr0Var);
        ds0 ds0Var = new ds0(context, wqbVar);
        this.K = ds0Var;
        addView(ds0Var, dve.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            tka tkaVar = this.r;
            yr0 yr0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    tkaVar.setVisibility(8);
                    yr0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new cf0(this, b));
                ofFloat.addListener(new y7((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(r53.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            rha.E(i);
            bs0 bs0Var = this.w;
            int b2 = bs0Var.b();
            tkaVar.setVisibility(8);
            int i2 = this.d;
            qcc qccVar = this.h;
            qccVar.x1(i2);
            yr0Var.c0();
            yr0Var.invalidate();
            if (bs0Var.b() == b2) {
                hm.V3(yr0Var);
            } else {
                bs0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                qccVar.g1(this.T, (-yr0Var.getPaddingTop()) + this.U);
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
        tka tkaVar = this.r;
        tkaVar.setVisibility(0);
        tkaVar.setAdapter(this.x);
        tkaVar.setPadding(tkaVar.getPaddingLeft(), 0, tkaVar.getPaddingRight(), this.K.getMeasuredHeight() + hm.L(42.0f));
        as0 as0Var = this.s;
        as0Var.x1(j);
        tkaVar.c0();
        as0Var.O = new xr0(this, (byte) 0);
        hm.V3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            as0Var.g1(i2, this.U - tkaVar.getPaddingTop());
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
        m8b m8bVar = this.a;
        int size = m8bVar == null ? 0 : m8bVar.i.size();
        m8b m8bVar2 = this.a;
        byte b = 1;
        boolean z = m8bVar2 == null || TextUtils.isEmpty(m8bVar2.E);
        int i3 = size > 0 ? 0 : 8;
        ds0 ds0Var = this.K;
        ds0Var.setVisibility(i3);
        String M02 = z ? nd6.M0(2131746390, null) : nd6.a0(null, null, 2131746389, s6c.K0(this.a.E, null, null));
        String M03 = nd6.M0(2131746412, null);
        f00 f00Var = new f00(this, (byte) 25);
        if (z) {
            i = 2131746392;
        } else {
            if (size > 0) {
                M0 = null;
                zdc zdcVar = (!z || size <= 0) ? new zdc((byte) 4, this, z) : null;
                c61 c61Var = (c61) ds0Var.e;
                ((TextView) ds0Var.b).setText(M02);
                ub ubVar = (ub) ds0Var.c;
                ubVar.i(M03, false, true);
                ubVar.setOnClickListener(new k1(f00Var, (byte) 20));
                t8 t8Var = (t8) ds0Var.d;
                if (M0 != null) {
                    t8Var.setVisibility(8);
                    c61Var.setVisibility(8);
                } else {
                    t8Var.setVisibility(0);
                    c61Var.setVisibility(0);
                    c61Var.i(M0, false, true);
                    c61Var.setOnClickListener(new k1(zdcVar, (byte) 21));
                }
                t8 t8Var2 = this.F;
                c61 c61Var2 = this.G;
                v5b v5bVar = this.E;
                if (z) {
                    v5bVar.d.setVisibility(8);
                    v5bVar.e.setText(nd6.a0(null, null, 2131746389, s6c.K0(this.a.E, null, null)));
                    v5bVar.f.i(nd6.M0(2131746397, null), false, true);
                    t8Var2.setVisibility(0);
                    c61Var2.setVisibility(0);
                    c61Var2.i(nd6.M0(2131746391, null), false, true);
                    c61Var2.setOnClickListener(new wr0(this, b));
                } else {
                    v5bVar.d.setVisibility(0);
                    v5bVar.d.setText(nd6.M0(2131746393, null));
                    v5bVar.e.setText(nd6.G(ye7.t1(i2).m4.A2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    v5bVar.f.i(nd6.M0(2131746397, null), false, true);
                    t8Var2.setVisibility(8);
                    c61Var2.setVisibility(8);
                }
                v5bVar.f.setVisibility(this.w.b() >= ye7.t1(i2).m4.A2.f() ? 8 : 0);
            }
            i = 2131746391;
        }
        M0 = nd6.M0(i, null);
        if (z) {
        }
        c61 c61Var3 = (c61) ds0Var.e;
        ((TextView) ds0Var.b).setText(M02);
        ub ubVar2 = (ub) ds0Var.c;
        ubVar2.i(M03, false, true);
        ubVar2.setOnClickListener(new k1(f00Var, (byte) 20));
        t8 t8Var3 = (t8) ds0Var.d;
        if (M0 != null) {
        }
        t8 t8Var22 = this.F;
        c61 c61Var22 = this.G;
        v5b v5bVar2 = this.E;
        if (z) {
        }
        v5bVar2.f.setVisibility(this.w.b() >= ye7.t1(i2).m4.A2.f() ? 8 : 0);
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
        yr0 yr0Var = this.f;
        yr0Var.setPadding(yr0Var.getPaddingLeft(), yr0Var.f3, yr0Var.getPaddingRight(), this.K.getMeasuredHeight() + hm.L(42.0f));
    }

    public void setList(m8b m8bVar) {
        if (this.a != m8bVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = m8bVar;
        bs0 bs0Var = this.w;
        bs0Var.e = m8bVar;
        if (bs0Var != bs0Var.s.x) {
            bs0Var.M();
        }
        bs0Var.f();
        fs0 fs0Var = this.x;
        fs0Var.e = m8bVar;
        if (fs0Var != fs0Var.s.x) {
            fs0Var.M();
        }
        fs0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, hm.L(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
