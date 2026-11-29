// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ahb extends d47 implements SubMenu {
    public final h47 A;
    public final d47 z;

    public ahb(Context context, d47 d47Var, h47 h47Var) {
        super(context);
        this.z = d47Var;
        this.A = h47Var;
    }

    @Override // d47
    public final boolean d(h47 h47Var) {
        return this.z.d(h47Var);
    }

    @Override // d47
    public final boolean e(d47 d47Var, MenuItem menuItem) {
        return super.e(d47Var, menuItem) || this.z.e(d47Var, menuItem);
    }

    @Override // d47
    public final boolean f(h47 h47Var) {
        return this.z.f(h47Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // d47
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return mk9.k(i, "android:menu:actionviewstates:");
    }

    @Override // d47
    public final d47 k() {
        return this.z.k();
    }

    @Override // d47
    public final boolean m() {
        return this.z.m();
    }

    @Override // d47
    public final boolean n() {
        return this.z.n();
    }

    @Override // d47
    public final boolean o() {
        return this.z.o();
    }

    @Override // d47, android.view.Menu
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

    @Override // d47, android.view.Menu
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
