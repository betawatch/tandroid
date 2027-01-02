// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ag0 extends LinearLayout implements fq7 {
    public final int a;
    public final ave b;
    public final TextView c;
    public final x76 d;
    public xk e;
    public final jm2[] f;
    public boolean h;
    public boolean n;

    public ag0(Context context, int i, xk xkVar, ave aveVar) {
        super(context);
        this.f = new jm2[1];
        this.a = i;
        this.b = aveVar;
        this.e = xkVar;
        setOrientation(1);
        setPadding(pm.M(18.0f), pm.M(9.0f), pm.M(18.0f), pm.M(9.0f));
        int M = pm.M(24.0f);
        int i2 = eve.oj;
        Drawable Z = eve.Z(M, eve.u0(i2, aveVar));
        bwe M2 = fwe.M(i2);
        setBackground(Z);
        fwe.j(this, Z, M2, null, aveVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        fwe.X(textView, eve.qj, aveVar);
        textView.setGravity(17);
        addView(textView, f2i.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        x76 x76Var = new x76(context, aveVar);
        this.d = x76Var;
        x76Var.setTextSize(1, 12.0f);
        x76Var.setText(pm.J2(pm.S2(md6.M0(2131749993, null), -1, 0, new zf0(context, aveVar, (byte) 0), null), true, pm.M(2.6666667f), pm.M(1.0f)));
        x76Var.setGravity(17);
        addView(x76Var, f2i.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = xk.b;
        setPadding(pm.M(14.0f), pm.M(7.0f), pm.M(12.0f), pm.M(7.0f));
        int M = pm.M(18.0f);
        int i = eve.b5;
        ave aveVar = this.b;
        ShapeDrawable Z = eve.Z(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        setBackground(Z);
        fwe.j(this, Z, M2, null, aveVar);
        setElevation(pm.M(2.0f));
        int i2 = eve.A6;
        TextView textView = this.c;
        fwe.X(textView, i2, aveVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.F(i3).C() == 0) {
            c.F(i3).O();
        }
        b();
    }

    public final void b() {
        xk xkVar = xk.b;
        wk j = (this.h || (this.n && this.e == xkVar)) ? wk.j(c.F(this.a).C(), xkVar) : nva.u(this.a, this.e).p();
        if (this.h) {
            this.c.setText(pm.J2(oxa.j1(true, md6.a0(null, null, 2131749471, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, pm.M(2.0f), pm.M(0.5f)));
            return;
        }
        xk xkVar2 = this.e;
        if (xkVar2 == xk.a) {
            this.c.setText(oxa.j1(false, md6.a0(null, null, 2131749994, md6.E(j.a(), ',')), 0.6f, null));
            x76 x76Var = this.d;
            int i = eve.pj;
            fwe.X(x76Var, i, this.b);
            fwe.G(this.d, i, this.b);
            this.d.setText(pm.J2(pm.S2(md6.M0(2131749993, null), -1, 0, new lz(this, (byte) 12), null), true, pm.M(2.6666667f), pm.M(1.0f)));
            return;
        }
        if (xkVar2 == xkVar) {
            this.c.setText(oxa.j1(true, pm.X2(md6.a0(null, null, 2131749992, this.n ? j.o(2).d() : j.b())), 0.6f, this.f));
            this.f[0].a(eve.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vj0.h();
            sb.append(vj0.f((long) (j.c() * rd7.w1(this.a).r4.k.i * 100.0d), "USD", 2, false));
            x76 x76Var2 = this.d;
            int i2 = eve.qj;
            int i3 = eve.oj;
            ewe eweVar = fwe.a;
            fwe.m(x76Var2, i2, i3, 3, 0.33f, this.b);
            fwe.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.E3) {
            if (i != jq7.i4) {
                return;
            }
            if (!this.h && !this.n) {
                return;
            }
        }
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return isEnabled() && super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        int i = this.a;
        jq7.f(i).b(this, jq7.E3);
        jq7.f(i).b(this, jq7.I3);
        jq7.f(i).b(this, jq7.i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        jq7.f(i).n(this, jq7.E3);
        jq7.f(i).n(this, jq7.I3);
        jq7.f(i).n(this, jq7.i4);
    }

    public ag0(int i, ave aveVar, Context context) {
        this(context, i, xk.a, aveVar);
    }
}
