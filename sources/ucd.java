// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ucd extends i9 implements l87 {
    public final Context c;
    public final n87 d;
    public vj2 e;
    public WeakReference f;
    public final /* synthetic */ vcd h;

    public ucd(vcd vcdVar, Context context, vj2 vj2Var) {
        this.h = vcdVar;
        this.c = context;
        this.e = vj2Var;
        n87 n87Var = new n87(context);
        n87Var.l = true;
        this.d = n87Var;
        n87Var.e = this;
    }

    @Override // l87
    public final boolean C(n87 n87Var, MenuItem menuItem) {
        vj2 vj2Var = this.e;
        if (vj2Var != null) {
            return ((s9d) vj2Var.b).n(this, menuItem);
        }
        return false;
    }

    @Override // l87
    public final void R1(n87 n87Var) {
        if (this.e != null) {
            h();
            e9 e9Var = this.h.f.d;
            if (e9Var != null) {
                e9Var.l();
            }
        }
    }

    @Override // i9
    public final void b() {
        vcd vcdVar = this.h;
        if (vcdVar.i != this) {
            return;
        }
        if (vcdVar.p) {
            vcdVar.j = this;
            vcdVar.k = this.e;
        } else {
            this.e.A(this);
        }
        this.e = null;
        vcdVar.a(false);
        ActionBarContextView actionBarContextView = vcdVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        vcdVar.c.setHideOnContentScrollEnabled(vcdVar.t);
        vcdVar.i = null;
    }

    @Override // i9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // i9
    public final n87 d() {
        return this.d;
    }

    @Override // i9
    public final aqb e() {
        return new aqb(this.c);
    }

    @Override // i9
    public final CharSequence f() {
        return this.h.f.getSubtitle();
    }

    @Override // i9
    public final CharSequence g() {
        return this.h.f.getTitle();
    }

    @Override // i9
    public final void h() {
        if (this.h.i != this) {
            return;
        }
        n87 n87Var = this.d;
        n87Var.w();
        try {
            this.e.I(this, n87Var);
        } finally {
            n87Var.v();
        }
    }

    @Override // i9
    public final boolean i() {
        return this.h.f.J;
    }

    @Override // i9
    public final void l(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // i9
    public final void m(int i) {
        n(this.h.a.getResources().getString(i));
    }

    @Override // i9
    public final void n(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override // i9
    public final void o(int i) {
        p(this.h.a.getResources().getString(i));
    }

    @Override // i9
    public final void p(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override // i9
    public final void q(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
