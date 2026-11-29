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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ge1 extends n47 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public w47 N;
    public ViewTreeObserver O;
    public o47 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final uq r = new uq(this, 2);
    public final xd s = new xd(this, 5);
    public final tp9 w = new tp9((Object) this, (byte) 15);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public ge1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = lkc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // jna
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((fe1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // x47
    public final boolean b(ahb ahbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fe1 fe1Var = (fe1) obj;
            if (ahbVar == fe1Var.b) {
                fe1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!ahbVar.hasVisibleItems()) {
            return false;
        }
        l(ahbVar);
        w47 w47Var = this.N;
        if (w47Var != null) {
            w47Var.x0(ahbVar);
        }
        return true;
    }

    @Override // x47
    public final boolean c() {
        return false;
    }

    @Override // jna
    public final dt3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((fe1) b10.g(1, arrayList)).a.c;
    }

    @Override // jna
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            fe1[] fe1VarArr = (fe1[]) arrayList.toArray(new fe1[size]);
            for (int i = size - 1; i >= 0; i--) {
                fe1 fe1Var = fe1VarArr[i];
                if (fe1Var.a.P.isShowing()) {
                    fe1Var.a.dismiss();
                }
            }
        }
    }

    @Override // x47
    public final void f(d47 d47Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (d47Var == ((fe1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((fe1) arrayList.get(i2)).b.c(false);
            }
            fe1 fe1Var = (fe1) arrayList.remove(i);
            d47 d47Var2 = fe1Var.b;
            v47 v47Var = fe1Var.a;
            nq nqVar = v47Var.P;
            d47Var2.r(this);
            if (this.Q) {
                r47.b(nqVar, null);
                nqVar.setAnimationStyle(0);
            }
            v47Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((fe1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = lkc.a;
                this.G = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((fe1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            w47 w47Var = this.N;
            if (w47Var != null) {
                w47Var.f(d47Var, true);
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

    @Override // jna
    public final void g() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((d47) obj);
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

    @Override // x47
    public final void h(w47 w47Var) {
        this.N = w47Var;
    }

    @Override // x47
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((fe1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((a47) adapter).notifyDataSetChanged();
        }
    }

    @Override // n47
    public final void l(d47 d47Var) {
        d47Var.b(this, this.b);
        if (a()) {
            u(d47Var);
        } else {
            this.h.add(d47Var);
        }
    }

    @Override // n47
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = lkc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // n47
    public final void o(boolean z) {
        this.L = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        fe1 fe1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                fe1Var = null;
                break;
            }
            fe1Var = (fe1) arrayList.get(i);
            if (!fe1Var.a.P.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (fe1Var != null) {
            fe1Var.b.c(false);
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

    @Override // n47
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = lkc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // n47
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // n47
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (o47) onDismissListener;
    }

    @Override // n47
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // n47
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
    public final void u(d47 d47Var) {
        boolean z;
        boolean z2;
        View view;
        fe1 fe1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        a47 a47Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        a47 a47Var2 = new a47(d47Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            a47Var2.c = true;
        } else if (a()) {
            int size = d47Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = d47Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            a47Var2.c = z;
        }
        int m = n47.m(a47Var2, context, this.c);
        v47 v47Var = new v47(context, null, this.d);
        v47Var.T = this.w;
        v47Var.G = this;
        nq nqVar = v47Var.P;
        nqVar.setOnDismissListener(this);
        v47Var.F = this.E;
        v47Var.x = this.y;
        v47Var.O = true;
        nqVar.setFocusable(true);
        nqVar.setInputMethodMode(2);
        v47Var.n(a47Var2);
        v47Var.p(m);
        v47Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            fe1Var = (fe1) b10.g(1, arrayList);
            d47 d47Var2 = fe1Var.b;
            int size2 = d47Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = d47Var2.getItem(i6);
                if (menuItem.hasSubMenu() && d47Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                dt3 dt3Var = fe1Var.a.c;
                ListAdapter adapter = dt3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    a47Var = (a47) headerViewListAdapter.getWrappedAdapter();
                } else {
                    a47Var = (a47) adapter;
                    i4 = 0;
                }
                int count = a47Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == a47Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - dt3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= dt3Var.getChildCount()) ? null : dt3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            fe1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = v47.U;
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
                s47.a(nqVar, z2);
            }
            r47.a(nqVar, null);
            dt3 dt3Var2 = ((fe1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            dt3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (dt3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        v47Var.F = view;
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
                            v47Var.f = width;
                            v47Var.w = true;
                            v47Var.s = true;
                            v47Var.j(i2);
                        }
                        width = i3 - m;
                        v47Var.f = width;
                        v47Var.w = true;
                        v47Var.s = true;
                        v47Var.j(i2);
                    } else if (z3) {
                        width = i3 + m;
                        v47Var.f = width;
                        v47Var.w = true;
                        v47Var.s = true;
                        v47Var.j(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        v47Var.f = width;
                        v47Var.w = true;
                        v47Var.s = true;
                        v47Var.j(i2);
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
                v47Var.f = this.J;
            }
            if (this.I) {
                v47Var.j(this.K);
            }
            Rect rect2 = this.a;
            v47Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new fe1(v47Var, d47Var, this.G));
        v47Var.g();
        dt3 dt3Var3 = v47Var.c;
        dt3Var3.setOnKeyListener(this);
        if (fe1Var == null && this.M && d47Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, dt3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(d47Var.m);
            dt3Var3.addHeaderView(frameLayout, null, false);
            v47Var.g();
        }
    }
}
