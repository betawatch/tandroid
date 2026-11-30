// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d6d extends f9 implements j47 {
    public final Context c;
    public final l47 d;
    public uh2 e;
    public WeakReference f;
    public final /* synthetic */ e6d h;

    public d6d(e6d e6dVar, Context context, uh2 uh2Var) {
        this.h = e6dVar;
        this.c = context;
        this.e = uh2Var;
        l47 l47Var = new l47(context);
        l47Var.l = true;
        this.d = l47Var;
        l47Var.e = this;
    }

    @Override // j47
    public final boolean B(l47 l47Var, MenuItem menuItem) {
        uh2 uh2Var = this.e;
        if (uh2Var != null) {
            return ((nca) uh2Var.b).B(this, menuItem);
        }
        return false;
    }

    @Override // j47
    public final void Q1(l47 l47Var) {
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
        e6d e6dVar = this.h;
        if (e6dVar.i != this) {
            return;
        }
        if (e6dVar.p) {
            e6dVar.j = this;
            e6dVar.k = this.e;
        } else {
            this.e.M(this);
        }
        this.e = null;
        e6dVar.a(false);
        ActionBarContextView actionBarContextView = e6dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        e6dVar.c.setHideOnContentScrollEnabled(e6dVar.t);
        e6dVar.i = null;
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
    public final l47 d() {
        return this.d;
    }

    @Override // f9
    public final qjb e() {
        return new qjb(this.c);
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
        l47 l47Var = this.d;
        l47Var.w();
        try {
            this.e.T(this, l47Var);
        } finally {
            l47Var.v();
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
