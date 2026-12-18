// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fnd extends i9 implements be7 {
    public final Context c;
    public final de7 d;
    public yk2 e;
    public WeakReference f;
    public final /* synthetic */ gnd h;

    public fnd(gnd gndVar, Context context, yk2 yk2Var) {
        this.h = gndVar;
        this.c = context;
        this.e = yk2Var;
        de7 de7Var = new de7(context);
        de7Var.l = true;
        this.d = de7Var;
        de7Var.e = this;
    }

    @Override // i9
    public final void b() {
        gnd gndVar = this.h;
        if (gndVar.i != this) {
            return;
        }
        if (gndVar.p) {
            gndVar.j = this;
            gndVar.k = this.e;
        } else {
            this.e.N(this);
        }
        this.e = null;
        gndVar.a(false);
        ActionBarContextView actionBarContextView = gndVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        gndVar.c.setHideOnContentScrollEnabled(gndVar.t);
        gndVar.i = null;
    }

    @Override // i9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // be7
    public final void c1(de7 de7Var) {
        if (this.e != null) {
            h();
            e9 e9Var = this.h.f.d;
            if (e9Var != null) {
                e9Var.l();
            }
        }
    }

    @Override // i9
    public final de7 d() {
        return this.d;
    }

    @Override // i9
    public final zxb e() {
        return new zxb(this.c);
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
        de7 de7Var = this.d;
        de7Var.w();
        try {
            this.e.W(this, de7Var);
        } finally {
            de7Var.v();
        }
    }

    @Override // i9
    public final boolean i() {
        return this.h.f.M;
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

    @Override // be7
    public final boolean x(de7 de7Var, MenuItem menuItem) {
        yk2 yk2Var = this.e;
        if (yk2Var != null) {
            return ((zpa) yk2Var.b).Q(this, menuItem);
        }
        return false;
    }
}
