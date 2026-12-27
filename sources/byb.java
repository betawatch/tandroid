// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class byb extends hf7 implements SubMenu {
    public final lf7 A;
    public final hf7 z;

    public byb(Context context, hf7 hf7Var, lf7 lf7Var) {
        super(context);
        this.z = hf7Var;
        this.A = lf7Var;
    }

    @Override // hf7
    public final boolean d(lf7 lf7Var) {
        return this.z.d(lf7Var);
    }

    @Override // hf7
    public final boolean e(hf7 hf7Var, MenuItem menuItem) {
        return super.e(hf7Var, menuItem) || this.z.e(hf7Var, menuItem);
    }

    @Override // hf7
    public final boolean f(lf7 lf7Var) {
        return this.z.f(lf7Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // hf7
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return ayb.i(i, "android:menu:actionviewstates:");
    }

    @Override // hf7
    public final hf7 k() {
        return this.z.k();
    }

    @Override // hf7
    public final boolean m() {
        return this.z.m();
    }

    @Override // hf7
    public final boolean n() {
        return this.z.n();
    }

    @Override // hf7
    public final boolean o() {
        return this.z.o();
    }

    @Override // hf7, android.view.Menu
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

    @Override // hf7, android.view.Menu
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
