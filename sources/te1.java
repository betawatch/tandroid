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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class te1 extends x87 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public g97 N;
    public ViewTreeObserver O;
    public y87 P;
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
    public final bw9 w = new bw9((Object) this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public te1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = vrc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // bua
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((se1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // h97
    public final boolean b(gob gobVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            se1 se1Var = (se1) obj;
            if (gobVar == se1Var.b) {
                se1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!gobVar.hasVisibleItems()) {
            return false;
        }
        l(gobVar);
        g97 g97Var = this.N;
        if (g97Var != null) {
            g97Var.I(gobVar);
        }
        return true;
    }

    @Override // h97
    public final boolean c() {
        return false;
    }

    @Override // bua
    public final vu3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((se1) o40.h(1, arrayList)).a.c;
    }

    @Override // bua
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

    @Override // h97
    public final void e(n87 n87Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (n87Var == ((se1) arrayList.get(i)).b) {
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
            n87 n87Var2 = se1Var.b;
            f97 f97Var = se1Var.a;
            nq nqVar = f97Var.P;
            n87Var2.r(this);
            if (this.Q) {
                b97.b(nqVar, null);
                nqVar.setAnimationStyle(0);
            }
            f97Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((se1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = vrc.a;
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
            g97 g97Var = this.N;
            if (g97Var != null) {
                g97Var.e(n87Var, true);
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

    @Override // bua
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
            u((n87) obj);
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

    @Override // h97
    public final void h(g97 g97Var) {
        this.N = g97Var;
    }

    @Override // h97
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
            ((k87) adapter).notifyDataSetChanged();
        }
    }

    @Override // x87
    public final void l(n87 n87Var) {
        n87Var.b(this, this.b);
        if (a()) {
            u(n87Var);
        } else {
            this.h.add(n87Var);
        }
    }

    @Override // x87
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = vrc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // x87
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

    @Override // x87
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = vrc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // x87
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // x87
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (y87) onDismissListener;
    }

    @Override // x87
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // x87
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
    public final void u(n87 n87Var) {
        boolean z;
        boolean z2;
        View view;
        se1 se1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        k87 k87Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        k87 k87Var2 = new k87(n87Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            k87Var2.c = true;
        } else if (a()) {
            int size = n87Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = n87Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            k87Var2.c = z;
        }
        int m = x87.m(k87Var2, context, this.c);
        f97 f97Var = new f97(context, null, this.d);
        f97Var.T = this.w;
        f97Var.G = this;
        nq nqVar = f97Var.P;
        nqVar.setOnDismissListener(this);
        f97Var.F = this.E;
        f97Var.x = this.y;
        f97Var.O = true;
        nqVar.setFocusable(true);
        nqVar.setInputMethodMode(2);
        f97Var.o(k87Var2);
        f97Var.q(m);
        f97Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            se1Var = (se1) o40.h(1, arrayList);
            n87 n87Var2 = se1Var.b;
            int size2 = n87Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = n87Var2.getItem(i6);
                if (menuItem.hasSubMenu() && n87Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                vu3 vu3Var = se1Var.a.c;
                ListAdapter adapter = vu3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    k87Var = (k87) headerViewListAdapter.getWrappedAdapter();
                } else {
                    k87Var = (k87) adapter;
                    i4 = 0;
                }
                int count = k87Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == k87Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - vu3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= vu3Var.getChildCount()) ? null : vu3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            se1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = f97.U;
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
                c97.a(nqVar, z2);
            }
            b97.a(nqVar, null);
            vu3 vu3Var2 = ((se1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            vu3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (vu3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        f97Var.F = view;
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
                            f97Var.f = width;
                            f97Var.w = true;
                            f97Var.s = true;
                            f97Var.k(i2);
                        }
                        width = i3 - m;
                        f97Var.f = width;
                        f97Var.w = true;
                        f97Var.s = true;
                        f97Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        f97Var.f = width;
                        f97Var.w = true;
                        f97Var.s = true;
                        f97Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        f97Var.f = width;
                        f97Var.w = true;
                        f97Var.s = true;
                        f97Var.k(i2);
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
                f97Var.f = this.J;
            }
            if (this.I) {
                f97Var.k(this.K);
            }
            Rect rect2 = this.a;
            f97Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new se1(f97Var, n87Var, this.G));
        f97Var.f();
        vu3 vu3Var3 = f97Var.c;
        vu3Var3.setOnKeyListener(this);
        if (se1Var == null && this.M && n87Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, vu3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(n87Var.m);
            vu3Var3.addHeaderView(frameLayout, null, false);
            f97Var.f();
        }
    }
}
