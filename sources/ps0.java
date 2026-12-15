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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ps0 extends FrameLayout {
    public final wcb E;
    public final w8 F;
    public final o61 G;
    public final y06 H;
    public boolean I;
    public boolean J;
    public final ms0 K;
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
    public ofb a;
    public final /* synthetic */ kpa a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final hs0 f;
    public final ujc h;
    public final ve3 n;
    public final jra r;
    public final js0 s;
    public final ks0 w;
    public final os0 x;
    public final ls0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps0(kpa kpaVar, Context context) {
        super(context);
        this.a0 = kpaVar;
        this.d = Utilities.j(goa.q1, 6, 2);
        this.e = Utilities.j(goa.q1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        ujc ujcVar = new ujc();
        this.h = ujcVar;
        byte b2 = 1;
        ujcVar.O = new gs0(this, b2);
        ujcVar.x1(this.d);
        ve3 ve3Var = new ve3();
        this.n = ve3Var;
        ve3Var.n(280L);
        ve3Var.o(f73.h);
        ve3Var.m = false;
        hs0 hs0Var = new hs0(this, context);
        this.f = hs0Var;
        hs0Var.setScrollingTouchSlop(1);
        hs0Var.setPinnedSectionOffsetY(-bm.M(2.0f));
        hs0Var.setPadding(0, 0, 0, 0);
        hs0Var.setItemAnimator(null);
        hs0Var.setClipToPadding(false);
        hs0Var.setSectionsType(2);
        hs0Var.setLayoutManager(ujcVar);
        addView(hs0Var, h3f.c(-1.0f, -1));
        hs0Var.i(new is0(this, b));
        hs0Var.setOnItemClickListener(new u(this, (byte) 7));
        hs0Var.setOnItemLongClickListener(new mh0(this, (byte) 11));
        jra jraVar = new jra(context, null);
        this.r = jraVar;
        js0 js0Var = new js0(this, b);
        this.s = js0Var;
        jraVar.setLayoutManager(js0Var);
        jraVar.i(new is0(this, b2));
        js0Var.x1(this.e);
        jraVar.setVisibility(8);
        addView(jraVar, h3f.c(-1.0f, -1));
        ks0 ks0Var = new ks0(this, context);
        this.w = ks0Var;
        hs0Var.setAdapter(ks0Var);
        os0 os0Var = new os0(this, getContext());
        ks0Var.f = os0Var;
        this.x = os0Var;
        jraVar.setAdapter(os0Var);
        ls0 ls0Var = new ls0(this, context);
        this.y = ls0Var;
        ls0Var.x = false;
        wcb wcbVar = new wcb(context, ls0Var, 1, null);
        this.E = wcbVar;
        wcbVar.setVisibility(8);
        wcbVar.setAnimateLayoutChange(true);
        addView(wcbVar, h3f.c(-1.0f, -1));
        wcbVar.setOnTouchListener(new s8((byte) 17));
        wcbVar.e(true, false);
        wcbVar.b.setVisibility(8);
        wcbVar.d.setText(hi6.M0(2131746340, null));
        wcbVar.e.setText(hi6.G(lj7.s1(kpaVar.b).n4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = hi6.M0(2131746344, null);
        o61 o61Var = wcbVar.f;
        o61Var.i(M0, false, true);
        o61Var.setVisibility(0);
        o61Var.setOnClickListener(new fs0(this, b));
        w8 w8Var = new w8(this, context);
        this.F = w8Var;
        int i = cyb.s6;
        yxb yxbVar = kpaVar.c;
        ezb.X(w8Var, i, yxbVar);
        w8Var.setText(hi6.M0(2131746345, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        LinearLayout.LayoutParams t = h3f.t(rv7.u2, -2, 17, 0, 17, 0, 12);
        qyb qybVar = wcbVar.a;
        qybVar.addView(w8Var, t);
        o61 o61Var2 = new o61(yxbVar, context, false);
        this.G = o61Var2;
        o61Var2.setMinWidth(bm.M(200.0f));
        qybVar.addView(o61Var2, h3f.r(-2, 44, 17));
        wcbVar.addView(ls0Var, 0, h3f.c(-1.0f, -1));
        hs0Var.setEmptyView(wcbVar);
        hs0Var.X1 = true;
        hs0Var.Y1 = false;
        y06 y06Var = new y06(new z20(this, b2));
        this.H = y06Var;
        y06Var.h(hs0Var);
        ms0 ms0Var = new ms0(context, yxbVar);
        this.K = ms0Var;
        addView(ms0Var, h3f.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            jra jraVar = this.r;
            hs0 hs0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    jraVar.setVisibility(8);
                    hs0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new lf0(this, b));
                ofFloat.addListener(new a8((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(f73.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            goa.E(i);
            ks0 ks0Var = this.w;
            int b2 = ks0Var.b();
            jraVar.setVisibility(8);
            int i2 = this.d;
            ujc ujcVar = this.h;
            ujcVar.x1(i2);
            hs0Var.d0();
            hs0Var.invalidate();
            if (ks0Var.b() == b2) {
                bm.Y3(hs0Var);
            } else {
                ks0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                ujcVar.g1(this.T, (-hs0Var.getPaddingTop()) + this.U);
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
        jra jraVar = this.r;
        jraVar.setVisibility(0);
        jraVar.setAdapter(this.x);
        jraVar.setPadding(jraVar.getPaddingLeft(), 0, jraVar.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
        js0 js0Var = this.s;
        js0Var.x1(j);
        jraVar.d0();
        js0Var.O = new gs0(this, (byte) 0);
        bm.Y3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            js0Var.g1(i2, this.U - jraVar.getPaddingTop());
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
        ofb ofbVar = this.a;
        int size = ofbVar == null ? 0 : ofbVar.i.size();
        ofb ofbVar2 = this.a;
        byte b = 1;
        boolean z = ofbVar2 == null || TextUtils.isEmpty(ofbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        ms0 ms0Var = this.K;
        ms0Var.setVisibility(i3);
        String M02 = z ? hi6.M0(2131746337, null) : hi6.a0(null, null, 2131746336, xdc.F0(this.a.E, null, null, false));
        String M03 = hi6.M0(2131746359, null);
        uz uzVar = new uz(this, (byte) 26);
        if (z) {
            i = 2131746339;
        } else {
            if (size > 0) {
                M0 = null;
                clc clcVar = (!z || size <= 0) ? new clc((byte) 4, this, z) : null;
                o61 o61Var = (o61) ms0Var.e;
                ((TextView) ms0Var.b).setText(M02);
                xb xbVar = (xb) ms0Var.c;
                xbVar.i(M03, false, true);
                xbVar.setOnClickListener(new k1(uzVar, (byte) 20));
                w8 w8Var = (w8) ms0Var.d;
                if (M0 != null) {
                    w8Var.setVisibility(8);
                    o61Var.setVisibility(8);
                } else {
                    w8Var.setVisibility(0);
                    o61Var.setVisibility(0);
                    o61Var.i(M0, false, true);
                    o61Var.setOnClickListener(new k1(clcVar, (byte) 21));
                }
                w8 w8Var2 = this.F;
                o61 o61Var2 = this.G;
                wcb wcbVar = this.E;
                if (z) {
                    wcbVar.d.setVisibility(8);
                    wcbVar.e.setText(hi6.a0(null, null, 2131746336, xdc.F0(this.a.E, null, null, false)));
                    wcbVar.f.i(hi6.M0(2131746344, null), false, true);
                    w8Var2.setVisibility(0);
                    o61Var2.setVisibility(0);
                    o61Var2.i(hi6.M0(2131746338, null), false, true);
                    o61Var2.setOnClickListener(new fs0(this, b));
                } else {
                    wcbVar.d.setVisibility(0);
                    wcbVar.d.setText(hi6.M0(2131746340, null));
                    wcbVar.e.setText(hi6.G(lj7.s1(i2).n4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    wcbVar.f.i(hi6.M0(2131746344, null), false, true);
                    w8Var2.setVisibility(8);
                    o61Var2.setVisibility(8);
                }
                wcbVar.f.setVisibility(this.w.b() >= lj7.s1(i2).n4.B2.f() ? 8 : 0);
            }
            i = 2131746338;
        }
        M0 = hi6.M0(i, null);
        if (z) {
        }
        o61 o61Var3 = (o61) ms0Var.e;
        ((TextView) ms0Var.b).setText(M02);
        xb xbVar2 = (xb) ms0Var.c;
        xbVar2.i(M03, false, true);
        xbVar2.setOnClickListener(new k1(uzVar, (byte) 20));
        w8 w8Var3 = (w8) ms0Var.d;
        if (M0 != null) {
        }
        w8 w8Var22 = this.F;
        o61 o61Var22 = this.G;
        wcb wcbVar2 = this.E;
        if (z) {
        }
        wcbVar2.f.setVisibility(this.w.b() >= lj7.s1(i2).n4.B2.f() ? 8 : 0);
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
        hs0 hs0Var = this.f;
        hs0Var.setPadding(hs0Var.getPaddingLeft(), hs0Var.g3, hs0Var.getPaddingRight(), this.K.getMeasuredHeight() + bm.M(42.0f));
    }

    public void setList(ofb ofbVar) {
        if (this.a != ofbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = ofbVar;
        ks0 ks0Var = this.w;
        ks0Var.e = ofbVar;
        if (ks0Var != ks0Var.s.x) {
            ks0Var.M();
        }
        ks0Var.f();
        os0 os0Var = this.x;
        os0Var.e = ofbVar;
        if (os0Var != os0Var.s.x) {
            os0Var.M();
        }
        os0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, bm.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
