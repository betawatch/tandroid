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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d9 implements o77 {
    public int E;
    public int F;
    public int G;
    public boolean H;
    public a9 J;
    public a9 K;
    public dw4 L;
    public b9 M;
    public final Context a;
    public Context b;
    public u67 c;
    public final LayoutInflater d;
    public n77 e;
    public r77 n;
    public c9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = R.layout.abc_action_menu_layout;
    public final int h = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray I = new SparseBooleanArray();
    public final bu9 N = new bu9((Object) this, (byte) 3);

    public d9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [q77] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View a(y67 y67Var, View view, ViewGroup viewGroup) {
        View actionView = y67Var.getActionView();
        if (actionView == null || y67Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof q77 ? (q77) view : (q77) this.d.inflate(this.h, viewGroup, false);
            actionMenuItemView.a(y67Var);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.n);
            b9 b9Var = this.M;
            if (b9Var == null) {
                b9Var = new b9(this);
                this.M = b9Var;
            }
            actionMenuItemView2.setPopupCallback(b9Var);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(y67Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof f9)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o77
    public final boolean b(rlb rlbVar) {
        boolean z;
        if (rlbVar.hasVisibleItems()) {
            rlb rlbVar2 = rlbVar;
            while (true) {
                u67 u67Var = rlbVar2.z;
                if (u67Var == this.c) {
                    break;
                }
                rlbVar2 = (rlb) u67Var;
            }
            y67 y67Var = rlbVar2.A;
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
                    if ((childAt instanceof q77) && ((q77) childAt).getItemData() == y67Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = rlbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = rlbVar.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                a9 a9Var = new a9(this, this.b, rlbVar, view);
                this.K = a9Var;
                a9Var.g = z;
                e77 e77Var = a9Var.i;
                if (e77Var != null) {
                    e77Var.o(z);
                }
                a9 a9Var2 = this.K;
                if (!a9Var2.b()) {
                    if (a9Var2.e == null) {
                        fpb.c("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    a9Var2.d(0, 0, false, false);
                }
                n77 n77Var = this.e;
                if (n77Var != null) {
                    n77Var.I0(rlbVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // o77
    public final boolean c() {
        ArrayList arrayList;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        u67 u67Var = this.c;
        View view = null;
        if (u67Var != null) {
            arrayList = u67Var.l();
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
            y67 y67Var = (y67) arrayList.get(i5);
            int i8 = y67Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z4 = true;
            }
            if (this.H && y67Var.C) {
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
            y67 y67Var2 = (y67) arrayList.get(i10);
            int i12 = y67Var2.y;
            boolean z5 = (i12 & 2) == i2 ? z : false;
            int i13 = y67Var2.b;
            if (z5) {
                View a = a(y67Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                y67Var2.f(z);
                z2 = z;
            } else if ((i12 & 1) == z) {
                boolean z6 = sparseBooleanArray.get(i13);
                boolean z7 = ((i9 > 0 || z6) && i4 > 0) ? z : false;
                if (z7) {
                    View a2 = a(y67Var2, view, viewGroup);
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
                        y67 y67Var3 = (y67) arrayList.get(i14);
                        if (y67Var3.b == i13) {
                            z3 = z;
                            if ((y67Var3.x & 32) == 32) {
                                i9++;
                            }
                            y67Var3.f(false);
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
                y67Var2.f(z7);
            } else {
                z2 = z;
                y67Var2.f(false);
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
        dw4 dw4Var = this.L;
        if (dw4Var != null && (obj = this.n) != null) {
            ((View) obj).removeCallbacks(dw4Var);
            this.L = null;
            return true;
        }
        a9 a9Var = this.J;
        if (a9Var == null) {
            return false;
        }
        if (a9Var.b()) {
            a9Var.i.dismiss();
        }
        return true;
    }

    @Override // o77
    public final void e(u67 u67Var, boolean z) {
        d();
        a9 a9Var = this.K;
        if (a9Var != null && a9Var.b()) {
            a9Var.i.dismiss();
        }
        n77 n77Var = this.e;
        if (n77Var != null) {
            n77Var.e(u67Var, z);
        }
    }

    @Override // o77
    public final boolean f(y67 y67Var) {
        return false;
    }

    public final boolean g() {
        a9 a9Var = this.J;
        return a9Var != null && a9Var.b();
    }

    @Override // o77
    public final void h(n77 n77Var) {
        throw null;
    }

    @Override // o77
    public final boolean i(y67 y67Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o77
    public final void j() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            u67 u67Var = this.c;
            if (u67Var != null) {
                u67Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    y67 y67Var = (y67) l.get(i2);
                    if ((y67Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        y67 itemData = childAt instanceof q77 ? ((q77) childAt).getItemData() : null;
                        View a = a(y67Var, childAt, viewGroup);
                        if (y67Var != itemData) {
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
        u67 u67Var2 = this.c;
        if (u67Var2 != null) {
            u67Var2.i();
            ArrayList arrayList2 = u67Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                z67 z67Var = ((y67) arrayList2.get(i3)).A;
            }
        }
        u67 u67Var3 = this.c;
        if (u67Var3 != null) {
            u67Var3.i();
            arrayList = u67Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((y67) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        c9 c9Var = this.r;
        if (z) {
            if (c9Var == null) {
                c9Var = new c9(this, this.a);
                this.r = c9Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) c9Var.getParent();
            if (viewGroup3 != this.n) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.r);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.n;
                c9 c9Var2 = this.r;
                actionMenuView.getClass();
                f9 i4 = ActionMenuView.i();
                i4.a = true;
                actionMenuView.addView(c9Var2, i4);
            }
        } else if (c9Var != null) {
            Object parent = c9Var.getParent();
            Object obj = this.n;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override // o77
    public final void k(Context context, u67 u67Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = u67Var;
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
                c9 c9Var = new c9(this, this.a);
                this.r = c9Var;
                if (this.w) {
                    c9Var.setImageDrawable(this.s);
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
        u67 u67Var;
        boolean z = false;
        if (this.x && !g() && (u67Var = this.c) != null && this.n != null && this.L == null) {
            u67Var.i();
            if (!u67Var.j.isEmpty()) {
                dw4 dw4Var = new dw4(this, new a9(this, this.b, this.c, this.r), z, (byte) 1);
                this.L = dw4Var;
                ((View) this.n).post(dw4Var);
                return true;
            }
        }
        return false;
    }
}
