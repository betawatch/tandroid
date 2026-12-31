// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class chb extends p57 implements SubMenu {
    public final t57 A;
    public final p57 z;

    public chb(Context context, p57 p57Var, t57 t57Var) {
        super(context);
        this.z = p57Var;
        this.A = t57Var;
    }

    @Override // p57
    public final boolean d(t57 t57Var) {
        return this.z.d(t57Var);
    }

    @Override // p57
    public final boolean e(p57 p57Var, MenuItem menuItem) {
        return super.e(p57Var, menuItem) || this.z.e(p57Var, menuItem);
    }

    @Override // p57
    public final boolean f(t57 t57Var) {
        return this.z.f(t57Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // p57
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return loa.k(i, "android:menu:actionviewstates:");
    }

    @Override // p57
    public final p57 k() {
        return this.z.k();
    }

    @Override // p57
    public final boolean m() {
        return this.z.m();
    }

    @Override // p57
    public final boolean n() {
        return this.z.n();
    }

    @Override // p57
    public final boolean o() {
        return this.z.o();
    }

    @Override // p57, android.view.Menu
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

    @Override // p57, android.view.Menu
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
