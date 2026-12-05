// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jlb extends o67 implements SubMenu {
    public final s67 A;
    public final o67 z;

    public jlb(Context context, o67 o67Var, s67 s67Var) {
        super(context);
        this.z = o67Var;
        this.A = s67Var;
    }

    @Override // o67
    public final boolean d(s67 s67Var) {
        return this.z.d(s67Var);
    }

    @Override // o67
    public final boolean e(o67 o67Var, MenuItem menuItem) {
        return super.e(o67Var, menuItem) || this.z.e(o67Var, menuItem);
    }

    @Override // o67
    public final boolean f(s67 s67Var) {
        return this.z.f(s67Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // o67
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return io9.j(i, "android:menu:actionviewstates:");
    }

    @Override // o67
    public final o67 k() {
        return this.z.k();
    }

    @Override // o67
    public final boolean m() {
        return this.z.m();
    }

    @Override // o67
    public final boolean n() {
        return this.z.n();
    }

    @Override // o67
    public final boolean o() {
        return this.z.o();
    }

    @Override // o67, android.view.Menu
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

    @Override // o67, android.view.Menu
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
