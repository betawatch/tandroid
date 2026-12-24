// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cab extends i9 implements of7 {
    public Context c;
    public ActionBarContextView d;
    public ab7 e;
    public WeakReference f;
    public boolean h;
    public qf7 n;

    @Override // of7
    public final void P1(qf7 qf7Var) {
        h();
        e9 e9Var = this.d.d;
        if (e9Var != null) {
            e9Var.l();
        }
    }

    @Override // i9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.u(this);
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
    public final qf7 d() {
        return this.n;
    }

    @Override // i9
    public final c0c e() {
        return new c0c(this.d.getContext());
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
        this.e.E(this, this.n);
    }

    @Override // i9
    public final boolean i() {
        return this.d.M;
    }

    @Override // i9
    public final void l(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // of7
    public final boolean m(qf7 qf7Var, MenuItem menuItem) {
        return ((qra) this.e.b).Q(this, menuItem);
    }

    @Override // i9
    public final void n(int i) {
        o(this.c.getString(i));
    }

    @Override // i9
    public final void o(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // i9
    public final void p(int i) {
        q(this.c.getString(i));
    }

    @Override // i9
    public final void q(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // i9
    public final void r(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
