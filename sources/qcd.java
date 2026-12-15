// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qcd extends i9 implements i87 {
    public final Context c;
    public final k87 d;
    public vj2 e;
    public WeakReference f;
    public final /* synthetic */ rcd h;

    public qcd(rcd rcdVar, Context context, vj2 vj2Var) {
        this.h = rcdVar;
        this.c = context;
        this.e = vj2Var;
        k87 k87Var = new k87(context);
        k87Var.l = true;
        this.d = k87Var;
        k87Var.e = this;
    }

    @Override // i87
    public final boolean C(k87 k87Var, MenuItem menuItem) {
        vj2 vj2Var = this.e;
        if (vj2Var != null) {
            return ((o9d) vj2Var.b).n(this, menuItem);
        }
        return false;
    }

    @Override // i87
    public final void R1(k87 k87Var) {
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
        rcd rcdVar = this.h;
        if (rcdVar.i != this) {
            return;
        }
        if (rcdVar.p) {
            rcdVar.j = this;
            rcdVar.k = this.e;
        } else {
            this.e.A(this);
        }
        this.e = null;
        rcdVar.a(false);
        ActionBarContextView actionBarContextView = rcdVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        rcdVar.c.setHideOnContentScrollEnabled(rcdVar.t);
        rcdVar.i = null;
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
    public final k87 d() {
        return this.d;
    }

    @Override // i9
    public final upb e() {
        return new upb(this.c);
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
        k87 k87Var = this.d;
        k87Var.w();
        try {
            this.e.I(this, k87Var);
        } finally {
            k87Var.v();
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
