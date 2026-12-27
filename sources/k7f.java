// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k7f extends i9 implements re7 {
    public final Context c;
    public final te7 d;
    public ea7 e;
    public WeakReference f;
    public final /* synthetic */ l7f h;

    public k7f(l7f l7fVar, Context context, ea7 ea7Var) {
        this.h = l7fVar;
        this.c = context;
        this.e = ea7Var;
        te7 te7Var = new te7(context);
        te7Var.l = true;
        this.d = te7Var;
        te7Var.e = this;
    }

    @Override // i9
    public final void b() {
        l7f l7fVar = this.h;
        if (l7fVar.i != this) {
            return;
        }
        if (l7fVar.p) {
            l7fVar.j = this;
            l7fVar.k = this.e;
        } else {
            this.e.t(this);
        }
        this.e = null;
        l7fVar.a(false);
        ActionBarContextView actionBarContextView = l7fVar.f;
        if (actionBarContextView.w == null) {
            actionBarContextView.e();
        }
        l7fVar.c.setHideOnContentScrollEnabled(l7fVar.t);
        l7fVar.i = null;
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
    public final te7 d() {
        return this.d;
    }

    @Override // i9
    public final oyb e() {
        return new oyb(this.c);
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
        te7 te7Var = this.d;
        te7Var.w();
        try {
            this.e.A(this, te7Var);
        } finally {
            te7Var.v();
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

    @Override // re7
    public final boolean s(te7 te7Var, MenuItem menuItem) {
        ea7 ea7Var = this.e;
        if (ea7Var != null) {
            return ((e4f) ea7Var.b).D(this, menuItem);
        }
        return false;
    }

    @Override // re7
    public final void u0(te7 te7Var) {
        if (this.e != null) {
            h();
            e9 e9Var = this.h.f.d;
            if (e9Var != null) {
                e9Var.l();
            }
        }
    }
}
