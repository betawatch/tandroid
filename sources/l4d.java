// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class l4d extends f9 implements h37 {
    public final Context c;
    public final j37 d;
    public th2 e;
    public WeakReference f;
    public final /* synthetic */ m4d h;

    public l4d(m4d m4dVar, Context context, th2 th2Var) {
        this.h = m4dVar;
        this.c = context;
        this.e = th2Var;
        j37 j37Var = new j37(context);
        j37Var.l = true;
        this.d = j37Var;
        j37Var.e = this;
    }

    @Override // h37
    public final boolean B(j37 j37Var, MenuItem menuItem) {
        th2 th2Var = this.e;
        if (th2Var != null) {
            return ((hba) th2Var.b).B(this, menuItem);
        }
        return false;
    }

    @Override // h37
    public final void Q1(j37 j37Var) {
        if (this.e != null) {
            h();
            b9 b9Var = this.h.f.d;
            if (b9Var != null) {
                b9Var.l();
            }
        }
    }

    @Override // f9
    public final void b() {
        m4d m4dVar = this.h;
        if (m4dVar.i != this) {
            return;
        }
        if (m4dVar.p) {
            m4dVar.j = this;
            m4dVar.k = this.e;
        } else {
            this.e.F(this);
        }
        this.e = null;
        m4dVar.a(false);
        ActionBarContextView actionBarContextView = m4dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        m4dVar.c.setHideOnContentScrollEnabled(m4dVar.t);
        m4dVar.i = null;
    }

    @Override // f9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // f9
    public final j37 d() {
        return this.d;
    }

    @Override // f9
    public final jib e() {
        return new jib(this.c);
    }

    @Override // f9
    public final CharSequence f() {
        return this.h.f.getSubtitle();
    }

    @Override // f9
    public final CharSequence g() {
        return this.h.f.getTitle();
    }

    @Override // f9
    public final void h() {
        if (this.h.i != this) {
            return;
        }
        j37 j37Var = this.d;
        j37Var.w();
        try {
            this.e.M(this, j37Var);
        } finally {
            j37Var.v();
        }
    }

    @Override // f9
    public final boolean i() {
        return this.h.f.J;
    }

    @Override // f9
    public final void l(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // f9
    public final void m(int i) {
        n(this.h.a.getResources().getString(i));
    }

    @Override // f9
    public final void n(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override // f9
    public final void o(int i) {
        p(this.h.a.getResources().getString(i));
    }

    @Override // f9
    public final void p(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override // f9
    public final void q(boolean z) {
        this.a = z;
        this.h.f.setTitleOptional(z);
    }
}
