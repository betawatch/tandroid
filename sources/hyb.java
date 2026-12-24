// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hyb extends qf7 implements SubMenu {
    public final uf7 A;
    public final qf7 z;

    public hyb(Context context, qf7 qf7Var, uf7 uf7Var) {
        super(context);
        this.z = qf7Var;
        this.A = uf7Var;
    }

    @Override // qf7
    public final boolean d(uf7 uf7Var) {
        return this.z.d(uf7Var);
    }

    @Override // qf7
    public final boolean e(qf7 qf7Var, MenuItem menuItem) {
        return super.e(qf7Var, menuItem) || this.z.e(qf7Var, menuItem);
    }

    @Override // qf7
    public final boolean f(uf7 uf7Var) {
        return this.z.f(uf7Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // qf7
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return dg9.m(i, "android:menu:actionviewstates:");
    }

    @Override // qf7
    public final qf7 k() {
        return this.z.k();
    }

    @Override // qf7
    public final boolean m() {
        return this.z.m();
    }

    @Override // qf7
    public final boolean n() {
        return this.z.n();
    }

    @Override // qf7
    public final boolean o() {
        return this.z.o();
    }

    @Override // qf7, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // qf7, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
