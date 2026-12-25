// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d9b extends i9 implements ze7 {
    public Context c;
    public ActionBarContextView d;
    public la7 e;
    public WeakReference f;
    public boolean h;
    public bf7 n;

    @Override // ze7
    public final void P1(bf7 bf7Var) {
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
    public final bf7 d() {
        return this.n;
    }

    @Override // i9
    public final vyb e() {
        return new vyb(this.d.getContext());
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

    @Override // ze7
    public final boolean m(bf7 bf7Var, MenuItem menuItem) {
        return ((qqa) this.e.b).Q(this, menuItem);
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
