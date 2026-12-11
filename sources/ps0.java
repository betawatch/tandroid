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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ps0 extends FrameLayout {
    public final gbb E;
    public final v8 F;
    public final l61 G;
    public final a06 H;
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
    public zdb a;
    public final /* synthetic */ zna a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final hs0 f;
    public final uhc h;
    public final he3 n;
    public final xpa r;
    public final js0 s;
    public final ks0 w;
    public final os0 x;
    public final ls0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps0(zna znaVar, Context context) {
        super(context);
        this.a0 = znaVar;
        this.d = Utilities.j(uma.p1, 6, 2);
        this.e = Utilities.j(uma.p1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        uhc uhcVar = new uhc();
        this.h = uhcVar;
        byte b2 = 1;
        uhcVar.O = new gs0(this, b2);
        uhcVar.x1(this.d);
        he3 he3Var = new he3();
        this.n = he3Var;
        he3Var.n(280L);
        he3Var.o(r63.h);
        he3Var.m = false;
        hs0 hs0Var = new hs0(this, context);
        this.f = hs0Var;
        hs0Var.setScrollingTouchSlop(1);
        hs0Var.setPinnedSectionOffsetY(-am.M(2.0f));
        hs0Var.setPadding(0, 0, 0, 0);
        hs0Var.setItemAnimator(null);
        hs0Var.setClipToPadding(false);
        hs0Var.setSectionsType(2);
        hs0Var.setLayoutManager(uhcVar);
        addView(hs0Var, b1f.c(-1.0f, -1));
        hs0Var.i(new is0(this, b));
        hs0Var.setOnItemClickListener(new u(this, (byte) 7));
        hs0Var.setOnItemLongClickListener(new mh0(this, (byte) 11));
        xpa xpaVar = new xpa(context, null);
        this.r = xpaVar;
        js0 js0Var = new js0(this, b);
        this.s = js0Var;
        xpaVar.setLayoutManager(js0Var);
        xpaVar.i(new is0(this, b2));
        js0Var.x1(this.e);
        xpaVar.setVisibility(8);
        addView(xpaVar, b1f.c(-1.0f, -1));
        ks0 ks0Var = new ks0(this, context);
        this.w = ks0Var;
        hs0Var.setAdapter(ks0Var);
        os0 os0Var = new os0(this, getContext());
        ks0Var.f = os0Var;
        this.x = os0Var;
        xpaVar.setAdapter(os0Var);
        ls0 ls0Var = new ls0(this, context);
        this.y = ls0Var;
        ls0Var.x = false;
        gbb gbbVar = new gbb(context, ls0Var, 1, null);
        this.E = gbbVar;
        gbbVar.setVisibility(8);
        gbbVar.setAnimateLayoutChange(true);
        addView(gbbVar, b1f.c(-1.0f, -1));
        gbbVar.setOnTouchListener(new r8((byte) 17));
        gbbVar.e(true, false);
        gbbVar.b.setVisibility(8);
        gbbVar.d.setText(jh6.M0(2131746356, null));
        gbbVar.e.setText(jh6.G(li7.s1(znaVar.b).n4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = jh6.M0(2131746360, null);
        l61 l61Var = gbbVar.f;
        l61Var.i(M0, false, true);
        l61Var.setVisibility(0);
        l61Var.setOnClickListener(new fs0(this, b));
        v8 v8Var = new v8(this, context);
        this.F = v8Var;
        int i = jwb.y6;
        ewb ewbVar = znaVar.c;
        hxb.X(v8Var, i, ewbVar);
        v8Var.setText(jh6.M0(2131746361, null));
        v8Var.setTextSize(1, 14.0f);
        v8Var.setTextAlignment(4);
        v8Var.setGravity(17);
        v8Var.setTypeface(am.o());
        LinearLayout.LayoutParams t = b1f.t(ru7.u2, -2, 17, 0, 17, 0, 12);
        xwb xwbVar = gbbVar.a;
        xwbVar.addView(v8Var, t);
        l61 l61Var2 = new l61(ewbVar, context, false);
        this.G = l61Var2;
        l61Var2.setMinWidth(am.M(200.0f));
        xwbVar.addView(l61Var2, b1f.r(-2, 44, 17));
        gbbVar.addView(ls0Var, 0, b1f.c(-1.0f, -1));
        hs0Var.setEmptyView(gbbVar);
        hs0Var.X1 = true;
        hs0Var.Y1 = false;
        a06 a06Var = new a06(new z20(this, b2));
        this.H = a06Var;
        a06Var.h(hs0Var);
        ms0 ms0Var = new ms0(context, ewbVar);
        this.K = ms0Var;
        addView(ms0Var, b1f.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            xpa xpaVar = this.r;
            hs0 hs0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    xpaVar.setVisibility(8);
                    hs0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new kf0(this, b));
                ofFloat.addListener(new a8((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(r63.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            uma.E(i);
            ks0 ks0Var = this.w;
            int b2 = ks0Var.b();
            xpaVar.setVisibility(8);
            int i2 = this.d;
            uhc uhcVar = this.h;
            uhcVar.x1(i2);
            hs0Var.c0();
            hs0Var.invalidate();
            if (ks0Var.b() == b2) {
                am.Y3(hs0Var);
            } else {
                ks0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                uhcVar.g1(this.T, (-hs0Var.getPaddingTop()) + this.U);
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
        xpa xpaVar = this.r;
        xpaVar.setVisibility(0);
        xpaVar.setAdapter(this.x);
        xpaVar.setPadding(xpaVar.getPaddingLeft(), 0, xpaVar.getPaddingRight(), this.K.getMeasuredHeight() + am.M(42.0f));
        js0 js0Var = this.s;
        js0Var.x1(j);
        xpaVar.c0();
        js0Var.O = new gs0(this, (byte) 0);
        am.Y3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            js0Var.g1(i2, this.U - xpaVar.getPaddingTop());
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
        zdb zdbVar = this.a;
        int size = zdbVar == null ? 0 : zdbVar.i.size();
        zdb zdbVar2 = this.a;
        byte b = 1;
        boolean z = zdbVar2 == null || TextUtils.isEmpty(zdbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        ms0 ms0Var = this.K;
        ms0Var.setVisibility(i3);
        String M02 = z ? jh6.M0(2131746353, null) : jh6.a0(null, null, 2131746352, xbc.F0(this.a.E, null, null, false));
        String M03 = jh6.M0(2131746375, null);
        tz tzVar = new tz(this, (byte) 26);
        if (z) {
            i = 2131746355;
        } else {
            if (size > 0) {
                M0 = null;
                cjc cjcVar = (!z || size <= 0) ? new cjc((byte) 4, this, z) : null;
                l61 l61Var = (l61) ms0Var.e;
                ((TextView) ms0Var.b).setText(M02);
                wb wbVar = (wb) ms0Var.c;
                wbVar.i(M03, false, true);
                wbVar.setOnClickListener(new k1(tzVar, (byte) 20));
                v8 v8Var = (v8) ms0Var.d;
                if (M0 != null) {
                    v8Var.setVisibility(8);
                    l61Var.setVisibility(8);
                } else {
                    v8Var.setVisibility(0);
                    l61Var.setVisibility(0);
                    l61Var.i(M0, false, true);
                    l61Var.setOnClickListener(new k1(cjcVar, (byte) 21));
                }
                v8 v8Var2 = this.F;
                l61 l61Var2 = this.G;
                gbb gbbVar = this.E;
                if (z) {
                    gbbVar.d.setVisibility(8);
                    gbbVar.e.setText(jh6.a0(null, null, 2131746352, xbc.F0(this.a.E, null, null, false)));
                    gbbVar.f.i(jh6.M0(2131746360, null), false, true);
                    v8Var2.setVisibility(0);
                    l61Var2.setVisibility(0);
                    l61Var2.i(jh6.M0(2131746354, null), false, true);
                    l61Var2.setOnClickListener(new fs0(this, b));
                } else {
                    gbbVar.d.setVisibility(0);
                    gbbVar.d.setText(jh6.M0(2131746356, null));
                    gbbVar.e.setText(jh6.G(li7.s1(i2).n4.C2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    gbbVar.f.i(jh6.M0(2131746360, null), false, true);
                    v8Var2.setVisibility(8);
                    l61Var2.setVisibility(8);
                }
                gbbVar.f.setVisibility(this.w.b() >= li7.s1(i2).n4.C2.f() ? 8 : 0);
            }
            i = 2131746354;
        }
        M0 = jh6.M0(i, null);
        if (z) {
        }
        l61 l61Var3 = (l61) ms0Var.e;
        ((TextView) ms0Var.b).setText(M02);
        wb wbVar2 = (wb) ms0Var.c;
        wbVar2.i(M03, false, true);
        wbVar2.setOnClickListener(new k1(tzVar, (byte) 20));
        v8 v8Var3 = (v8) ms0Var.d;
        if (M0 != null) {
        }
        v8 v8Var22 = this.F;
        l61 l61Var22 = this.G;
        gbb gbbVar2 = this.E;
        if (z) {
        }
        gbbVar2.f.setVisibility(this.w.b() >= li7.s1(i2).n4.C2.f() ? 8 : 0);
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
        hs0Var.setPadding(hs0Var.getPaddingLeft(), hs0Var.g3, hs0Var.getPaddingRight(), this.K.getMeasuredHeight() + am.M(42.0f));
    }

    public void setList(zdb zdbVar) {
        if (this.a != zdbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = zdbVar;
        ks0 ks0Var = this.w;
        ks0Var.e = zdbVar;
        if (ks0Var != ks0Var.s.x) {
            ks0Var.M();
        }
        ks0Var.f();
        os0 os0Var = this.x;
        os0Var.e = zdbVar;
        if (os0Var != os0Var.s.x) {
            os0Var.M();
        }
        os0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, am.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
