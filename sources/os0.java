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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class os0 extends FrameLayout {
    public final kbb E;
    public final v8 F;
    public final l61 G;
    public final c06 H;
    public boolean I;
    public boolean J;
    public final ls0 K;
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
    public eeb a;
    public final /* synthetic */ foa a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final gs0 f;
    public final eic h;
    public final je3 n;
    public final dqa r;
    public final is0 s;
    public final js0 w;
    public final ns0 x;
    public final ks0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os0(foa foaVar, Context context) {
        super(context);
        this.a0 = foaVar;
        this.d = Utilities.j(bna.p1, 6, 2);
        this.e = Utilities.j(bna.p1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        eic eicVar = new eic();
        this.h = eicVar;
        byte b2 = 1;
        eicVar.O = new fs0(this, b2);
        eicVar.x1(this.d);
        je3 je3Var = new je3();
        this.n = je3Var;
        je3Var.n(280L);
        je3Var.o(t63.h);
        je3Var.m = false;
        gs0 gs0Var = new gs0(this, context);
        this.f = gs0Var;
        gs0Var.setScrollingTouchSlop(1);
        gs0Var.setPinnedSectionOffsetY(-bm.M(2.0f));
        gs0Var.setPadding(0, 0, 0, 0);
        gs0Var.setItemAnimator(null);
        gs0Var.setClipToPadding(false);
        gs0Var.setSectionsType(2);
        gs0Var.setLayoutManager(eicVar);
        addView(gs0Var, k1f.c(-1.0f, -1));
        gs0Var.i(new hs0(this, b));
        gs0Var.setOnItemClickListener(new u(this, (byte) 7));
        gs0Var.setOnItemLongClickListener(new lh0(this, (byte) 11));
        dqa dqaVar = new dqa(context, null);
        this.r = dqaVar;
        is0 is0Var = new is0(this, b);
        this.s = is0Var;
        dqaVar.setLayoutManager(is0Var);
        dqaVar.i(new hs0(this, b2));
        is0Var.x1(this.e);
        dqaVar.setVisibility(8);
        addView(dqaVar, k1f.c(-1.0f, -1));
        js0 js0Var = new js0(this, context);
        this.w = js0Var;
        gs0Var.setAdapter(js0Var);
        ns0 ns0Var = new ns0(this, getContext());
        js0Var.f = ns0Var;
        this.x = ns0Var;
        dqaVar.setAdapter(ns0Var);
        ks0 ks0Var = new ks0(this, context);
        this.y = ks0Var;
        ks0Var.x = false;
        kbb kbbVar = new kbb(context, ks0Var, 1, null);
        this.E = kbbVar;
        kbbVar.setVisibility(8);
        kbbVar.setAnimateLayoutChange(true);
        addView(kbbVar, k1f.c(-1.0f, -1));
        kbbVar.setOnTouchListener(new r8((byte) 18));
        kbbVar.e(true, false);
        kbbVar.b.setVisibility(8);
        kbbVar.d.setText(kh6.M0(2131746364, null));
        kbbVar.e.setText(kh6.G(xi7.s1(foaVar.b).n4.D2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = kh6.M0(2131746368, null);
        l61 l61Var = kbbVar.f;
        l61Var.i(M0, false, true);
        l61Var.setVisibility(0);
        l61Var.setOnClickListener(new es0(this, b));
        v8 v8Var = new v8(this, context);
        this.F = v8Var;
        int i = nwb.y6;
        iwb iwbVar = foaVar.c;
        lxb.X(v8Var, i, iwbVar);
        v8Var.setText(kh6.M0(2131746369, null));
        v8Var.setTextSize(1, 14.0f);
        v8Var.setTextAlignment(4);
        v8Var.setGravity(17);
        v8Var.setTypeface(bm.o());
        LinearLayout.LayoutParams t = k1f.t(dv7.u2, -2, 17, 0, 17, 0, 12);
        bxb bxbVar = kbbVar.a;
        bxbVar.addView(v8Var, t);
        l61 l61Var2 = new l61(iwbVar, context, false);
        this.G = l61Var2;
        l61Var2.setMinWidth(bm.M(200.0f));
        bxbVar.addView(l61Var2, k1f.r(-2, 44, 17));
        kbbVar.addView(ks0Var, 0, k1f.c(-1.0f, -1));
        gs0Var.setEmptyView(kbbVar);
        gs0Var.X1 = true;
        gs0Var.Y1 = false;
        c06 c06Var = new c06(new a30(this, b2));
        this.H = c06Var;
        c06Var.h(gs0Var);
        ls0 ls0Var = new ls0(context, iwbVar);
        this.K = ls0Var;
        addView(ls0Var, k1f.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            dqa dqaVar = this.r;
            gs0 gs0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    dqaVar.setVisibility(8);
                    gs0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new kf0(this, b));
                ofFloat.addListener(new a8((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(t63.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            bna.E(i);
            js0 js0Var = this.w;
            int b2 = js0Var.b();
            dqaVar.setVisibility(8);
            int i2 = this.d;
            eic eicVar = this.h;
            eicVar.x1(i2);
            gs0Var.c0();
            gs0Var.invalidate();
            if (js0Var.b() == b2) {
                bm.Y3(gs0Var);
            } else {
                js0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                eicVar.g1(this.T, (-gs0Var.getPaddingTop()) + this.U);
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
        dqa dqaVar = this.r;
        dqaVar.setVisibility(0);
        dqaVar.setAdapter(this.x);
        dqaVar.setPadding(dqaVar.getPaddingLeft(), 0, dqaVar.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
        is0 is0Var = this.s;
        is0Var.x1(j);
        dqaVar.c0();
        is0Var.O = new fs0(this, (byte) 0);
        bm.Y3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            is0Var.g1(i2, this.U - dqaVar.getPaddingTop());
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
        eeb eebVar = this.a;
        int size = eebVar == null ? 0 : eebVar.i.size();
        eeb eebVar2 = this.a;
        byte b = 1;
        boolean z = eebVar2 == null || TextUtils.isEmpty(eebVar2.E);
        int i3 = size > 0 ? 0 : 8;
        ls0 ls0Var = this.K;
        ls0Var.setVisibility(i3);
        String M02 = z ? kh6.M0(2131746361, null) : kh6.a0(null, null, 2131746360, dcc.F0(this.a.E, null, null, false));
        String M03 = kh6.M0(2131746383, null);
        bz bzVar = new bz(this, (byte) 27);
        if (z) {
            i = 2131746363;
        } else {
            if (size > 0) {
                M0 = null;
                mjc mjcVar = (!z || size <= 0) ? new mjc((byte) 4, this, z) : null;
                l61 l61Var = (l61) ls0Var.e;
                ((TextView) ls0Var.b).setText(M02);
                xb xbVar = (xb) ls0Var.c;
                xbVar.i(M03, false, true);
                xbVar.setOnClickListener(new k1(bzVar, (byte) 20));
                v8 v8Var = (v8) ls0Var.d;
                if (M0 != null) {
                    v8Var.setVisibility(8);
                    l61Var.setVisibility(8);
                } else {
                    v8Var.setVisibility(0);
                    l61Var.setVisibility(0);
                    l61Var.i(M0, false, true);
                    l61Var.setOnClickListener(new k1(mjcVar, (byte) 21));
                }
                v8 v8Var2 = this.F;
                l61 l61Var2 = this.G;
                kbb kbbVar = this.E;
                if (z) {
                    kbbVar.d.setVisibility(8);
                    kbbVar.e.setText(kh6.a0(null, null, 2131746360, dcc.F0(this.a.E, null, null, false)));
                    kbbVar.f.i(kh6.M0(2131746368, null), false, true);
                    v8Var2.setVisibility(0);
                    l61Var2.setVisibility(0);
                    l61Var2.i(kh6.M0(2131746362, null), false, true);
                    l61Var2.setOnClickListener(new es0(this, b));
                } else {
                    kbbVar.d.setVisibility(0);
                    kbbVar.d.setText(kh6.M0(2131746364, null));
                    kbbVar.e.setText(kh6.G(xi7.s1(i2).n4.D2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    kbbVar.f.i(kh6.M0(2131746368, null), false, true);
                    v8Var2.setVisibility(8);
                    l61Var2.setVisibility(8);
                }
                kbbVar.f.setVisibility(this.w.b() >= xi7.s1(i2).n4.D2.f() ? 8 : 0);
            }
            i = 2131746362;
        }
        M0 = kh6.M0(i, null);
        if (z) {
        }
        l61 l61Var3 = (l61) ls0Var.e;
        ((TextView) ls0Var.b).setText(M02);
        xb xbVar2 = (xb) ls0Var.c;
        xbVar2.i(M03, false, true);
        xbVar2.setOnClickListener(new k1(bzVar, (byte) 20));
        v8 v8Var3 = (v8) ls0Var.d;
        if (M0 != null) {
        }
        v8 v8Var22 = this.F;
        l61 l61Var22 = this.G;
        kbb kbbVar2 = this.E;
        if (z) {
        }
        kbbVar2.f.setVisibility(this.w.b() >= xi7.s1(i2).n4.D2.f() ? 8 : 0);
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
        gs0 gs0Var = this.f;
        gs0Var.setPadding(gs0Var.getPaddingLeft(), gs0Var.g3, gs0Var.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
    }

    public void setList(eeb eebVar) {
        if (this.a != eebVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = eebVar;
        js0 js0Var = this.w;
        js0Var.e = eebVar;
        if (js0Var != js0Var.s.x) {
            js0Var.M();
        }
        js0Var.f();
        ns0 ns0Var = this.x;
        ns0Var.e = eebVar;
        if (ns0Var != ns0Var.s.x) {
            ns0Var.M();
        }
        ns0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, bm.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
