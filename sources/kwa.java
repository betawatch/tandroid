// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kwa extends f9 implements a67 {
    public Context c;
    public ActionBarContextView d;
    public aj2 e;
    public WeakReference f;
    public boolean h;
    public c67 n;

    @Override // a67
    public final boolean B(c67 c67Var, MenuItem menuItem) {
        return ((gea) this.e.b).z(this, menuItem);
    }

    @Override // a67
    public final void Q1(c67 c67Var) {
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
        this.e.G(this);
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
        return this.n;
    }

    @Override // f9
    public final olb e() {
        return new olb(this.d.getContext());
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
        this.e.K(this, this.n);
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
