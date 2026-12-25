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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ig1 extends lf7 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public uf7 Q;
    public ViewTreeObserver R;
    public mf7 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final vr r = new vr(this, 2);
    public final ke s = new ke(this, 5);
    public final m3a w = new m3a((Object) this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public ig1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = b3d.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // i2b
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((hg1) arrayList.get(0)).a.S.isShowing();
    }

    @Override // vf7
    public final boolean b(cxb cxbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hg1 hg1Var = (hg1) obj;
            if (cxbVar == hg1Var.b) {
                hg1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!cxbVar.hasVisibleItems()) {
            return false;
        }
        l(cxbVar);
        uf7 uf7Var = this.Q;
        if (uf7Var != null) {
            uf7Var.P(cxbVar);
        }
        return true;
    }

    @Override // vf7
    public final boolean c() {
        return false;
    }

    @Override // i2b
    public final py3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((hg1) y50.g(1, arrayList)).a.c;
    }

    @Override // i2b
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            hg1[] hg1VarArr = (hg1[]) arrayList.toArray(new hg1[size]);
            for (int i = size - 1; i >= 0; i--) {
                hg1 hg1Var = hg1VarArr[i];
                if (hg1Var.a.S.isShowing()) {
                    hg1Var.a.dismiss();
                }
            }
        }
    }

    @Override // vf7
    public final void f(bf7 bf7Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (bf7Var == ((hg1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((hg1) arrayList.get(i2)).b.c(false);
            }
            hg1 hg1Var = (hg1) arrayList.remove(i);
            bf7 bf7Var2 = hg1Var.b;
            tf7 tf7Var = hg1Var.a;
            or orVar = tf7Var.S;
            bf7Var2.r(this);
            if (this.T) {
                pf7.b(orVar, null);
                orVar.setAnimationStyle(0);
            }
            tf7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((hg1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = b3d.a;
                this.J = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((hg1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            uf7 uf7Var = this.Q;
            if (uf7Var != null) {
                uf7Var.f(bf7Var, true);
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

    @Override // i2b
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
            u((bf7) obj);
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

    @Override // vf7
    public final void h(uf7 uf7Var) {
        this.Q = uf7Var;
    }

    @Override // vf7
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((hg1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((ye7) adapter).notifyDataSetChanged();
        }
    }

    @Override // lf7
    public final void l(bf7 bf7Var) {
        bf7Var.b(this, this.b);
        if (a()) {
            u(bf7Var);
        } else {
            this.h.add(bf7Var);
        }
    }

    @Override // lf7
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = b3d.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // lf7
    public final void o(boolean z) {
        this.O = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        hg1 hg1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                hg1Var = null;
                break;
            }
            hg1Var = (hg1) arrayList.get(i);
            if (!hg1Var.a.S.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (hg1Var != null) {
            hg1Var.b.c(false);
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

    @Override // lf7
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.H;
            WeakHashMap weakHashMap = b3d.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // lf7
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override // lf7
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (mf7) onDismissListener;
    }

    @Override // lf7
    public final void s(boolean z) {
        this.P = z;
    }

    @Override // lf7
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
    public final void u(bf7 bf7Var) {
        boolean z;
        boolean z2;
        View view;
        hg1 hg1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        ye7 ye7Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        ye7 ye7Var2 = new ye7(bf7Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.O) {
            ye7Var2.c = true;
        } else if (a()) {
            int size = bf7Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = bf7Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            ye7Var2.c = z;
        }
        int m = lf7.m(ye7Var2, context, this.c);
        tf7 tf7Var = new tf7(context, null, this.d);
        tf7Var.W = this.w;
        tf7Var.J = this;
        or orVar = tf7Var.S;
        orVar.setOnDismissListener(this);
        tf7Var.I = this.H;
        tf7Var.x = this.y;
        tf7Var.R = true;
        orVar.setFocusable(true);
        orVar.setInputMethodMode(2);
        tf7Var.o(ye7Var2);
        tf7Var.q(m);
        tf7Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            hg1Var = (hg1) y50.g(1, arrayList);
            bf7 bf7Var2 = hg1Var.b;
            int size2 = bf7Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = bf7Var2.getItem(i6);
                if (menuItem.hasSubMenu() && bf7Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                py3 py3Var = hg1Var.a.c;
                ListAdapter adapter = py3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    ye7Var = (ye7) headerViewListAdapter.getWrappedAdapter();
                } else {
                    ye7Var = (ye7) adapter;
                    i4 = 0;
                }
                int count = ye7Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == ye7Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - py3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= py3Var.getChildCount()) ? null : py3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            hg1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = tf7.X;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(orVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                qf7.a(orVar, z2);
            }
            pf7.a(orVar, null);
            py3 py3Var2 = ((hg1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            py3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.I.getWindowVisibleDisplayFrame(rect);
            if (this.J == 1) {
                if (py3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        tf7Var.I = view;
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
                            tf7Var.f = width;
                            tf7Var.w = true;
                            tf7Var.s = true;
                            tf7Var.k(i2);
                        }
                        width = i3 - m;
                        tf7Var.f = width;
                        tf7Var.w = true;
                        tf7Var.s = true;
                        tf7Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        tf7Var.f = width;
                        tf7Var.w = true;
                        tf7Var.s = true;
                        tf7Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        tf7Var.f = width;
                        tf7Var.w = true;
                        tf7Var.s = true;
                        tf7Var.k(i2);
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
                tf7Var.f = this.M;
            }
            if (this.L) {
                tf7Var.k(this.N);
            }
            Rect rect2 = this.a;
            tf7Var.Q = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new hg1(tf7Var, bf7Var, this.J));
        tf7Var.g();
        py3 py3Var3 = tf7Var.c;
        py3Var3.setOnKeyListener(this);
        if (hg1Var == null && this.P && bf7Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, py3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(bf7Var.m);
            py3Var3.addHeaderView(frameLayout, null, false);
            tf7Var.g();
        }
    }
}
