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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e9 implements kg7 {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public b9 M;
    public b9 N;
    public f25 O;
    public c9 P;
    public final Context a;
    public Context b;
    public qf7 c;
    public final LayoutInflater d;
    public jg7 e;
    public ng7 n;
    public d9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = R.layout.abc_action_menu_layout;
    public final int h = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray L = new SparseBooleanArray();
    public final n4a Q = new n4a((Object) this, (byte) 3);

    public e9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [mg7] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View a(uf7 uf7Var, View view, ViewGroup viewGroup) {
        View actionView = uf7Var.getActionView();
        if (actionView == null || uf7Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof mg7 ? (mg7) view : (mg7) this.d.inflate(this.h, viewGroup, false);
            actionMenuItemView.a(uf7Var);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.n);
            c9 c9Var = this.P;
            if (c9Var == null) {
                c9Var = new c9(this);
                this.P = c9Var;
            }
            actionMenuItemView2.setPopupCallback(c9Var);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(uf7Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof g9)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kg7
    public final boolean b(hyb hybVar) {
        boolean z;
        if (hybVar.hasVisibleItems()) {
            hyb hybVar2 = hybVar;
            while (true) {
                qf7 qf7Var = hybVar2.z;
                if (qf7Var == this.c) {
                    break;
                }
                hybVar2 = (hyb) qf7Var;
            }
            uf7 uf7Var = hybVar2.A;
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
                    if ((childAt instanceof mg7) && ((mg7) childAt).getItemData() == uf7Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = hybVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = hybVar.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                b9 b9Var = new b9(this, this.b, hybVar, view);
                this.N = b9Var;
                b9Var.g = z;
                ag7 ag7Var = b9Var.i;
                if (ag7Var != null) {
                    ag7Var.o(z);
                }
                b9 b9Var2 = this.N;
                if (!b9Var2.b()) {
                    if (b9Var2.e == null) {
                        w5c.h("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    b9Var2.d(0, 0, false, false);
                }
                jg7 jg7Var = this.e;
                if (jg7Var != null) {
                    jg7Var.P(hybVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // kg7
    public final boolean c() {
        ArrayList arrayList;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        qf7 qf7Var = this.c;
        View view = null;
        if (qf7Var != null) {
            arrayList = qf7Var.l();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i3 = this.J;
        int i4 = this.I;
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
            uf7 uf7Var = (uf7) arrayList.get(i5);
            int i8 = uf7Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z4 = true;
            }
            if (this.K && uf7Var.C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.x && (z4 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = this.L;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            uf7 uf7Var2 = (uf7) arrayList.get(i10);
            int i12 = uf7Var2.y;
            boolean z5 = (i12 & 2) == i2 ? z : false;
            int i13 = uf7Var2.b;
            if (z5) {
                View a = a(uf7Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                uf7Var2.f(z);
                z2 = z;
            } else if ((i12 & 1) == z) {
                boolean z6 = sparseBooleanArray.get(i13);
                boolean z7 = ((i9 > 0 || z6) && i4 > 0) ? z : false;
                if (z7) {
                    View a2 = a(uf7Var2, view, viewGroup);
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
                        uf7 uf7Var3 = (uf7) arrayList.get(i14);
                        if (uf7Var3.b == i13) {
                            z3 = z;
                            if ((uf7Var3.x & 32) == 32) {
                                i9++;
                            }
                            uf7Var3.f(false);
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
                uf7Var2.f(z7);
            } else {
                z2 = z;
                uf7Var2.f(false);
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
        f25 f25Var = this.O;
        if (f25Var != null && (obj = this.n) != null) {
            ((View) obj).removeCallbacks(f25Var);
            this.O = null;
            return true;
        }
        b9 b9Var = this.M;
        if (b9Var == null) {
            return false;
        }
        if (b9Var.b()) {
            b9Var.i.dismiss();
        }
        return true;
    }

    @Override // kg7
    public final boolean e(uf7 uf7Var) {
        return false;
    }

    @Override // kg7
    public final void f(qf7 qf7Var, boolean z) {
        d();
        b9 b9Var = this.N;
        if (b9Var != null && b9Var.b()) {
            b9Var.i.dismiss();
        }
        jg7 jg7Var = this.e;
        if (jg7Var != null) {
            jg7Var.f(qf7Var, z);
        }
    }

    public final boolean g() {
        b9 b9Var = this.M;
        return b9Var != null && b9Var.b();
    }

    @Override // kg7
    public final void h(jg7 jg7Var) {
        throw null;
    }

    @Override // kg7
    public final boolean i(uf7 uf7Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kg7
    public final void j() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            qf7 qf7Var = this.c;
            if (qf7Var != null) {
                qf7Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    uf7 uf7Var = (uf7) l.get(i2);
                    if ((uf7Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        uf7 itemData = childAt instanceof mg7 ? ((mg7) childAt).getItemData() : null;
                        View a = a(uf7Var, childAt, viewGroup);
                        if (uf7Var != itemData) {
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
        qf7 qf7Var2 = this.c;
        if (qf7Var2 != null) {
            qf7Var2.i();
            ArrayList arrayList2 = qf7Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                vf7 vf7Var = ((uf7) arrayList2.get(i3)).A;
            }
        }
        qf7 qf7Var3 = this.c;
        if (qf7Var3 != null) {
            qf7Var3.i();
            arrayList = qf7Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((uf7) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        d9 d9Var = this.r;
        if (z) {
            if (d9Var == null) {
                d9Var = new d9(this, this.a);
                this.r = d9Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) d9Var.getParent();
            if (viewGroup3 != this.n) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.r);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.n;
                d9 d9Var2 = this.r;
                actionMenuView.getClass();
                g9 i4 = ActionMenuView.i();
                i4.a = true;
                actionMenuView.addView(d9Var2, i4);
            }
        } else if (d9Var != null) {
            Object parent = d9Var.getParent();
            Object obj = this.n;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.r);
            }
        }
        ((ActionMenuView) this.n).setOverflowReserved(this.x);
    }

    @Override // kg7
    public final void k(Context context, qf7 qf7Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = qf7Var;
        Resources resources = context.getResources();
        if (!this.y) {
            this.x = true;
        }
        int i = 2;
        this.H = context.getResources().getDisplayMetrics().widthPixels / 2;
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
        this.J = i;
        int i4 = this.H;
        if (this.x) {
            if (this.r == null) {
                d9 d9Var = new d9(this, this.a);
                this.r = d9Var;
                if (this.w) {
                    d9Var.setImageDrawable(this.s);
                    this.s = null;
                    this.w = false;
                }
                this.r.measure(0, 0);
            }
            i4 -= this.r.getMeasuredWidth();
        } else {
            this.r = null;
        }
        this.I = i4;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        qf7 qf7Var;
        boolean z = false;
        if (this.x && !g() && (qf7Var = this.c) != null && this.n != null && this.O == null) {
            qf7Var.i();
            if (!qf7Var.j.isEmpty()) {
                f25 f25Var = new f25((Object) this, (Object) new b9(this, this.b, this.c, this.r), z, (byte) 1);
                this.O = f25Var;
                ((View) this.n).post(f25Var);
                return true;
            }
        }
        return false;
    }
}
