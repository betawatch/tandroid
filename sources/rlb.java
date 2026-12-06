// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rlb extends u67 implements SubMenu {
    public final y67 A;
    public final u67 z;

    public rlb(Context context, u67 u67Var, y67 y67Var) {
        super(context);
        this.z = u67Var;
        this.A = y67Var;
    }

    @Override // u67
    public final boolean d(y67 y67Var) {
        return this.z.d(y67Var);
    }

    @Override // u67
    public final boolean e(u67 u67Var, MenuItem menuItem) {
        return super.e(u67Var, menuItem) || this.z.e(u67Var, menuItem);
    }

    @Override // u67
    public final boolean f(y67 y67Var) {
        return this.z.f(y67Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // u67
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return to9.k(i, "android:menu:actionviewstates:");
    }

    @Override // u67
    public final u67 k() {
        return this.z.k();
    }

    @Override // u67
    public final boolean m() {
        return this.z.m();
    }

    @Override // u67
    public final boolean n() {
        return this.z.n();
    }

    @Override // u67
    public final boolean o() {
        return this.z.o();
    }

    @Override // u67, android.view.Menu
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

    @Override // u67, android.view.Menu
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
