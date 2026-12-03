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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fe1 extends n67 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public w67 N;
    public ViewTreeObserver O;
    public o67 P;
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
    public final ls9 w = new ls9((Object) this, (byte) 14);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public fe1(Context context, View view, int i, boolean z) {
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
        return arrayList.size() > 0 && ((ee1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // x67
    public final boolean b(wjb wjbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ee1 ee1Var = (ee1) obj;
            if (wjbVar == ee1Var.b) {
                ee1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!wjbVar.hasVisibleItems()) {
            return false;
        }
        l(wjbVar);
        w67 w67Var = this.N;
        if (w67Var != null) {
            w67Var.C(wjbVar);
        }
        return true;
    }

    @Override // x67
    public final boolean c() {
        return false;
    }

    @Override // fqa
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

    @Override // fqa
    public final wt3 e() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ee1) z00.g(1, arrayList)).a.c;
    }

    @Override // x67
    public final void f(d67 d67Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (d67Var == ((ee1) arrayList.get(i)).b) {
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
            d67 d67Var2 = ee1Var.b;
            v67 v67Var = ee1Var.a;
            zp zpVar = v67Var.P;
            d67Var2.r(this);
            if (this.Q) {
                r67.b(zpVar, null);
                zpVar.setAnimationStyle(0);
            }
            v67Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((ee1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = knc.a;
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
            w67 w67Var = this.N;
            if (w67Var != null) {
                w67Var.f(d67Var, true);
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

    @Override // x67
    public final void g(w67 w67Var) {
        this.N = w67Var;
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
            u((d67) obj);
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

    @Override // x67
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
            ((a67) adapter).notifyDataSetChanged();
        }
    }

    @Override // n67
    public final void l(d67 d67Var) {
        d67Var.b(this, this.b);
        if (a()) {
            u(d67Var);
        } else {
            this.h.add(d67Var);
        }
    }

    @Override // n67
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = knc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // n67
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

    @Override // n67
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = knc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // n67
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // n67
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (o67) onDismissListener;
    }

    @Override // n67
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // n67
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
    public final void u(d67 d67Var) {
        boolean z;
        boolean z2;
        View view;
        ee1 ee1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        a67 a67Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        a67 a67Var2 = new a67(d67Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            a67Var2.c = true;
        } else if (a()) {
            int size = d67Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = d67Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            a67Var2.c = z;
        }
        int m = n67.m(a67Var2, context, this.c);
        v67 v67Var = new v67(context, null, this.d);
        v67Var.T = this.w;
        v67Var.G = this;
        zp zpVar = v67Var.P;
        zpVar.setOnDismissListener(this);
        v67Var.F = this.E;
        v67Var.x = this.y;
        v67Var.O = true;
        zpVar.setFocusable(true);
        zpVar.setInputMethodMode(2);
        v67Var.p(a67Var2);
        v67Var.r(m);
        v67Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            ee1Var = (ee1) z00.g(1, arrayList);
            d67 d67Var2 = ee1Var.b;
            int size2 = d67Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = d67Var2.getItem(i6);
                if (menuItem.hasSubMenu() && d67Var == menuItem.getSubMenu()) {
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
                    a67Var = (a67) headerViewListAdapter.getWrappedAdapter();
                } else {
                    a67Var = (a67) adapter;
                    i4 = 0;
                }
                int count = a67Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == a67Var.getItem(i7)) {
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
                Method method = v67.U;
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
                s67.a(zpVar, z2);
            }
            r67.a(zpVar, null);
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
                        v67Var.F = view;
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
                            v67Var.f = width;
                            v67Var.w = true;
                            v67Var.s = true;
                            v67Var.k(i2);
                        }
                        width = i3 - m;
                        v67Var.f = width;
                        v67Var.w = true;
                        v67Var.s = true;
                        v67Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        v67Var.f = width;
                        v67Var.w = true;
                        v67Var.s = true;
                        v67Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        v67Var.f = width;
                        v67Var.w = true;
                        v67Var.s = true;
                        v67Var.k(i2);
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
                v67Var.f = this.J;
            }
            if (this.I) {
                v67Var.k(this.K);
            }
            Rect rect2 = this.a;
            v67Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new ee1(v67Var, d67Var, this.G));
        v67Var.h();
        wt3 wt3Var3 = v67Var.c;
        wt3Var3.setOnKeyListener(this);
        if (ee1Var == null && this.M && d67Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, wt3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(d67Var.m);
            wt3Var3.addHeaderView(frameLayout, null, false);
            v67Var.h();
        }
    }
}
