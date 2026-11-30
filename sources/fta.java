// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fta extends f9 implements h37 {
    public Context c;
    public ActionBarContextView d;
    public th2 e;
    public WeakReference f;
    public boolean h;
    public j37 n;

    @Override // h37
    public final boolean B(j37 j37Var, MenuItem menuItem) {
        return ((hba) this.e.b).B(this, menuItem);
    }

    @Override // h37
    public final void Q1(j37 j37Var) {
        h();
        b9 b9Var = this.d.d;
        if (b9Var != null) {
            b9Var.l();
        }
    }

    @Override // f9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.F(this);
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
        return this.n;
    }

    @Override // f9
    public final jib e() {
        return new jib(this.d.getContext());
    }

    @Override // f9
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // f9
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // f9
    public final void h() {
        this.e.M(this, this.n);
    }

    @Override // f9
    public final boolean i() {
        return this.d.J;
    }

    @Override // f9
    public final void l(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // f9
    public final void m(int i) {
        n(this.c.getString(i));
    }

    @Override // f9
    public final void n(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // f9
    public final void o(int i) {
        p(this.c.getString(i));
    }

    @Override // f9
    public final void p(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // f9
    public final void q(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
