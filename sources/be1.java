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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class be1 extends p37 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public y37 Q;
    public ViewTreeObserver R;
    public q37 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ir r = new ir(this, 2);
    public final ie s = new ie(this, 5);
    public final yhg w = new yhg(this, 14);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public be1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = eqf.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // hia
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((ae1) arrayList.get(0)).a.S.isShowing();
    }

    @Override // z37
    public final void b(f37 f37Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (f37Var == ((ae1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((ae1) arrayList.get(i2)).b.c(false);
            }
            ae1 ae1Var = (ae1) arrayList.remove(i);
            f37 f37Var2 = ae1Var.b;
            x37 x37Var = ae1Var.a;
            br brVar = x37Var.S;
            f37Var2.r(this);
            if (this.T) {
                t37.b(brVar, null);
                brVar.setAnimationStyle(0);
            }
            x37Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((ae1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = eqf.a;
                this.J = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((ae1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            y37 y37Var = this.Q;
            if (y37Var != null) {
                y37Var.b(f37Var, true);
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

    @Override // z37
    public final boolean c(ubb ubbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ae1 ae1Var = (ae1) obj;
            if (ubbVar == ae1Var.b) {
                ae1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!ubbVar.hasVisibleItems()) {
            return false;
        }
        l(ubbVar);
        y37 y37Var = this.Q;
        if (y37Var != null) {
            y37Var.o1(ubbVar);
        }
        return true;
    }

    @Override // z37
    public final boolean d() {
        return false;
    }

    @Override // hia
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            ae1[] ae1VarArr = (ae1[]) arrayList.toArray(new ae1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ae1 ae1Var = ae1VarArr[i];
                if (ae1Var.a.S.isShowing()) {
                    ae1Var.a.dismiss();
                }
            }
        }
    }

    @Override // hia
    public final void e() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((f37) obj);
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

    @Override // z37
    public final void g(y37 y37Var) {
        this.Q = y37Var;
    }

    @Override // z37
    public final void i() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ae1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((c37) adapter).notifyDataSetChanged();
        }
    }

    @Override // hia
    public final ls3 j() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ae1) b50.g(1, arrayList)).a.c;
    }

    @Override // p37
    public final void l(f37 f37Var) {
        f37Var.b(this, this.b);
        if (a()) {
            u(f37Var);
        } else {
            this.h.add(f37Var);
        }
    }

    @Override // p37
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = eqf.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // p37
    public final void o(boolean z) {
        this.O = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ae1 ae1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ae1Var = null;
                break;
            }
            ae1Var = (ae1) arrayList.get(i);
            if (!ae1Var.a.S.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (ae1Var != null) {
            ae1Var.b.c(false);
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

    @Override // p37
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.H;
            WeakHashMap weakHashMap = eqf.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // p37
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override // p37
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (q37) onDismissListener;
    }

    @Override // p37
    public final void s(boolean z) {
        this.P = z;
    }

    @Override // p37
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
    public final void u(f37 f37Var) {
        boolean z;
        boolean z2;
        View view;
        ae1 ae1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        c37 c37Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        c37 c37Var2 = new c37(f37Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.O) {
            c37Var2.c = true;
        } else if (a()) {
            int size = f37Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = f37Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            c37Var2.c = z;
        }
        int m = p37.m(c37Var2, context, this.c);
        x37 x37Var = new x37(context, null, this.d);
        x37Var.W = this.w;
        x37Var.J = this;
        br brVar = x37Var.S;
        brVar.setOnDismissListener(this);
        x37Var.I = this.H;
        x37Var.x = this.y;
        x37Var.R = true;
        brVar.setFocusable(true);
        brVar.setInputMethodMode(2);
        x37Var.o(c37Var2);
        x37Var.q(m);
        x37Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            ae1Var = (ae1) b50.g(1, arrayList);
            f37 f37Var2 = ae1Var.b;
            int size2 = f37Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = f37Var2.getItem(i6);
                if (menuItem.hasSubMenu() && f37Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                ls3 ls3Var = ae1Var.a.c;
                ListAdapter adapter = ls3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    c37Var = (c37) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c37Var = (c37) adapter;
                    i4 = 0;
                }
                int count = c37Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == c37Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - ls3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= ls3Var.getChildCount()) ? null : ls3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            ae1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = x37.X;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(brVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                u37.a(brVar, z2);
            }
            t37.a(brVar, null);
            ls3 ls3Var2 = ((ae1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            ls3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.I.getWindowVisibleDisplayFrame(rect);
            if (this.J == 1) {
                if (ls3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        x37Var.I = view;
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
                            x37Var.f = width;
                            x37Var.w = true;
                            x37Var.s = true;
                            x37Var.k(i2);
                        }
                        width = i3 - m;
                        x37Var.f = width;
                        x37Var.w = true;
                        x37Var.s = true;
                        x37Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        x37Var.f = width;
                        x37Var.w = true;
                        x37Var.s = true;
                        x37Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        x37Var.f = width;
                        x37Var.w = true;
                        x37Var.s = true;
                        x37Var.k(i2);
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
                x37Var.f = this.M;
            }
            if (this.L) {
                x37Var.k(this.N);
            }
            Rect rect2 = this.a;
            x37Var.Q = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new ae1(x37Var, f37Var, this.J));
        x37Var.e();
        ls3 ls3Var3 = x37Var.c;
        ls3Var3.setOnKeyListener(this);
        if (ae1Var == null && this.P && f37Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, ls3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(f37Var.m);
            ls3Var3.addHeaderView(frameLayout, null, false);
            x37Var.e();
        }
    }
}
