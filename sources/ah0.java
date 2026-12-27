// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ah0 extends LinearLayout implements m28 {
    public final int a;
    public final bqd b;
    public final TextView c;
    public final nj6 d;
    public il e;
    public final gr2[] f;
    public boolean h;
    public boolean n;

    public ah0(Context context, int i, il ilVar, bqd bqdVar) {
        super(context);
        this.f = new gr2[1];
        this.a = i;
        this.b = bqdVar;
        this.e = ilVar;
        setOrientation(1);
        setPadding(an.M(18.0f), an.M(9.0f), an.M(18.0f), an.M(9.0f));
        int M = an.M(24.0f);
        int i2 = fqd.oj;
        Drawable Z = fqd.Z(M, fqd.u0(i2, bqdVar));
        drd M2 = hrd.M(i2);
        setBackground(Z);
        hrd.j(this, Z, M2, null, bqdVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        hrd.X(textView, fqd.qj, bqdVar);
        textView.setGravity(17);
        addView(textView, hyg.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        nj6 nj6Var = new nj6(context, bqdVar);
        this.d = nj6Var;
        nj6Var.setTextSize(1, 12.0f);
        nj6Var.setText(an.J2(an.S2(oo6.M0(2131749993, null), -1, 0, new zg0(context, bqdVar, (byte) 0), null), true, an.M(2.6666667f), an.M(1.0f)));
        nj6Var.setGravity(17);
        addView(nj6Var, hyg.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = il.b;
        setPadding(an.M(14.0f), an.M(7.0f), an.M(12.0f), an.M(7.0f));
        int M = an.M(18.0f);
        int i = fqd.b5;
        bqd bqdVar = this.b;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i, bqdVar));
        drd M2 = hrd.M(i);
        setBackground(Z);
        hrd.j(this, Z, M2, null, bqdVar);
        setElevation(an.M(2.0f));
        int i2 = fqd.A6;
        TextView textView = this.c;
        hrd.X(textView, i2, bqdVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.F(i3).C() == 0) {
            c.F(i3).O();
        }
        b();
    }

    public final void b() {
        il ilVar = il.b;
        hl j = (this.h || (this.n && this.e == ilVar)) ? hl.j(c.F(this.a).C(), ilVar) : tfb.u(this.a, this.e).p();
        if (this.h) {
            this.c.setText(an.J2(xhb.j1(true, oo6.a0(null, null, 2131749471, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, an.M(2.0f), an.M(0.5f)));
            return;
        }
        il ilVar2 = this.e;
        if (ilVar2 == il.a) {
            this.c.setText(xhb.j1(false, oo6.a0(null, null, 2131749994, oo6.E(j.a(), ',')), 0.6f, null));
            nj6 nj6Var = this.d;
            int i = fqd.pj;
            hrd.X(nj6Var, i, this.b);
            hrd.G(this.d, i, this.b);
            this.d.setText(an.J2(an.S2(oo6.M0(2131749993, null), -1, 0, new f00(this, (byte) 12), null), true, an.M(2.6666667f), an.M(1.0f)));
            return;
        }
        if (ilVar2 == ilVar) {
            this.c.setText(xhb.j1(true, an.X2(oo6.a0(null, null, 2131749992, this.n ? j.o(2).d() : j.b())), 0.6f, this.f));
            this.f[0].a(fqd.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vk0.h();
            sb.append(vk0.f("USD", 2, (long) (j.c() * wp7.w1(this.a).r4.k.i * 100.0d), false));
            nj6 nj6Var2 = this.d;
            int i2 = fqd.qj;
            int i3 = fqd.oj;
            grd grdVar = hrd.a;
            hrd.m(nj6Var2, i2, i3, 3, 0.33f, this.b);
            hrd.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != q28.E3) {
            if (i != q28.i4) {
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
        q28.f(i).b(this, q28.E3);
        q28.f(i).b(this, q28.I3);
        q28.f(i).b(this, q28.i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        q28.f(i).n(this, q28.E3);
        q28.f(i).n(this, q28.I3);
        q28.f(i).n(this, q28.i4);
    }

    public ah0(int i, bqd bqdVar, Context context) {
        this(context, i, il.a, bqdVar);
    }
}
