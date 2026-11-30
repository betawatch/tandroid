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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hd1 extends t37 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public c47 N;
    public ViewTreeObserver O;
    public u37 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final up r = new up(this, 2);
    public final wc s = new wc(this, 5);
    public final kp9 w = new kp9((Object) this, (byte) 14);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public hd1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = zjc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // ana
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((gd1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // d47
    public final boolean b(qgb qgbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gd1 gd1Var = (gd1) obj;
            if (qgbVar == gd1Var.b) {
                gd1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!qgbVar.hasVisibleItems()) {
            return false;
        }
        l(qgbVar);
        c47 c47Var = this.N;
        if (c47Var != null) {
            c47Var.z0(qgbVar);
        }
        return true;
    }

    @Override // d47
    public final boolean c() {
        return false;
    }

    @Override // ana
    public final fs3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((gd1) b00.g(1, arrayList)).a.c;
    }

    @Override // ana
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            gd1[] gd1VarArr = (gd1[]) arrayList.toArray(new gd1[size]);
            for (int i = size - 1; i >= 0; i--) {
                gd1 gd1Var = gd1VarArr[i];
                if (gd1Var.a.P.isShowing()) {
                    gd1Var.a.dismiss();
                }
            }
        }
    }

    @Override // d47
    public final void f(j37 j37Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (j37Var == ((gd1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((gd1) arrayList.get(i2)).b.c(false);
            }
            gd1 gd1Var = (gd1) arrayList.remove(i);
            j37 j37Var2 = gd1Var.b;
            b47 b47Var = gd1Var.a;
            np npVar = b47Var.P;
            j37Var2.r(this);
            if (this.Q) {
                x37.b(npVar, null);
                npVar.setAnimationStyle(0);
            }
            b47Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((gd1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = zjc.a;
                this.G = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((gd1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            c47 c47Var = this.N;
            if (c47Var != null) {
                c47Var.f(j37Var, true);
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

    @Override // ana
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
            u((j37) obj);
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

    @Override // d47
    public final void h(c47 c47Var) {
        this.N = c47Var;
    }

    @Override // d47
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((gd1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((g37) adapter).notifyDataSetChanged();
        }
    }

    @Override // t37
    public final void l(j37 j37Var) {
        j37Var.b(this, this.b);
        if (a()) {
            u(j37Var);
        } else {
            this.h.add(j37Var);
        }
    }

    @Override // t37
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = zjc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // t37
    public final void o(boolean z) {
        this.L = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        gd1 gd1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                gd1Var = null;
                break;
            }
            gd1Var = (gd1) arrayList.get(i);
            if (!gd1Var.a.P.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (gd1Var != null) {
            gd1Var.b.c(false);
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

    @Override // t37
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = zjc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // t37
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // t37
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (u37) onDismissListener;
    }

    @Override // t37
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // t37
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
    public final void u(j37 j37Var) {
        boolean z;
        boolean z2;
        View view;
        gd1 gd1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        g37 g37Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        g37 g37Var2 = new g37(j37Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            g37Var2.c = true;
        } else if (a()) {
            int size = j37Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = j37Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            g37Var2.c = z;
        }
        int m = t37.m(g37Var2, context, this.c);
        b47 b47Var = new b47(context, null, this.d);
        b47Var.T = this.w;
        b47Var.G = this;
        np npVar = b47Var.P;
        npVar.setOnDismissListener(this);
        b47Var.F = this.E;
        b47Var.x = this.y;
        b47Var.O = true;
        npVar.setFocusable(true);
        npVar.setInputMethodMode(2);
        b47Var.n(g37Var2);
        b47Var.p(m);
        b47Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            gd1Var = (gd1) b00.g(1, arrayList);
            j37 j37Var2 = gd1Var.b;
            int size2 = j37Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = j37Var2.getItem(i6);
                if (menuItem.hasSubMenu() && j37Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                fs3 fs3Var = gd1Var.a.c;
                ListAdapter adapter = fs3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    g37Var = (g37) headerViewListAdapter.getWrappedAdapter();
                } else {
                    g37Var = (g37) adapter;
                    i4 = 0;
                }
                int count = g37Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == g37Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - fs3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= fs3Var.getChildCount()) ? null : fs3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            gd1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = b47.U;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(npVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                y37.a(npVar, z2);
            }
            x37.a(npVar, null);
            fs3 fs3Var2 = ((gd1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            fs3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (fs3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        b47Var.F = view;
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
                            b47Var.f = width;
                            b47Var.w = true;
                            b47Var.s = true;
                            b47Var.j(i2);
                        }
                        width = i3 - m;
                        b47Var.f = width;
                        b47Var.w = true;
                        b47Var.s = true;
                        b47Var.j(i2);
                    } else if (z3) {
                        width = i3 + m;
                        b47Var.f = width;
                        b47Var.w = true;
                        b47Var.s = true;
                        b47Var.j(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        b47Var.f = width;
                        b47Var.w = true;
                        b47Var.s = true;
                        b47Var.j(i2);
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
                b47Var.f = this.J;
            }
            if (this.I) {
                b47Var.j(this.K);
            }
            Rect rect2 = this.a;
            b47Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new gd1(b47Var, j37Var, this.G));
        b47Var.g();
        fs3 fs3Var3 = b47Var.c;
        fs3Var3.setOnKeyListener(this);
        if (gd1Var == null && this.M && j37Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, fs3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(j37Var.m);
            fs3Var3.addHeaderView(frameLayout, null, false);
            b47Var.g();
        }
    }
}
