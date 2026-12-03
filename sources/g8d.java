// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g8d extends f9 implements a67 {
    public final Context c;
    public final c67 d;
    public aj2 e;
    public WeakReference f;
    public final /* synthetic */ h8d h;

    public g8d(h8d h8dVar, Context context, aj2 aj2Var) {
        this.h = h8dVar;
        this.c = context;
        this.e = aj2Var;
        c67 c67Var = new c67(context);
        c67Var.l = true;
        this.d = c67Var;
        c67Var.e = this;
    }

    @Override // a67
    public final boolean B(c67 c67Var, MenuItem menuItem) {
        aj2 aj2Var = this.e;
        if (aj2Var != null) {
            return ((gea) aj2Var.b).z(this, menuItem);
        }
        return false;
    }

    @Override // a67
    public final void Q1(c67 c67Var) {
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
        h8d h8dVar = this.h;
        if (h8dVar.i != this) {
            return;
        }
        if (h8dVar.p) {
            h8dVar.j = this;
            h8dVar.k = this.e;
        } else {
            this.e.G(this);
        }
        this.e = null;
        h8dVar.a(false);
        ActionBarContextView actionBarContextView = h8dVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        h8dVar.c.setHideOnContentScrollEnabled(h8dVar.t);
        h8dVar.i = null;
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
    public final c67 d() {
        return this.d;
    }

    @Override // f9
    public final olb e() {
        return new olb(this.c);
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
        c67 c67Var = this.d;
        c67Var.w();
        try {
            this.e.K(this, c67Var);
        } finally {
            c67Var.v();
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
