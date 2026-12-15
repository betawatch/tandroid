// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class k0b extends i9 implements i87 {
    public Context c;
    public ActionBarContextView d;
    public vj2 e;
    public WeakReference f;
    public boolean h;
    public k87 n;

    @Override // i87
    public final boolean C(k87 k87Var, MenuItem menuItem) {
        return ((o9d) this.e.b).n(this, menuItem);
    }

    @Override // i87
    public final void R1(k87 k87Var) {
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
    public final k87 d() {
        return this.n;
    }

    @Override // i9
    public final upb e() {
        return new upb(this.d.getContext());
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
