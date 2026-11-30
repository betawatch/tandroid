// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qgb extends j37 implements SubMenu {
    public final n37 A;
    public final j37 z;

    public qgb(Context context, j37 j37Var, n37 n37Var) {
        super(context);
        this.z = j37Var;
        this.A = n37Var;
    }

    @Override // j37
    public final boolean d(n37 n37Var) {
        return this.z.d(n37Var);
    }

    @Override // j37
    public final boolean e(j37 j37Var, MenuItem menuItem) {
        return super.e(j37Var, menuItem) || this.z.e(j37Var, menuItem);
    }

    @Override // j37
    public final boolean f(n37 n37Var) {
        return this.z.f(n37Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // j37
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return ck9.k(i, "android:menu:actionviewstates:");
    }

    @Override // j37
    public final j37 k() {
        return this.z.k();
    }

    @Override // j37
    public final boolean m() {
        return this.z.m();
    }

    @Override // j37
    public final boolean n() {
        return this.z.n();
    }

    @Override // j37
    public final boolean o() {
        return this.z.o();
    }

    @Override // j37, android.view.Menu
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

    @Override // j37, android.view.Menu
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
