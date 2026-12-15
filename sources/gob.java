// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gob extends n87 implements SubMenu {
    public final r87 A;
    public final n87 z;

    public gob(Context context, n87 n87Var, r87 r87Var) {
        super(context);
        this.z = n87Var;
        this.A = r87Var;
    }

    @Override // n87
    public final boolean d(r87 r87Var) {
        return this.z.d(r87Var);
    }

    @Override // n87
    public final boolean e(n87 n87Var, MenuItem menuItem) {
        return super.e(n87Var, menuItem) || this.z.e(n87Var, menuItem);
    }

    @Override // n87
    public final boolean f(r87 r87Var) {
        return this.z.f(r87Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // n87
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return ss9.j(i, "android:menu:actionviewstates:");
    }

    @Override // n87
    public final n87 k() {
        return this.z.k();
    }

    @Override // n87
    public final boolean m() {
        return this.z.m();
    }

    @Override // n87
    public final boolean n() {
        return this.z.n();
    }

    @Override // n87
    public final boolean o() {
        return this.z.o();
    }

    @Override // n87, android.view.Menu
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

    @Override // n87, android.view.Menu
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
