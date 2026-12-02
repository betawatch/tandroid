// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class djb extends j57 implements SubMenu {
    public final n57 A;
    public final j57 z;

    public djb(Context context, j57 j57Var, n57 n57Var) {
        super(context);
        this.z = j57Var;
        this.A = n57Var;
    }

    @Override // j57
    public final boolean d(n57 n57Var) {
        return this.z.d(n57Var);
    }

    @Override // j57
    public final boolean e(j57 j57Var, MenuItem menuItem) {
        return super.e(j57Var, menuItem) || this.z.e(j57Var, menuItem);
    }

    @Override // j57
    public final boolean f(n57 n57Var) {
        return this.z.f(n57Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // j57
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return nm9.j(i, "android:menu:actionviewstates:");
    }

    @Override // j57
    public final j57 k() {
        return this.z.k();
    }

    @Override // j57
    public final boolean m() {
        return this.z.m();
    }

    @Override // j57
    public final boolean n() {
        return this.z.n();
    }

    @Override // j57
    public final boolean o() {
        return this.z.o();
    }

    @Override // j57, android.view.Menu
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

    @Override // j57, android.view.Menu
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
