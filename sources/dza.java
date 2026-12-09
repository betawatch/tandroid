// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dza extends h9 implements w77 {
    public Context c;
    public ActionBarContextView d;
    public jj2 e;
    public WeakReference f;
    public boolean h;
    public y77 n;

    @Override // w77
    public final boolean A(y77 y77Var, MenuItem menuItem) {
        return ((t7d) this.e.b).n(this, menuItem);
    }

    @Override // w77
    public final void R1(y77 y77Var) {
        h();
        d9 d9Var = this.d.d;
        if (d9Var != null) {
            d9Var.l();
        }
    }

    @Override // h9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.w(this);
    }

    @Override // h9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // h9
    public final y77 d() {
        return this.n;
    }

    @Override // h9
    public final gob e() {
        return new gob(this.d.getContext());
    }

    @Override // h9
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // h9
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // h9
    public final void h() {
        this.e.A(this, this.n);
    }

    @Override // h9
    public final boolean i() {
        return this.d.J;
    }

    @Override // h9
    public final void l(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // h9
    public final void m(int i) {
        n(this.c.getString(i));
    }

    @Override // h9
    public final void n(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // h9
    public final void o(int i) {
        p(this.c.getString(i));
    }

    @Override // h9
    public final void p(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // h9
    public final void q(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
