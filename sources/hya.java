// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hya extends h9 implements s67 {
    public Context c;
    public ActionBarContextView d;
    public fj2 e;
    public WeakReference f;
    public boolean h;
    public u67 n;

    @Override // s67
    public final boolean B(u67 u67Var, MenuItem menuItem) {
        return ((zfa) this.e.b).B(this, menuItem);
    }

    @Override // s67
    public final void P1(u67 u67Var) {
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
        this.e.C(this);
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
    public final u67 d() {
        return this.n;
    }

    @Override // h9
    public final knb e() {
        return new knb(this.d.getContext());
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
        this.e.H(this, this.n);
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
