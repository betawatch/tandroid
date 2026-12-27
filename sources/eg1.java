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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class eg1 extends rf7 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public ag7 Q;
    public ViewTreeObserver R;
    public sf7 S;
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
    public final g4a w = new g4a((Object) this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public eg1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = sne.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // a3b
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((dg1) arrayList.get(0)).a.S.isShowing();
    }

    @Override // bg7
    public final boolean b(byb bybVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dg1 dg1Var = (dg1) obj;
            if (bybVar == dg1Var.b) {
                dg1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!bybVar.hasVisibleItems()) {
            return false;
        }
        l(bybVar);
        ag7 ag7Var = this.Q;
        if (ag7Var != null) {
            ag7Var.C0(bybVar);
        }
        return true;
    }

    @Override // bg7
    public final boolean c() {
        return false;
    }

    @Override // a3b
    public final ly3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((dg1) w50.g(1, arrayList)).a.c;
    }

    @Override // a3b
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            dg1[] dg1VarArr = (dg1[]) arrayList.toArray(new dg1[size]);
            for (int i = size - 1; i >= 0; i--) {
                dg1 dg1Var = dg1VarArr[i];
                if (dg1Var.a.S.isShowing()) {
                    dg1Var.a.dismiss();
                }
            }
        }
    }

    @Override // bg7
    public final void e(hf7 hf7Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (hf7Var == ((dg1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((dg1) arrayList.get(i2)).b.c(false);
            }
            dg1 dg1Var = (dg1) arrayList.remove(i);
            hf7 hf7Var2 = dg1Var.b;
            zf7 zf7Var = dg1Var.a;
            mr mrVar = zf7Var.S;
            hf7Var2.r(this);
            if (this.T) {
                vf7.b(mrVar, null);
                mrVar.setAnimationStyle(0);
            }
            zf7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((dg1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = sne.a;
                this.J = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((dg1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            ag7 ag7Var = this.Q;
            if (ag7Var != null) {
                ag7Var.e(hf7Var, true);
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

    @Override // a3b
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
            u((hf7) obj);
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

    @Override // bg7
    public final void h(ag7 ag7Var) {
        this.Q = ag7Var;
    }

    @Override // bg7
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((dg1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((ef7) adapter).notifyDataSetChanged();
        }
    }

    @Override // rf7
    public final void l(hf7 hf7Var) {
        hf7Var.b(this, this.b);
        if (a()) {
            u(hf7Var);
        } else {
            this.h.add(hf7Var);
        }
    }

    @Override // rf7
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = sne.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // rf7
    public final void o(boolean z) {
        this.O = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        dg1 dg1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dg1Var = null;
                break;
            }
            dg1Var = (dg1) arrayList.get(i);
            if (!dg1Var.a.S.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (dg1Var != null) {
            dg1Var.b.c(false);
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

    @Override // rf7
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.H;
            WeakHashMap weakHashMap = sne.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // rf7
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override // rf7
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (sf7) onDismissListener;
    }

    @Override // rf7
    public final void s(boolean z) {
        this.P = z;
    }

    @Override // rf7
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
    public final void u(hf7 hf7Var) {
        boolean z;
        boolean z2;
        View view;
        dg1 dg1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        ef7 ef7Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        ef7 ef7Var2 = new ef7(hf7Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.O) {
            ef7Var2.c = true;
        } else if (a()) {
            int size = hf7Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = hf7Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            ef7Var2.c = z;
        }
        int m = rf7.m(ef7Var2, context, this.c);
        zf7 zf7Var = new zf7(context, null, this.d);
        zf7Var.W = this.w;
        zf7Var.J = this;
        mr mrVar = zf7Var.S;
        mrVar.setOnDismissListener(this);
        zf7Var.I = this.H;
        zf7Var.x = this.y;
        zf7Var.R = true;
        mrVar.setFocusable(true);
        mrVar.setInputMethodMode(2);
        zf7Var.o(ef7Var2);
        zf7Var.q(m);
        zf7Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            dg1Var = (dg1) w50.g(1, arrayList);
            hf7 hf7Var2 = dg1Var.b;
            int size2 = hf7Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = hf7Var2.getItem(i6);
                if (menuItem.hasSubMenu() && hf7Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                ly3 ly3Var = dg1Var.a.c;
                ListAdapter adapter = ly3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    ef7Var = (ef7) headerViewListAdapter.getWrappedAdapter();
                } else {
                    ef7Var = (ef7) adapter;
                    i4 = 0;
                }
                int count = ef7Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == ef7Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - ly3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= ly3Var.getChildCount()) ? null : ly3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            dg1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = zf7.X;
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
                wf7.a(mrVar, z2);
            }
            vf7.a(mrVar, null);
            ly3 ly3Var2 = ((dg1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            ly3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.I.getWindowVisibleDisplayFrame(rect);
            if (this.J == 1) {
                if (ly3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        zf7Var.I = view;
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
                            zf7Var.f = width;
                            zf7Var.w = true;
                            zf7Var.s = true;
                            zf7Var.k(i2);
                        }
                        width = i3 - m;
                        zf7Var.f = width;
                        zf7Var.w = true;
                        zf7Var.s = true;
                        zf7Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        zf7Var.f = width;
                        zf7Var.w = true;
                        zf7Var.s = true;
                        zf7Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        zf7Var.f = width;
                        zf7Var.w = true;
                        zf7Var.s = true;
                        zf7Var.k(i2);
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
                zf7Var.f = this.M;
            }
            if (this.L) {
                zf7Var.k(this.N);
            }
            Rect rect2 = this.a;
            zf7Var.Q = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new dg1(zf7Var, hf7Var, this.J));
        zf7Var.f();
        ly3 ly3Var3 = zf7Var.c;
        ly3Var3.setOnKeyListener(this);
        if (dg1Var == null && this.P && hf7Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, ly3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(hf7Var.m);
            ly3Var3.addHeaderView(frameLayout, null, false);
            zf7Var.f();
        }
    }
}
