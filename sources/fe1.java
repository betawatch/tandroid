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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fe1 extends m67 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public v67 N;
    public ViewTreeObserver O;
    public n67 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final gq r = new gq(this, 2);
    public final ed s = new ed(this, 5);
    public final ks9 w = new ks9((Object) this, (byte) 14);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public fe1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = jnc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // eqa
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((ee1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // w67
    public final boolean b(vjb vjbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ee1 ee1Var = (ee1) obj;
            if (vjbVar == ee1Var.b) {
                ee1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!vjbVar.hasVisibleItems()) {
            return false;
        }
        l(vjbVar);
        v67 v67Var = this.N;
        if (v67Var != null) {
            v67Var.C(vjbVar);
        }
        return true;
    }

    @Override // w67
    public final boolean c() {
        return false;
    }

    @Override // eqa
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            ee1[] ee1VarArr = (ee1[]) arrayList.toArray(new ee1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ee1 ee1Var = ee1VarArr[i];
                if (ee1Var.a.P.isShowing()) {
                    ee1Var.a.dismiss();
                }
            }
        }
    }

    @Override // eqa
    public final wt3 e() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ee1) z00.g(1, arrayList)).a.c;
    }

    @Override // w67
    public final void f(c67 c67Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (c67Var == ((ee1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((ee1) arrayList.get(i2)).b.c(false);
            }
            ee1 ee1Var = (ee1) arrayList.remove(i);
            c67 c67Var2 = ee1Var.b;
            u67 u67Var = ee1Var.a;
            zp zpVar = u67Var.P;
            c67Var2.r(this);
            if (this.Q) {
                q67.b(zpVar, null);
                zpVar.setAnimationStyle(0);
            }
            u67Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((ee1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = jnc.a;
                this.G = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((ee1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            v67 v67Var = this.N;
            if (v67Var != null) {
                v67Var.f(c67Var, true);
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

    @Override // w67
    public final void g(v67 v67Var) {
        this.N = v67Var;
    }

    @Override // eqa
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
            u((c67) obj);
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

    @Override // w67
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ee1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((z57) adapter).notifyDataSetChanged();
        }
    }

    @Override // m67
    public final void l(c67 c67Var) {
        c67Var.b(this, this.b);
        if (a()) {
            u(c67Var);
        } else {
            this.h.add(c67Var);
        }
    }

    @Override // m67
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = jnc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // m67
    public final void o(boolean z) {
        this.L = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ee1 ee1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ee1Var = null;
                break;
            }
            ee1Var = (ee1) arrayList.get(i);
            if (!ee1Var.a.P.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (ee1Var != null) {
            ee1Var.b.c(false);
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

    @Override // m67
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = jnc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // m67
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // m67
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (n67) onDismissListener;
    }

    @Override // m67
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // m67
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
    public final void u(c67 c67Var) {
        boolean z;
        boolean z2;
        View view;
        ee1 ee1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        z57 z57Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        z57 z57Var2 = new z57(c67Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            z57Var2.c = true;
        } else if (a()) {
            int size = c67Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = c67Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            z57Var2.c = z;
        }
        int m = m67.m(z57Var2, context, this.c);
        u67 u67Var = new u67(context, null, this.d);
        u67Var.T = this.w;
        u67Var.G = this;
        zp zpVar = u67Var.P;
        zpVar.setOnDismissListener(this);
        u67Var.F = this.E;
        u67Var.x = this.y;
        u67Var.O = true;
        zpVar.setFocusable(true);
        zpVar.setInputMethodMode(2);
        u67Var.p(z57Var2);
        u67Var.r(m);
        u67Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            ee1Var = (ee1) z00.g(1, arrayList);
            c67 c67Var2 = ee1Var.b;
            int size2 = c67Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = c67Var2.getItem(i6);
                if (menuItem.hasSubMenu() && c67Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                wt3 wt3Var = ee1Var.a.c;
                ListAdapter adapter = wt3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    z57Var = (z57) headerViewListAdapter.getWrappedAdapter();
                } else {
                    z57Var = (z57) adapter;
                    i4 = 0;
                }
                int count = z57Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == z57Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - wt3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= wt3Var.getChildCount()) ? null : wt3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            ee1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = u67.U;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(zpVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                r67.a(zpVar, z2);
            }
            q67.a(zpVar, null);
            wt3 wt3Var2 = ((ee1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            wt3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (wt3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        u67Var.F = view;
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
                            u67Var.f = width;
                            u67Var.w = true;
                            u67Var.s = true;
                            u67Var.k(i2);
                        }
                        width = i3 - m;
                        u67Var.f = width;
                        u67Var.w = true;
                        u67Var.s = true;
                        u67Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        u67Var.f = width;
                        u67Var.w = true;
                        u67Var.s = true;
                        u67Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        u67Var.f = width;
                        u67Var.w = true;
                        u67Var.s = true;
                        u67Var.k(i2);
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
                u67Var.f = this.J;
            }
            if (this.I) {
                u67Var.k(this.K);
            }
            Rect rect2 = this.a;
            u67Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new ee1(u67Var, c67Var, this.G));
        u67Var.h();
        wt3 wt3Var3 = u67Var.c;
        wt3Var3.setOnKeyListener(this);
        if (ee1Var == null && this.M && c67Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, wt3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c67Var.m);
            wt3Var3.addHeaderView(frameLayout, null, false);
            u67Var.h();
        }
    }
}
