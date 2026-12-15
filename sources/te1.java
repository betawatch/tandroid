// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class te1 extends r87 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public a97 N;
    public ViewTreeObserver O;
    public s87 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final uq r = new uq(this, 2);
    public final id s = new id(this, 5);
    public final vv9 w = new vv9((Object) this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public te1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = jrc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // vta
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((se1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // b97
    public final boolean b(unb unbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            se1 se1Var = (se1) obj;
            if (unbVar == se1Var.b) {
                se1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!unbVar.hasVisibleItems()) {
            return false;
        }
        l(unbVar);
        a97 a97Var = this.N;
        if (a97Var != null) {
            a97Var.I(unbVar);
        }
        return true;
    }

    @Override // b97
    public final boolean c() {
        return false;
    }

    @Override // vta
    public final su3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((se1) o40.h(1, arrayList)).a.c;
    }

    @Override // vta
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            se1[] se1VarArr = (se1[]) arrayList.toArray(new se1[size]);
            for (int i = size - 1; i >= 0; i--) {
                se1 se1Var = se1VarArr[i];
                if (se1Var.a.P.isShowing()) {
                    se1Var.a.dismiss();
                }
            }
        }
    }

    @Override // b97
    public final void e(h87 h87Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (h87Var == ((se1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((se1) arrayList.get(i2)).b.c(false);
            }
            se1 se1Var = (se1) arrayList.remove(i);
            h87 h87Var2 = se1Var.b;
            z87 z87Var = se1Var.a;
            nq nqVar = z87Var.P;
            h87Var2.r(this);
            if (this.Q) {
                v87.b(nqVar, null);
                nqVar.setAnimationStyle(0);
            }
            z87Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((se1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = jrc.a;
                this.G = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((se1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            a97 a97Var = this.N;
            if (a97Var != null) {
                a97Var.e(h87Var, true);
            }
            ViewTreeObserver viewTreeObserver = this.O;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.O.removeGlobalOnLayoutListener(this.r);
                }
                this.O = null;
            }
            this.F.removeOnAttachStateChangeListener(this.s);
            this.P.onDismiss();
        }
    }

    @Override // vta
    public final void f() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((h87) obj);
        }
        arrayList.clear();
        View view = this.E;
        this.F = view;
        if (view != null) {
            boolean z = this.O == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.O = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.r);
            }
            this.F.addOnAttachStateChangeListener(this.s);
        }
    }

    @Override // b97
    public final void h(a97 a97Var) {
        this.N = a97Var;
    }

    @Override // b97
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((se1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((e87) adapter).notifyDataSetChanged();
        }
    }

    @Override // r87
    public final void l(h87 h87Var) {
        h87Var.b(this, this.b);
        if (a()) {
            u(h87Var);
        } else {
            this.h.add(h87Var);
        }
    }

    @Override // r87
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = jrc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // r87
    public final void o(boolean z) {
        this.L = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        se1 se1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                se1Var = null;
                break;
            }
            se1Var = (se1) arrayList.get(i);
            if (!se1Var.a.P.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (se1Var != null) {
            se1Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // r87
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = jrc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // r87
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // r87
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (s87) onDismissListener;
    }

    @Override // r87
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // r87
    public final void t(int i) {
        this.I = true;
        this.K = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016a  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.LayoutInflater] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(h87 h87Var) {
        boolean z;
        boolean z2;
        View view;
        se1 se1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        e87 e87Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        e87 e87Var2 = new e87(h87Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            e87Var2.c = true;
        } else if (a()) {
            int size = h87Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = h87Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            e87Var2.c = z;
        }
        int m = r87.m(e87Var2, context, this.c);
        z87 z87Var = new z87(context, null, this.d);
        z87Var.T = this.w;
        z87Var.G = this;
        nq nqVar = z87Var.P;
        nqVar.setOnDismissListener(this);
        z87Var.F = this.E;
        z87Var.x = this.y;
        z87Var.O = true;
        nqVar.setFocusable(true);
        nqVar.setInputMethodMode(2);
        z87Var.o(e87Var2);
        z87Var.q(m);
        z87Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            se1Var = (se1) o40.h(1, arrayList);
            h87 h87Var2 = se1Var.b;
            int size2 = h87Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = h87Var2.getItem(i6);
                if (menuItem.hasSubMenu() && h87Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                su3 su3Var = se1Var.a.c;
                ListAdapter adapter = su3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    e87Var = (e87) headerViewListAdapter.getWrappedAdapter();
                } else {
                    e87Var = (e87) adapter;
                    i4 = 0;
                }
                int count = e87Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == e87Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - su3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= su3Var.getChildCount()) ? null : su3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            se1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = z87.U;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(nqVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                w87.a(nqVar, z2);
            }
            v87.a(nqVar, null);
            su3 su3Var2 = ((se1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            su3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (su3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        z87Var.F = view;
                        i2 = 0;
                        i3 = 0;
                    } else {
                        int[] iArr2 = new int[2];
                        this.E.getLocationOnScreen(iArr2);
                        int[] iArr3 = new int[2];
                        view.getLocationOnScreen(iArr3);
                        if ((this.y & 7) == 5) {
                            iArr2[0] = this.E.getWidth() + iArr2[0];
                            iArr3[0] = view.getWidth() + iArr3[0];
                        }
                        int i8 = iArr3[0] - iArr2[0];
                        i2 = iArr3[1] - iArr2[1];
                        i3 = i8;
                    }
                    if ((this.y & 5) == 5) {
                        if (z3) {
                            width = i3 + view.getWidth();
                            z87Var.f = width;
                            z87Var.w = true;
                            z87Var.s = true;
                            z87Var.k(i2);
                        }
                        width = i3 - m;
                        z87Var.f = width;
                        z87Var.w = true;
                        z87Var.s = true;
                        z87Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        z87Var.f = width;
                        z87Var.w = true;
                        z87Var.s = true;
                        z87Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        z87Var.f = width;
                        z87Var.w = true;
                        z87Var.s = true;
                        z87Var.k(i2);
                    }
                }
                i = 1;
                if (i != 1) {
                }
                this.G = i;
                if (Build.VERSION.SDK_INT < 26) {
                }
                if ((this.y & 5) == 5) {
                }
            } else {
                if (iArr[0] - m >= 0) {
                    i = 0;
                    if (i != 1) {
                    }
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                    }
                    if ((this.y & 5) == 5) {
                    }
                }
                i = 1;
                if (i != 1) {
                }
                this.G = i;
                if (Build.VERSION.SDK_INT < 26) {
                }
                if ((this.y & 5) == 5) {
                }
            }
        } else {
            if (this.H) {
                z87Var.f = this.J;
            }
            if (this.I) {
                z87Var.k(this.K);
            }
            Rect rect2 = this.a;
            z87Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new se1(z87Var, h87Var, this.G));
        z87Var.f();
        su3 su3Var3 = z87Var.c;
        su3Var3.setOnKeyListener(this);
        if (se1Var == null && this.M && h87Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, su3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(h87Var.m);
            su3Var3.addHeaderView(frameLayout, null, false);
            z87Var.f();
        }
    }
}
