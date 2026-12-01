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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class td1 extends u57 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public d67 N;
    public ViewTreeObserver O;
    public v57 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final tp r = new tp(this, 2);
    public final wc s = new wc(this, 5);
    public final tr9 w = new tr9((Object) this, (byte) 14);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public td1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = lmc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // opa
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((sd1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // e67
    public final boolean b(cjb cjbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sd1 sd1Var = (sd1) obj;
            if (cjbVar == sd1Var.b) {
                sd1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!cjbVar.hasVisibleItems()) {
            return false;
        }
        l(cjbVar);
        d67 d67Var = this.N;
        if (d67Var != null) {
            d67Var.L(cjbVar);
        }
        return true;
    }

    @Override // e67
    public final boolean c() {
        return false;
    }

    @Override // opa
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            sd1[] sd1VarArr = (sd1[]) arrayList.toArray(new sd1[size]);
            for (int i = size - 1; i >= 0; i--) {
                sd1 sd1Var = sd1VarArr[i];
                if (sd1Var.a.P.isShowing()) {
                    sd1Var.a.dismiss();
                }
            }
        }
    }

    @Override // opa
    public final dt3 e() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((sd1) m00.g(1, arrayList)).a.c;
    }

    @Override // e67
    public final void f(k57 k57Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (k57Var == ((sd1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((sd1) arrayList.get(i2)).b.c(false);
            }
            sd1 sd1Var = (sd1) arrayList.remove(i);
            k57 k57Var2 = sd1Var.b;
            c67 c67Var = sd1Var.a;
            mp mpVar = c67Var.P;
            k57Var2.r(this);
            if (this.Q) {
                y57.b(mpVar, null);
                mpVar.setAnimationStyle(0);
            }
            c67Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((sd1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = lmc.a;
                this.G = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((sd1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            d67 d67Var = this.N;
            if (d67Var != null) {
                d67Var.f(k57Var, true);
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

    @Override // e67
    public final void g(d67 d67Var) {
        this.N = d67Var;
    }

    @Override // opa
    public final void h() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((k57) obj);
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

    @Override // e67
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((sd1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((h57) adapter).notifyDataSetChanged();
        }
    }

    @Override // u57
    public final void l(k57 k57Var) {
        k57Var.b(this, this.b);
        if (a()) {
            u(k57Var);
        } else {
            this.h.add(k57Var);
        }
    }

    @Override // u57
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = lmc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // u57
    public final void o(boolean z) {
        this.L = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        sd1 sd1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                sd1Var = null;
                break;
            }
            sd1Var = (sd1) arrayList.get(i);
            if (!sd1Var.a.P.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (sd1Var != null) {
            sd1Var.b.c(false);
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

    @Override // u57
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = lmc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // u57
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // u57
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (v57) onDismissListener;
    }

    @Override // u57
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // u57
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
    public final void u(k57 k57Var) {
        boolean z;
        boolean z2;
        View view;
        sd1 sd1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        h57 h57Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        h57 h57Var2 = new h57(k57Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            h57Var2.c = true;
        } else if (a()) {
            int size = k57Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = k57Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            h57Var2.c = z;
        }
        int m = u57.m(h57Var2, context, this.c);
        c67 c67Var = new c67(context, null, this.d);
        c67Var.T = this.w;
        c67Var.G = this;
        mp mpVar = c67Var.P;
        mpVar.setOnDismissListener(this);
        c67Var.F = this.E;
        c67Var.x = this.y;
        c67Var.O = true;
        mpVar.setFocusable(true);
        mpVar.setInputMethodMode(2);
        c67Var.p(h57Var2);
        c67Var.r(m);
        c67Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            sd1Var = (sd1) m00.g(1, arrayList);
            k57 k57Var2 = sd1Var.b;
            int size2 = k57Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = k57Var2.getItem(i6);
                if (menuItem.hasSubMenu() && k57Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                dt3 dt3Var = sd1Var.a.c;
                ListAdapter adapter = dt3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    h57Var = (h57) headerViewListAdapter.getWrappedAdapter();
                } else {
                    h57Var = (h57) adapter;
                    i4 = 0;
                }
                int count = h57Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == h57Var.getItem(i7)) {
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
            sd1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = c67.U;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(mpVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                z57.a(mpVar, z2);
            }
            y57.a(mpVar, null);
            dt3 dt3Var2 = ((sd1) arrayList.get(arrayList.size() - 1)).a.c;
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
                        c67Var.F = view;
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
                            c67Var.f = width;
                            c67Var.w = true;
                            c67Var.s = true;
                            c67Var.k(i2);
                        }
                        width = i3 - m;
                        c67Var.f = width;
                        c67Var.w = true;
                        c67Var.s = true;
                        c67Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        c67Var.f = width;
                        c67Var.w = true;
                        c67Var.s = true;
                        c67Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        c67Var.f = width;
                        c67Var.w = true;
                        c67Var.s = true;
                        c67Var.k(i2);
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
                c67Var.f = this.J;
            }
            if (this.I) {
                c67Var.k(this.K);
            }
            Rect rect2 = this.a;
            c67Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new sd1(c67Var, k57Var, this.G));
        c67Var.h();
        dt3 dt3Var3 = c67Var.c;
        dt3Var3.setOnKeyListener(this);
        if (sd1Var == null && this.M && k57Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, dt3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(k57Var.m);
            dt3Var3.addHeaderView(frameLayout, null, false);
            c67Var.h();
        }
    }
}
