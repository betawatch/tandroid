// default package

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class b9 implements f57 {
    public int E;
    public int F;
    public int G;
    public boolean H;
    public y8 J;
    public y8 K;
    public zt4 L;
    public z8 M;
    public final Context a;
    public Context b;
    public l47 c;
    public final LayoutInflater d;
    public e57 e;
    public i57 n;
    public a9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = R.layout.abc_action_menu_layout;
    public final int h = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray I = new SparseBooleanArray();
    public final rq9 N = new rq9((Object) this, (byte) 4);

    public b9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [h57] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View a(p47 p47Var, View view, ViewGroup viewGroup) {
        View actionView = p47Var.getActionView();
        if (actionView == null || p47Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof h57 ? (h57) view : (h57) this.d.inflate(this.h, viewGroup, false);
            actionMenuItemView.a(p47Var);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.n);
            z8 z8Var = this.M;
            if (z8Var == null) {
                z8Var = new z8(this);
                this.M = z8Var;
            }
            actionMenuItemView2.setPopupCallback(z8Var);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(p47Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof d9)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f57
    public final boolean b(xhb xhbVar) {
        boolean z;
        if (xhbVar.hasVisibleItems()) {
            xhb xhbVar2 = xhbVar;
            while (true) {
                l47 l47Var = xhbVar2.z;
                if (l47Var == this.c) {
                    break;
                }
                xhbVar2 = (xhb) l47Var;
            }
            p47 p47Var = xhbVar2.A;
            ViewGroup viewGroup = (ViewGroup) this.n;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof h57) && ((h57) childAt).getItemData() == p47Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = xhbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = xhbVar.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                y8 y8Var = new y8(this, this.b, xhbVar, view);
                this.K = y8Var;
                y8Var.g = z;
                v47 v47Var = y8Var.i;
                if (v47Var != null) {
                    v47Var.o(z);
                }
                y8 y8Var2 = this.K;
                if (!y8Var2.b()) {
                    if (y8Var2.e == null) {
                        llb.g("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    y8Var2.d(0, 0, false, false);
                }
                e57 e57Var = this.e;
                if (e57Var != null) {
                    e57Var.x0(xhbVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // f57
    public final boolean c() {
        ArrayList arrayList;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        l47 l47Var = this.c;
        View view = null;
        if (l47Var != null) {
            arrayList = l47Var.l();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i3 = this.G;
        int i4 = this.F;
        ViewGroup viewGroup = (ViewGroup) this.n;
        int i5 = 0;
        boolean z4 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            p47 p47Var = (p47) arrayList.get(i5);
            int i8 = p47Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z4 = true;
            }
            if (this.H && p47Var.C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.x && (z4 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = this.I;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            p47 p47Var2 = (p47) arrayList.get(i10);
            int i12 = p47Var2.y;
            boolean z5 = (i12 & 2) == i2 ? z : false;
            int i13 = p47Var2.b;
            if (z5) {
                View a = a(p47Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                p47Var2.f(z);
                z2 = z;
            } else if ((i12 & 1) == z) {
                boolean z6 = sparseBooleanArray.get(i13);
                boolean z7 = ((i9 > 0 || z6) && i4 > 0) ? z : false;
                if (z7) {
                    View a2 = a(p47Var2, view, viewGroup);
                    a2.measure(0, 0);
                    int measuredWidth2 = a2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z7 &= i4 + i11 > 0 ? z : false;
                }
                if (z7 && i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                } else if (z6) {
                    sparseBooleanArray.put(i13, false);
                    int i14 = 0;
                    while (i14 < i10) {
                        p47 p47Var3 = (p47) arrayList.get(i14);
                        if (p47Var3.b == i13) {
                            z3 = z;
                            if ((p47Var3.x & 32) == 32) {
                                i9++;
                            }
                            p47Var3.f(false);
                        } else {
                            z3 = z;
                        }
                        i14++;
                        z = z3;
                    }
                }
                z2 = z;
                if (z7) {
                    i9--;
                }
                p47Var2.f(z7);
            } else {
                z2 = z;
                p47Var2.f(false);
            }
            i10++;
            z = z2;
            view = null;
            i2 = 2;
        }
        return z;
    }

    public final boolean d() {
        Object obj;
        zt4 zt4Var = this.L;
        if (zt4Var != null && (obj = this.n) != null) {
            ((View) obj).removeCallbacks(zt4Var);
            this.L = null;
            return true;
        }
        y8 y8Var = this.J;
        if (y8Var == null) {
            return false;
        }
        if (y8Var.b()) {
            y8Var.i.dismiss();
        }
        return true;
    }

    @Override // f57
    public final boolean e(p47 p47Var) {
        return false;
    }

    @Override // f57
    public final void f(l47 l47Var, boolean z) {
        d();
        y8 y8Var = this.K;
        if (y8Var != null && y8Var.b()) {
            y8Var.i.dismiss();
        }
        e57 e57Var = this.e;
        if (e57Var != null) {
            e57Var.f(l47Var, z);
        }
    }

    public final boolean g() {
        y8 y8Var = this.J;
        return y8Var != null && y8Var.b();
    }

    @Override // f57
    public final void h(e57 e57Var) {
        throw null;
    }

    @Override // f57
    public final boolean i(p47 p47Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f57
    public final void j() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            l47 l47Var = this.c;
            if (l47Var != null) {
                l47Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    p47 p47Var = (p47) l.get(i2);
                    if ((p47Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        p47 itemData = childAt instanceof h57 ? ((h57) childAt).getItemData() : null;
                        View a = a(p47Var, childAt, viewGroup);
                        if (p47Var != itemData) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a);
                            }
                            ((ViewGroup) this.n).addView(a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.r) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.n).requestLayout();
        l47 l47Var2 = this.c;
        if (l47Var2 != null) {
            l47Var2.i();
            ArrayList arrayList2 = l47Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                q47 q47Var = ((p47) arrayList2.get(i3)).A;
            }
        }
        l47 l47Var3 = this.c;
        if (l47Var3 != null) {
            l47Var3.i();
            arrayList = l47Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((p47) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        a9 a9Var = this.r;
        if (z) {
            if (a9Var == null) {
                a9Var = new a9(this, this.a);
                this.r = a9Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) a9Var.getParent();
            if (viewGroup3 != this.n) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.r);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.n;
                a9 a9Var2 = this.r;
                actionMenuView.getClass();
                d9 i4 = ActionMenuView.i();
                i4.a = true;
                actionMenuView.addView(a9Var2, i4);
            }
        } else if (a9Var != null) {
            Object parent = a9Var.getParent();
            Object obj = this.n;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override // f57
    public final void k(Context context, l47 l47Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = l47Var;
        Resources resources = context.getResources();
        if (!this.y) {
            this.x = true;
        }
        int i = 2;
        this.E = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.G = i;
        int i4 = this.E;
        if (this.x) {
            if (this.r == null) {
                a9 a9Var = new a9(this, this.a);
                this.r = a9Var;
                if (this.w) {
                    a9Var.setImageDrawable(this.s);
                    this.s = null;
                    this.w = false;
                }
                this.r.measure(0, 0);
            }
            i4 -= this.r.getMeasuredWidth();
        } else {
            this.r = null;
        }
        this.F = i4;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        l47 l47Var;
        boolean z = false;
        if (this.x && !g() && (l47Var = this.c) != null && this.n != null && this.L == null) {
            l47Var.i();
            if (!l47Var.j.isEmpty()) {
                zt4 zt4Var = new zt4(this, new y8(this, this.b, this.c, this.r), z, (byte) 1);
                this.L = zt4Var;
                ((View) this.n).post(zt4Var);
                return true;
            }
        }
        return false;
    }
}
