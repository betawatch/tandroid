// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h2b extends i9 implements n97 {
    public Context c;
    public ActionBarContextView d;
    public vj2 e;
    public WeakReference f;
    public boolean h;
    public p97 n;

    @Override // n97
    public final boolean D(p97 p97Var, MenuItem menuItem) {
        return ((xcd) this.e.b).j(this, menuItem);
    }

    @Override // i9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.P(this);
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
    public final p97 d() {
        return this.n;
    }

    @Override // n97
    public final void d2(p97 p97Var) {
        h();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }

    @Override // i9
    public final gsb e() {
        return new gsb(this.d.getContext());
    }

    @Override // i9
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // i9
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // i9
    public final void h() {
        this.e.T(this, this.n);
    }

    @Override // i9
    public final boolean i() {
        return this.d.J;
    }

    @Override // i9
    public final void l(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // i9
    public final void m(int i) {
        n(this.c.getString(i));
    }

    @Override // i9
    public final void n(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // i9
    public final void o(int i) {
        p(this.c.getString(i));
    }

    @Override // i9
    public final void p(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // i9
    public final void q(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
