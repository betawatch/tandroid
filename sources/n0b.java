// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class n0b extends i9 implements l87 {
    public Context c;
    public ActionBarContextView d;
    public vj2 e;
    public WeakReference f;
    public boolean h;
    public n87 n;

    @Override // l87
    public final boolean C(n87 n87Var, MenuItem menuItem) {
        return ((s9d) this.e.b).n(this, menuItem);
    }

    @Override // l87
    public final void R1(n87 n87Var) {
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
        this.e.A(this);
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
    public final n87 d() {
        return this.n;
    }

    @Override // i9
    public final aqb e() {
        return new aqb(this.d.getContext());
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
        this.e.I(this, this.n);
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
