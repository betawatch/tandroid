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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d9 implements s87 {
    public int E;
    public int F;
    public int G;
    public boolean H;
    public a9 J;
    public a9 K;
    public iw4 L;
    public b9 M;
    public final Context a;
    public Context b;
    public y77 c;
    public final LayoutInflater d;
    public r87 e;
    public v87 n;
    public c9 r;
    public Drawable s;
    public boolean w;
    public boolean x;
    public boolean y;
    public final int f = R.layout.abc_action_menu_layout;
    public final int h = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray I = new SparseBooleanArray();
    public final xu9 N = new xu9((Object) this, (byte) 3);

    public d9(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [u87] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View a(c87 c87Var, View view, ViewGroup viewGroup) {
        View actionView = c87Var.getActionView();
        if (actionView == null || c87Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof u87 ? (u87) view : (u87) this.d.inflate(this.h, viewGroup, false);
            actionMenuItemView.a(c87Var);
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
        actionView.setVisibility(c87Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof f9)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s87
    public final boolean b(nmb nmbVar) {
        boolean z;
        if (nmbVar.hasVisibleItems()) {
            nmb nmbVar2 = nmbVar;
            while (true) {
                y77 y77Var = nmbVar2.z;
                if (y77Var == this.c) {
                    break;
                }
                nmbVar2 = (nmb) y77Var;
            }
            c87 c87Var = nmbVar2.A;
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
                    if ((childAt instanceof u87) && ((u87) childAt).getItemData() == c87Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int size = nmbVar.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = nmbVar.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                a9 a9Var = new a9(this, this.b, nmbVar, view);
                this.K = a9Var;
                a9Var.g = z;
                i87 i87Var = a9Var.i;
                if (i87Var != null) {
                    i87Var.o(z);
                }
                a9 a9Var2 = this.K;
                if (!a9Var2.b()) {
                    if (a9Var2.e == null) {
                        bqb.d("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    a9Var2.d(0, 0, false, false);
                }
                r87 r87Var = this.e;
                if (r87Var != null) {
                    r87Var.I0(nmbVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // s87
    public final boolean c() {
        ArrayList arrayList;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        y77 y77Var = this.c;
        View view = null;
        if (y77Var != null) {
            arrayList = y77Var.l();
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
            c87 c87Var = (c87) arrayList.get(i5);
            int i8 = c87Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z4 = true;
            }
            if (this.H && c87Var.C) {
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
            c87 c87Var2 = (c87) arrayList.get(i10);
            int i12 = c87Var2.y;
            boolean z5 = (i12 & 2) == i2 ? z : false;
            int i13 = c87Var2.b;
            if (z5) {
                View a = a(c87Var2, view, viewGroup);
                a.measure(0, 0);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                c87Var2.f(z);
                z2 = z;
            } else if ((i12 & 1) == z) {
                boolean z6 = sparseBooleanArray.get(i13);
                boolean z7 = ((i9 > 0 || z6) && i4 > 0) ? z : false;
                if (z7) {
                    View a2 = a(c87Var2, view, viewGroup);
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
                        c87 c87Var3 = (c87) arrayList.get(i14);
                        if (c87Var3.b == i13) {
                            z3 = z;
                            if ((c87Var3.x & 32) == 32) {
                                i9++;
                            }
                            c87Var3.f(false);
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
                c87Var2.f(z7);
            } else {
                z2 = z;
                c87Var2.f(false);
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
        iw4 iw4Var = this.L;
        if (iw4Var != null && (obj = this.n) != null) {
            ((View) obj).removeCallbacks(iw4Var);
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

    @Override // s87
    public final void e(y77 y77Var, boolean z) {
        d();
        a9 a9Var = this.K;
        if (a9Var != null && a9Var.b()) {
            a9Var.i.dismiss();
        }
        r87 r87Var = this.e;
        if (r87Var != null) {
            r87Var.e(y77Var, z);
        }
    }

    @Override // s87
    public final boolean f(c87 c87Var) {
        return false;
    }

    public final boolean g() {
        a9 a9Var = this.J;
        return a9Var != null && a9Var.b();
    }

    @Override // s87
    public final void h(r87 r87Var) {
        throw null;
    }

    @Override // s87
    public final boolean i(c87 c87Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s87
    public final void j() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.n;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            y77 y77Var = this.c;
            if (y77Var != null) {
                y77Var.i();
                ArrayList l = this.c.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    c87 c87Var = (c87) l.get(i2);
                    if ((c87Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        c87 itemData = childAt instanceof u87 ? ((u87) childAt).getItemData() : null;
                        View a = a(c87Var, childAt, viewGroup);
                        if (c87Var != itemData) {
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
        y77 y77Var2 = this.c;
        if (y77Var2 != null) {
            y77Var2.i();
            ArrayList arrayList2 = y77Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                d87 d87Var = ((c87) arrayList2.get(i3)).A;
            }
        }
        y77 y77Var3 = this.c;
        if (y77Var3 != null) {
            y77Var3.i();
            arrayList = y77Var3.j;
        }
        if (this.x && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((c87) arrayList.get(0)).C;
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

    @Override // s87
    public final void k(Context context, y77 y77Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = y77Var;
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
        y77 y77Var;
        boolean z = false;
        if (this.x && !g() && (y77Var = this.c) != null && this.n != null && this.L == null) {
            y77Var.i();
            if (!y77Var.j.isEmpty()) {
                iw4 iw4Var = new iw4(this, new a9(this, this.b, this.c, this.r), z, (byte) 1);
                this.L = iw4Var;
                ((View) this.n).post(iw4Var);
                return true;
            }
        }
        return false;
    }
}
