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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kf1 extends ne7 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public we7 Q;
    public ViewTreeObserver R;
    public oe7 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final vq r = new vq(this, 2);
    public final jd s = new jd(this, 5);
    public final y2a w = new y2a((Object) this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public kf1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = c2d.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // u1b
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((jf1) arrayList.get(0)).a.S.isShowing();
    }

    @Override // xe7
    public final boolean b(gwb gwbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jf1 jf1Var = (jf1) obj;
            if (gwbVar == jf1Var.b) {
                jf1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!gwbVar.hasVisibleItems()) {
            return false;
        }
        l(gwbVar);
        we7 we7Var = this.Q;
        if (we7Var != null) {
            we7Var.P(gwbVar);
        }
        return true;
    }

    @Override // xe7
    public final boolean c() {
        return false;
    }

    @Override // u1b
    public final jx3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((jf1) y40.g(1, arrayList)).a.c;
    }

    @Override // u1b
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            jf1[] jf1VarArr = (jf1[]) arrayList.toArray(new jf1[size]);
            for (int i = size - 1; i >= 0; i--) {
                jf1 jf1Var = jf1VarArr[i];
                if (jf1Var.a.S.isShowing()) {
                    jf1Var.a.dismiss();
                }
            }
        }
    }

    @Override // xe7
    public final void f(de7 de7Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (de7Var == ((jf1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((jf1) arrayList.get(i2)).b.c(false);
            }
            jf1 jf1Var = (jf1) arrayList.remove(i);
            de7 de7Var2 = jf1Var.b;
            ve7 ve7Var = jf1Var.a;
            oq oqVar = ve7Var.S;
            de7Var2.r(this);
            if (this.T) {
                re7.b(oqVar, null);
                oqVar.setAnimationStyle(0);
            }
            ve7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((jf1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = c2d.a;
                this.J = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((jf1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            we7 we7Var = this.Q;
            if (we7Var != null) {
                we7Var.f(de7Var, true);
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

    @Override // u1b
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
            u((de7) obj);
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

    @Override // xe7
    public final void h(we7 we7Var) {
        this.Q = we7Var;
    }

    @Override // xe7
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((jf1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((ae7) adapter).notifyDataSetChanged();
        }
    }

    @Override // ne7
    public final void l(de7 de7Var) {
        de7Var.b(this, this.b);
        if (a()) {
            u(de7Var);
        } else {
            this.h.add(de7Var);
        }
    }

    @Override // ne7
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = c2d.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // ne7
    public final void o(boolean z) {
        this.O = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        jf1 jf1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                jf1Var = null;
                break;
            }
            jf1Var = (jf1) arrayList.get(i);
            if (!jf1Var.a.S.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (jf1Var != null) {
            jf1Var.b.c(false);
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

    @Override // ne7
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.H;
            WeakHashMap weakHashMap = c2d.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // ne7
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override // ne7
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (oe7) onDismissListener;
    }

    @Override // ne7
    public final void s(boolean z) {
        this.P = z;
    }

    @Override // ne7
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
    public final void u(de7 de7Var) {
        boolean z;
        boolean z2;
        View view;
        jf1 jf1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        ae7 ae7Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        ae7 ae7Var2 = new ae7(de7Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.O) {
            ae7Var2.c = true;
        } else if (a()) {
            int size = de7Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = de7Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            ae7Var2.c = z;
        }
        int m = ne7.m(ae7Var2, context, this.c);
        ve7 ve7Var = new ve7(context, null, this.d);
        ve7Var.W = this.w;
        ve7Var.J = this;
        oq oqVar = ve7Var.S;
        oqVar.setOnDismissListener(this);
        ve7Var.I = this.H;
        ve7Var.x = this.y;
        ve7Var.R = true;
        oqVar.setFocusable(true);
        oqVar.setInputMethodMode(2);
        ve7Var.n(ae7Var2);
        ve7Var.q(m);
        ve7Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            jf1Var = (jf1) y40.g(1, arrayList);
            de7 de7Var2 = jf1Var.b;
            int size2 = de7Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = de7Var2.getItem(i6);
                if (menuItem.hasSubMenu() && de7Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                jx3 jx3Var = jf1Var.a.c;
                ListAdapter adapter = jx3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    ae7Var = (ae7) headerViewListAdapter.getWrappedAdapter();
                } else {
                    ae7Var = (ae7) adapter;
                    i4 = 0;
                }
                int count = ae7Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == ae7Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - jx3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= jx3Var.getChildCount()) ? null : jx3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            jf1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = ve7.X;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(oqVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                se7.a(oqVar, z2);
            }
            re7.a(oqVar, null);
            jx3 jx3Var2 = ((jf1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            jx3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.I.getWindowVisibleDisplayFrame(rect);
            if (this.J == 1) {
                if (jx3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        ve7Var.I = view;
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
                            ve7Var.f = width;
                            ve7Var.w = true;
                            ve7Var.s = true;
                            ve7Var.j(i2);
                        }
                        width = i3 - m;
                        ve7Var.f = width;
                        ve7Var.w = true;
                        ve7Var.s = true;
                        ve7Var.j(i2);
                    } else if (z3) {
                        width = i3 + m;
                        ve7Var.f = width;
                        ve7Var.w = true;
                        ve7Var.s = true;
                        ve7Var.j(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        ve7Var.f = width;
                        ve7Var.w = true;
                        ve7Var.s = true;
                        ve7Var.j(i2);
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
                ve7Var.f = this.M;
            }
            if (this.L) {
                ve7Var.j(this.N);
            }
            Rect rect2 = this.a;
            ve7Var.Q = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new jf1(ve7Var, de7Var, this.J));
        ve7Var.g();
        jx3 jx3Var3 = ve7Var.c;
        jx3Var3.setOnKeyListener(this);
        if (jf1Var == null && this.P && de7Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, jx3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(de7Var.m);
            jx3Var3.addHeaderView(frameLayout, null, false);
            ve7Var.g();
        }
    }
}
