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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pe1 extends w77 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public f87 N;
    public ViewTreeObserver O;
    public x77 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final tq r = new tq(this, 2);
    public final hd s = new hd(this, 5);
    public final ou9 w = new ou9((Object) this, (byte) 17);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public pe1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = qpc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // msa
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((oe1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // g87
    public final boolean b(imb imbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oe1 oe1Var = (oe1) obj;
            if (imbVar == oe1Var.b) {
                oe1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!imbVar.hasVisibleItems()) {
            return false;
        }
        l(imbVar);
        f87 f87Var = this.N;
        if (f87Var != null) {
            f87Var.K(imbVar);
        }
        return true;
    }

    @Override // g87
    public final boolean c() {
        return false;
    }

    @Override // msa
    public final eu3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((oe1) j10.g(1, arrayList)).a.c;
    }

    @Override // msa
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            oe1[] oe1VarArr = (oe1[]) arrayList.toArray(new oe1[size]);
            for (int i = size - 1; i >= 0; i--) {
                oe1 oe1Var = oe1VarArr[i];
                if (oe1Var.a.P.isShowing()) {
                    oe1Var.a.dismiss();
                }
            }
        }
    }

    @Override // g87
    public final void e(m77 m77Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (m77Var == ((oe1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((oe1) arrayList.get(i2)).b.c(false);
            }
            oe1 oe1Var = (oe1) arrayList.remove(i);
            m77 m77Var2 = oe1Var.b;
            e87 e87Var = oe1Var.a;
            mq mqVar = e87Var.P;
            m77Var2.r(this);
            if (this.Q) {
                a87.b(mqVar, null);
                mqVar.setAnimationStyle(0);
            }
            e87Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((oe1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = qpc.a;
                this.G = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((oe1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            f87 f87Var = this.N;
            if (f87Var != null) {
                f87Var.e(m77Var, true);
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

    @Override // msa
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
            u((m77) obj);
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

    @Override // g87
    public final void h(f87 f87Var) {
        this.N = f87Var;
    }

    @Override // g87
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((oe1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((j77) adapter).notifyDataSetChanged();
        }
    }

    @Override // w77
    public final void l(m77 m77Var) {
        m77Var.b(this, this.b);
        if (a()) {
            u(m77Var);
        } else {
            this.h.add(m77Var);
        }
    }

    @Override // w77
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = qpc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // w77
    public final void o(boolean z) {
        this.L = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        oe1 oe1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                oe1Var = null;
                break;
            }
            oe1Var = (oe1) arrayList.get(i);
            if (!oe1Var.a.P.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (oe1Var != null) {
            oe1Var.b.c(false);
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

    @Override // w77
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = qpc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // w77
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // w77
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (x77) onDismissListener;
    }

    @Override // w77
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // w77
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
    public final void u(m77 m77Var) {
        boolean z;
        boolean z2;
        View view;
        oe1 oe1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        j77 j77Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        j77 j77Var2 = new j77(m77Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            j77Var2.c = true;
        } else if (a()) {
            int size = m77Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = m77Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            j77Var2.c = z;
        }
        int m = w77.m(j77Var2, context, this.c);
        e87 e87Var = new e87(context, null, this.d);
        e87Var.T = this.w;
        e87Var.G = this;
        mq mqVar = e87Var.P;
        mqVar.setOnDismissListener(this);
        e87Var.F = this.E;
        e87Var.x = this.y;
        e87Var.O = true;
        mqVar.setFocusable(true);
        mqVar.setInputMethodMode(2);
        e87Var.o(j77Var2);
        e87Var.r(m);
        e87Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            oe1Var = (oe1) j10.g(1, arrayList);
            m77 m77Var2 = oe1Var.b;
            int size2 = m77Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = m77Var2.getItem(i6);
                if (menuItem.hasSubMenu() && m77Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                eu3 eu3Var = oe1Var.a.c;
                ListAdapter adapter = eu3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    j77Var = (j77) headerViewListAdapter.getWrappedAdapter();
                } else {
                    j77Var = (j77) adapter;
                    i4 = 0;
                }
                int count = j77Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == j77Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - eu3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= eu3Var.getChildCount()) ? null : eu3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            oe1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = e87.U;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(mqVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                b87.a(mqVar, z2);
            }
            a87.a(mqVar, null);
            eu3 eu3Var2 = ((oe1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            eu3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (eu3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        e87Var.F = view;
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
                            e87Var.f = width;
                            e87Var.w = true;
                            e87Var.s = true;
                            e87Var.k(i2);
                        }
                        width = i3 - m;
                        e87Var.f = width;
                        e87Var.w = true;
                        e87Var.s = true;
                        e87Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        e87Var.f = width;
                        e87Var.w = true;
                        e87Var.s = true;
                        e87Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        e87Var.f = width;
                        e87Var.w = true;
                        e87Var.s = true;
                        e87Var.k(i2);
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
                e87Var.f = this.J;
            }
            if (this.I) {
                e87Var.k(this.K);
            }
            Rect rect2 = this.a;
            e87Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new oe1(e87Var, m77Var, this.G));
        e87Var.f();
        eu3 eu3Var3 = e87Var.c;
        eu3Var3.setOnKeyListener(this);
        if (oe1Var == null && this.M && m77Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, eu3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(m77Var.m);
            eu3Var3.addHeaderView(frameLayout, null, false);
            e87Var.f();
        }
    }
}
