// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eob extends l87 implements SubMenu {
    public final p87 A;
    public final l87 z;

    public eob(Context context, l87 l87Var, p87 p87Var) {
        super(context);
        this.z = l87Var;
        this.A = p87Var;
    }

    @Override // l87
    public final boolean d(p87 p87Var) {
        return this.z.d(p87Var);
    }

    @Override // l87
    public final boolean e(l87 l87Var, MenuItem menuItem) {
        return super.e(l87Var, menuItem) || this.z.e(l87Var, menuItem);
    }

    @Override // l87
    public final boolean f(p87 p87Var) {
        return this.z.f(p87Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // l87
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return qs9.j(i, "android:menu:actionviewstates:");
    }

    @Override // l87
    public final l87 k() {
        return this.z.k();
    }

    @Override // l87
    public final boolean m() {
        return this.z.m();
    }

    @Override // l87
    public final boolean n() {
        return this.z.n();
    }

    @Override // l87
    public final boolean o() {
        return this.z.o();
    }

    @Override // l87, android.view.Menu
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

    @Override // l87, android.view.Menu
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
