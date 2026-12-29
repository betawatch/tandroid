// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o0b extends g9 implements n97 {
    public Context c;
    public ActionBarContextView d;
    public c57 e;
    public WeakReference f;
    public boolean h;
    public p97 n;

    @Override // g9
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.y(this);
    }

    @Override // g9
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // g9
    public final p97 d() {
        return this.n;
    }

    @Override // g9
    public final fqb e() {
        return new fqb(this.d.getContext());
    }

    @Override // g9
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // g9
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // g9
    public final void h() {
        this.e.E(this, this.n);
    }

    @Override // g9
    public final boolean i() {
        return this.d.M;
    }

    @Override // n97
    public final boolean j(p97 p97Var, MenuItem menuItem) {
        return ((zzf) this.e.b).x(this, menuItem);
    }

    @Override // g9
    public final void m(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // n97
    public final void n(p97 p97Var) {
        h();
        c9 c9Var = this.d.d;
        if (c9Var != null) {
            c9Var.l();
        }
    }

    @Override // g9
    public final void o(int i) {
        p(this.c.getString(i));
    }

    @Override // g9
    public final void p(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // g9
    public final void q(int i) {
        r(this.c.getString(i));
    }

    @Override // g9
    public final void r(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // g9
    public final void s(boolean z) {
        this.a = z;
        this.d.setTitleOptional(z);
    }
}
