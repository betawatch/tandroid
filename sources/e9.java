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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class e9 implements z37 {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public b9 M;
    public b9 N;
    public qt4 O;
    public c9 P;
    public final Context a;
    public Context b;
    public f37 c;
    public final LayoutInflater d;
    public y37 e;
    public c47 n;
    public d9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = R.layout.abc_action_menu_layout;
    public final int h = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray L = new SparseBooleanArray();
    public final mm9 Q = new mm9((Object) this, (byte) 3);

    public e9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [b47] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View a(j37 j37Var, View view, ViewGroup viewGroup) {
        View actionView = j37Var.getActionView();
        if (actionView == null || j37Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof b47 ? (b47) view : (b47) this.d.inflate(this.h, viewGroup, false);
            actionMenuItemView.a(j37Var);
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
        actionView.setVisibility(j37Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof g9)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override // z37
    public final void b(f37 f37Var, boolean z) {
        e();
        b9 b9Var = this.N;
        if (b9Var != null && b9Var.b()) {
            b9Var.i.dismiss();
        }
        y37 y37Var = this.e;
        if (y37Var != null) {
            y37Var.b(f37Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z37
    public final boolean c(ubb ubbVar) {
        boolean z;
        if (ubbVar.hasVisibleItems()) {
            ubb ubbVar2 = ubbVar;
            while (true) {
                f37 f37Var = ubbVar2.z;
                if (f37Var == this.c) {
                    break;
                }
                ubbVar2 = (ubb) f37Var;
            }
            j37 j37Var = ubbVar2.A;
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
                    if ((childAt instanceof b47) && ((b47) childAt).getItemData() == j37Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = ubbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = ubbVar.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                b9 b9Var = new b9(this, this.b, ubbVar, view);
                this.N = b9Var;
                b9Var.g = z;
                p37 p37Var = b9Var.i;
                if (p37Var != null) {
                    p37Var.o(z);
                }
                b9 b9Var2 = this.N;
                if (!b9Var2.b()) {
                    if (b9Var2.e == null) {
                        fce.b("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    b9Var2.d(0, 0, false, false);
                }
                y37 y37Var = this.e;
                if (y37Var != null) {
                    y37Var.o1(ubbVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // z37
    public final boolean d() {
        ArrayList arrayList;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        f37 f37Var = this.c;
        View view = null;
        if (f37Var != null) {
            arrayList = f37Var.l();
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
            j37 j37Var = (j37) arrayList.get(i5);
            int i8 = j37Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z4 = true;
            }
            if (this.K && j37Var.C) {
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
            j37 j37Var2 = (j37) arrayList.get(i10);
            int i12 = j37Var2.y;
            boolean z5 = (i12 & 2) == i2 ? z : false;
            int i13 = j37Var2.b;
            if (z5) {
                View a = a(j37Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                j37Var2.f(z);
                z2 = z;
            } else if ((i12 & 1) == z) {
                boolean z6 = sparseBooleanArray.get(i13);
                boolean z7 = ((i9 > 0 || z6) && i4 > 0) ? z : false;
                if (z7) {
                    View a2 = a(j37Var2, view, viewGroup);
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
                        j37 j37Var3 = (j37) arrayList.get(i14);
                        if (j37Var3.b == i13) {
                            z3 = z;
                            if ((j37Var3.x & 32) == 32) {
                                i9++;
                            }
                            j37Var3.f(false);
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
                j37Var2.f(z7);
            } else {
                z2 = z;
                j37Var2.f(false);
            }
            i10++;
            z = z2;
            view = null;
            i2 = 2;
        }
        return z;
    }

    public final boolean e() {
        Object obj;
        qt4 qt4Var = this.O;
        if (qt4Var != null && (obj = this.n) != null) {
            ((View) obj).removeCallbacks(qt4Var);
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

    @Override // z37
    public final boolean f(j37 j37Var) {
        return false;
    }

    @Override // z37
    public final void g(y37 y37Var) {
        throw null;
    }

    @Override // z37
    public final boolean h(j37 j37Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z37
    public final void i() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            f37 f37Var = this.c;
            if (f37Var != null) {
                f37Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    j37 j37Var = (j37) l.get(i2);
                    if ((j37Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        j37 itemData = childAt instanceof b47 ? ((b47) childAt).getItemData() : null;
                        View a = a(j37Var, childAt, viewGroup);
                        if (j37Var != itemData) {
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
        f37 f37Var2 = this.c;
        if (f37Var2 != null) {
            f37Var2.i();
            ArrayList arrayList2 = f37Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                k37 k37Var = ((j37) arrayList2.get(i3)).A;
            }
        }
        f37 f37Var3 = this.c;
        if (f37Var3 != null) {
            f37Var3.i();
            arrayList = f37Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((j37) arrayList.get(0)).C;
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

    public final boolean j() {
        b9 b9Var = this.M;
        return b9Var != null && b9Var.b();
    }

    @Override // z37
    public final void k(Context context, f37 f37Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = f37Var;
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
        f37 f37Var;
        boolean z = false;
        if (this.x && !j() && (f37Var = this.c) != null && this.n != null && this.O == null) {
            f37Var.i();
            if (!f37Var.j.isEmpty()) {
                qt4 qt4Var = new qt4((Object) this, (Object) new b9(this, this.b, this.c, this.r), z, (byte) 1);
                this.O = qt4Var;
                ((View) this.n).post(qt4Var);
                return true;
            }
        }
        return false;
    }
}
