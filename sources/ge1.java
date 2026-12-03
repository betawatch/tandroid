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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ge1 extends o67 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public x67 N;
    public ViewTreeObserver O;
    public p67 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final hq r = new hq(this, 2);
    public final fd s = new fd(this, 5);
    public final ls9 w = new ls9((Object) this, (byte) 14);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public ge1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = knc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // fqa
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((fe1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // y67
    public final boolean b(wjb wjbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fe1 fe1Var = (fe1) obj;
            if (wjbVar == fe1Var.b) {
                fe1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!wjbVar.hasVisibleItems()) {
            return false;
        }
        l(wjbVar);
        x67 x67Var = this.N;
        if (x67Var != null) {
            x67Var.C(wjbVar);
        }
        return true;
    }

    @Override // y67
    public final boolean c() {
        return false;
    }

    @Override // fqa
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

    @Override // fqa
    public final xt3 e() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((fe1) a10.g(1, arrayList)).a.c;
    }

    @Override // y67
    public final void f(e67 e67Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (e67Var == ((fe1) arrayList.get(i)).b) {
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
            e67 e67Var2 = fe1Var.b;
            w67 w67Var = fe1Var.a;
            aq aqVar = w67Var.P;
            e67Var2.r(this);
            if (this.Q) {
                s67.b(aqVar, null);
                aqVar.setAnimationStyle(0);
            }
            w67Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((fe1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = knc.a;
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
            x67 x67Var = this.N;
            if (x67Var != null) {
                x67Var.f(e67Var, true);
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

    @Override // y67
    public final void g(x67 x67Var) {
        this.N = x67Var;
    }

    @Override // fqa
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
            u((e67) obj);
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

    @Override // y67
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
            ((b67) adapter).notifyDataSetChanged();
        }
    }

    @Override // o67
    public final void l(e67 e67Var) {
        e67Var.b(this, this.b);
        if (a()) {
            u(e67Var);
        } else {
            this.h.add(e67Var);
        }
    }

    @Override // o67
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = knc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // o67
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

    @Override // o67
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = knc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // o67
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // o67
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (p67) onDismissListener;
    }

    @Override // o67
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // o67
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
    public final void u(e67 e67Var) {
        boolean z;
        boolean z2;
        View view;
        fe1 fe1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        b67 b67Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        b67 b67Var2 = new b67(e67Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            b67Var2.c = true;
        } else if (a()) {
            int size = e67Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = e67Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            b67Var2.c = z;
        }
        int m = o67.m(b67Var2, context, this.c);
        w67 w67Var = new w67(context, null, this.d);
        w67Var.T = this.w;
        w67Var.G = this;
        aq aqVar = w67Var.P;
        aqVar.setOnDismissListener(this);
        w67Var.F = this.E;
        w67Var.x = this.y;
        w67Var.O = true;
        aqVar.setFocusable(true);
        aqVar.setInputMethodMode(2);
        w67Var.p(b67Var2);
        w67Var.r(m);
        w67Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            fe1Var = (fe1) a10.g(1, arrayList);
            e67 e67Var2 = fe1Var.b;
            int size2 = e67Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = e67Var2.getItem(i6);
                if (menuItem.hasSubMenu() && e67Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                xt3 xt3Var = fe1Var.a.c;
                ListAdapter adapter = xt3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    b67Var = (b67) headerViewListAdapter.getWrappedAdapter();
                } else {
                    b67Var = (b67) adapter;
                    i4 = 0;
                }
                int count = b67Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == b67Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - xt3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= xt3Var.getChildCount()) ? null : xt3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            fe1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = w67.U;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(aqVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                t67.a(aqVar, z2);
            }
            s67.a(aqVar, null);
            xt3 xt3Var2 = ((fe1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            xt3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (xt3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        w67Var.F = view;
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
                            w67Var.f = width;
                            w67Var.w = true;
                            w67Var.s = true;
                            w67Var.k(i2);
                        }
                        width = i3 - m;
                        w67Var.f = width;
                        w67Var.w = true;
                        w67Var.s = true;
                        w67Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        w67Var.f = width;
                        w67Var.w = true;
                        w67Var.s = true;
                        w67Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        w67Var.f = width;
                        w67Var.w = true;
                        w67Var.s = true;
                        w67Var.k(i2);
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
                w67Var.f = this.J;
            }
            if (this.I) {
                w67Var.k(this.K);
            }
            Rect rect2 = this.a;
            w67Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new fe1(w67Var, e67Var, this.G));
        w67Var.h();
        xt3 xt3Var3 = w67Var.c;
        xt3Var3.setOnKeyListener(this);
        if (fe1Var == null && this.M && e67Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, xt3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(e67Var.m);
            xt3Var3.addHeaderView(frameLayout, null, false);
            w67Var.h();
        }
    }
}
