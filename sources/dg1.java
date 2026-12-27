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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dg1 extends df7 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public mf7 Q;
    public ViewTreeObserver R;
    public ef7 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final tr r = new tr(this, 2);
    public final ke s = new ke(this, 5);
    public final h3a w = new h3a((Object) this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public dg1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = dme.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // b2b
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((cg1) arrayList.get(0)).a.S.isShowing();
    }

    @Override // nf7
    public final boolean b(vwb vwbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cg1 cg1Var = (cg1) obj;
            if (vwbVar == cg1Var.b) {
                cg1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!vwbVar.hasVisibleItems()) {
            return false;
        }
        l(vwbVar);
        mf7 mf7Var = this.Q;
        if (mf7Var != null) {
            mf7Var.E0(vwbVar);
        }
        return true;
    }

    @Override // nf7
    public final boolean c() {
        return false;
    }

    @Override // b2b
    public final ky3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((cg1) w50.g(1, arrayList)).a.c;
    }

    @Override // b2b
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            cg1[] cg1VarArr = (cg1[]) arrayList.toArray(new cg1[size]);
            for (int i = size - 1; i >= 0; i--) {
                cg1 cg1Var = cg1VarArr[i];
                if (cg1Var.a.S.isShowing()) {
                    cg1Var.a.dismiss();
                }
            }
        }
    }

    @Override // nf7
    public final void e(te7 te7Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (te7Var == ((cg1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((cg1) arrayList.get(i2)).b.c(false);
            }
            cg1 cg1Var = (cg1) arrayList.remove(i);
            te7 te7Var2 = cg1Var.b;
            lf7 lf7Var = cg1Var.a;
            mr mrVar = lf7Var.S;
            te7Var2.r(this);
            if (this.T) {
                hf7.b(mrVar, null);
                mrVar.setAnimationStyle(0);
            }
            lf7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((cg1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = dme.a;
                this.J = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((cg1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            mf7 mf7Var = this.Q;
            if (mf7Var != null) {
                mf7Var.e(te7Var, true);
            }
            ViewTreeObserver viewTreeObserver = this.R;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.R.removeGlobalOnLayoutListener(this.r);
                }
                this.R = null;
            }
            this.I.removeOnAttachStateChangeListener(this.s);
            this.S.onDismiss();
        }
    }

    @Override // b2b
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
            u((te7) obj);
        }
        arrayList.clear();
        View view = this.H;
        this.I = view;
        if (view != null) {
            boolean z = this.R == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.R = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.r);
            }
            this.I.addOnAttachStateChangeListener(this.s);
        }
    }

    @Override // nf7
    public final void h(mf7 mf7Var) {
        this.Q = mf7Var;
    }

    @Override // nf7
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((cg1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((qe7) adapter).notifyDataSetChanged();
        }
    }

    @Override // df7
    public final void l(te7 te7Var) {
        te7Var.b(this, this.b);
        if (a()) {
            u(te7Var);
        } else {
            this.h.add(te7Var);
        }
    }

    @Override // df7
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = dme.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // df7
    public final void o(boolean z) {
        this.O = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        cg1 cg1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                cg1Var = null;
                break;
            }
            cg1Var = (cg1) arrayList.get(i);
            if (!cg1Var.a.S.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (cg1Var != null) {
            cg1Var.b.c(false);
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

    @Override // df7
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.H;
            WeakHashMap weakHashMap = dme.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // df7
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override // df7
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (ef7) onDismissListener;
    }

    @Override // df7
    public final void s(boolean z) {
        this.P = z;
    }

    @Override // df7
    public final void t(int i) {
        this.L = true;
        this.N = i;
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
    public final void u(te7 te7Var) {
        boolean z;
        boolean z2;
        View view;
        cg1 cg1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        qe7 qe7Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        qe7 qe7Var2 = new qe7(te7Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.O) {
            qe7Var2.c = true;
        } else if (a()) {
            int size = te7Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = te7Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            qe7Var2.c = z;
        }
        int m = df7.m(qe7Var2, context, this.c);
        lf7 lf7Var = new lf7(context, null, this.d);
        lf7Var.W = this.w;
        lf7Var.J = this;
        mr mrVar = lf7Var.S;
        mrVar.setOnDismissListener(this);
        lf7Var.I = this.H;
        lf7Var.x = this.y;
        lf7Var.R = true;
        mrVar.setFocusable(true);
        mrVar.setInputMethodMode(2);
        lf7Var.o(qe7Var2);
        lf7Var.q(m);
        lf7Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            cg1Var = (cg1) w50.g(1, arrayList);
            te7 te7Var2 = cg1Var.b;
            int size2 = te7Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = te7Var2.getItem(i6);
                if (menuItem.hasSubMenu() && te7Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                ky3 ky3Var = cg1Var.a.c;
                ListAdapter adapter = ky3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    qe7Var = (qe7) headerViewListAdapter.getWrappedAdapter();
                } else {
                    qe7Var = (qe7) adapter;
                    i4 = 0;
                }
                int count = qe7Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == qe7Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - ky3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= ky3Var.getChildCount()) ? null : ky3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            cg1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = lf7.X;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(mrVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                if7.a(mrVar, z2);
            }
            hf7.a(mrVar, null);
            ky3 ky3Var2 = ((cg1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            ky3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.I.getWindowVisibleDisplayFrame(rect);
            if (this.J == 1) {
                if (ky3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        lf7Var.I = view;
                        i2 = 0;
                        i3 = 0;
                    } else {
                        int[] iArr2 = new int[2];
                        this.H.getLocationOnScreen(iArr2);
                        int[] iArr3 = new int[2];
                        view.getLocationOnScreen(iArr3);
                        if ((this.y & 7) == 5) {
                            iArr2[0] = this.H.getWidth() + iArr2[0];
                            iArr3[0] = view.getWidth() + iArr3[0];
                        }
                        int i8 = iArr3[0] - iArr2[0];
                        i2 = iArr3[1] - iArr2[1];
                        i3 = i8;
                    }
                    if ((this.y & 5) == 5) {
                        if (z3) {
                            width = i3 + view.getWidth();
                            lf7Var.f = width;
                            lf7Var.w = true;
                            lf7Var.s = true;
                            lf7Var.k(i2);
                        }
                        width = i3 - m;
                        lf7Var.f = width;
                        lf7Var.w = true;
                        lf7Var.s = true;
                        lf7Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        lf7Var.f = width;
                        lf7Var.w = true;
                        lf7Var.s = true;
                        lf7Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        lf7Var.f = width;
                        lf7Var.w = true;
                        lf7Var.s = true;
                        lf7Var.k(i2);
                    }
                }
                i = 1;
                if (i != 1) {
                }
                this.J = i;
                if (Build.VERSION.SDK_INT < 26) {
                }
                if ((this.y & 5) == 5) {
                }
            } else {
                if (iArr[0] - m >= 0) {
                    i = 0;
                    if (i != 1) {
                    }
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                    }
                    if ((this.y & 5) == 5) {
                    }
                }
                i = 1;
                if (i != 1) {
                }
                this.J = i;
                if (Build.VERSION.SDK_INT < 26) {
                }
                if ((this.y & 5) == 5) {
                }
            }
        } else {
            if (this.K) {
                lf7Var.f = this.M;
            }
            if (this.L) {
                lf7Var.k(this.N);
            }
            Rect rect2 = this.a;
            lf7Var.Q = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new cg1(lf7Var, te7Var, this.J));
        lf7Var.f();
        ky3 ky3Var3 = lf7Var.c;
        ky3Var3.setOnKeyListener(this);
        if (cg1Var == null && this.P && te7Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, ky3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(te7Var.m);
            ky3Var3.addHeaderView(frameLayout, null, false);
            lf7Var.f();
        }
    }
}
