// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class imb extends m77 implements SubMenu {
    public final q77 A;
    public final m77 z;

    public imb(Context context, m77 m77Var, q77 q77Var) {
        super(context);
        this.z = m77Var;
        this.A = q77Var;
    }

    @Override // m77
    public final boolean d(q77 q77Var) {
        return this.z.d(q77Var);
    }

    @Override // m77
    public final boolean e(m77 m77Var, MenuItem menuItem) {
        return super.e(m77Var, menuItem) || this.z.e(m77Var, menuItem);
    }

    @Override // m77
    public final boolean f(q77 q77Var) {
        return this.z.f(q77Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // m77
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return gp9.k(i, "android:menu:actionviewstates:");
    }

    @Override // m77
    public final m77 k() {
        return this.z.k();
    }

    @Override // m77
    public final boolean m() {
        return this.z.m();
    }

    @Override // m77
    public final boolean n() {
        return this.z.n();
    }

    @Override // m77
    public final boolean o() {
        return this.z.o();
    }

    @Override // m77, android.view.Menu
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

    @Override // m77, android.view.Menu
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
