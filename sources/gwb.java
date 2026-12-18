// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gwb extends de7 implements SubMenu {
    public final he7 A;
    public final de7 z;

    public gwb(Context context, de7 de7Var, he7 he7Var) {
        super(context);
        this.z = de7Var;
        this.A = he7Var;
    }

    @Override // de7
    public final boolean d(he7 he7Var) {
        return this.z.d(he7Var);
    }

    @Override // de7
    public final boolean e(de7 de7Var, MenuItem menuItem) {
        return super.e(de7Var, menuItem) || this.z.e(de7Var, menuItem);
    }

    @Override // de7
    public final boolean f(he7 he7Var) {
        return this.z.f(he7Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // de7
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return le9.l(i, "android:menu:actionviewstates:");
    }

    @Override // de7
    public final de7 k() {
        return this.z.k();
    }

    @Override // de7
    public final boolean m() {
        return this.z.m();
    }

    @Override // de7
    public final boolean n() {
        return this.z.n();
    }

    @Override // de7
    public final boolean o() {
        return this.z.o();
    }

    @Override // de7, android.view.Menu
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

    @Override // de7, android.view.Menu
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
