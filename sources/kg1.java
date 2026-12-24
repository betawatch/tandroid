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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kg1 extends ag7 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public jg7 Q;
    public ViewTreeObserver R;
    public bg7 S;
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
    public final n4a w = new n4a((Object) this, (byte) 16);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public kg1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = m4d.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // i3b
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((jg1) arrayList.get(0)).a.S.isShowing();
    }

    @Override // kg7
    public final boolean b(hyb hybVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jg1 jg1Var = (jg1) obj;
            if (hybVar == jg1Var.b) {
                jg1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!hybVar.hasVisibleItems()) {
            return false;
        }
        l(hybVar);
        jg7 jg7Var = this.Q;
        if (jg7Var != null) {
            jg7Var.P(hybVar);
        }
        return true;
    }

    @Override // kg7
    public final boolean c() {
        return false;
    }

    @Override // i3b
    public final ry3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((jg1) y50.g(1, arrayList)).a.c;
    }

    @Override // i3b
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            jg1[] jg1VarArr = (jg1[]) arrayList.toArray(new jg1[size]);
            for (int i = size - 1; i >= 0; i--) {
                jg1 jg1Var = jg1VarArr[i];
                if (jg1Var.a.S.isShowing()) {
                    jg1Var.a.dismiss();
                }
            }
        }
    }

    @Override // kg7
    public final void f(qf7 qf7Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (qf7Var == ((jg1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((jg1) arrayList.get(i2)).b.c(false);
            }
            jg1 jg1Var = (jg1) arrayList.remove(i);
            qf7 qf7Var2 = jg1Var.b;
            ig7 ig7Var = jg1Var.a;
            or orVar = ig7Var.S;
            qf7Var2.r(this);
            if (this.T) {
                eg7.b(orVar, null);
                orVar.setAnimationStyle(0);
            }
            ig7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((jg1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = m4d.a;
                this.J = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((jg1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            jg7 jg7Var = this.Q;
            if (jg7Var != null) {
                jg7Var.f(qf7Var, true);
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

    @Override // i3b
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
            u((qf7) obj);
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

    @Override // kg7
    public final void h(jg7 jg7Var) {
        this.Q = jg7Var;
    }

    @Override // kg7
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((jg1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((nf7) adapter).notifyDataSetChanged();
        }
    }

    @Override // ag7
    public final void l(qf7 qf7Var) {
        qf7Var.b(this, this.b);
        if (a()) {
            u(qf7Var);
        } else {
            this.h.add(qf7Var);
        }
    }

    @Override // ag7
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = m4d.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // ag7
    public final void o(boolean z) {
        this.O = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        jg1 jg1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                jg1Var = null;
                break;
            }
            jg1Var = (jg1) arrayList.get(i);
            if (!jg1Var.a.S.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (jg1Var != null) {
            jg1Var.b.c(false);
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

    @Override // ag7
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.H;
            WeakHashMap weakHashMap = m4d.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // ag7
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override // ag7
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (bg7) onDismissListener;
    }

    @Override // ag7
    public final void s(boolean z) {
        this.P = z;
    }

    @Override // ag7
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
    public final void u(qf7 qf7Var) {
        boolean z;
        boolean z2;
        View view;
        jg1 jg1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        nf7 nf7Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        nf7 nf7Var2 = new nf7(qf7Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.O) {
            nf7Var2.c = true;
        } else if (a()) {
            int size = qf7Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = qf7Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            nf7Var2.c = z;
        }
        int m = ag7.m(nf7Var2, context, this.c);
        ig7 ig7Var = new ig7(context, null, this.d);
        ig7Var.W = this.w;
        ig7Var.J = this;
        or orVar = ig7Var.S;
        orVar.setOnDismissListener(this);
        ig7Var.I = this.H;
        ig7Var.x = this.y;
        ig7Var.R = true;
        orVar.setFocusable(true);
        orVar.setInputMethodMode(2);
        ig7Var.o(nf7Var2);
        ig7Var.q(m);
        ig7Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            jg1Var = (jg1) y50.g(1, arrayList);
            qf7 qf7Var2 = jg1Var.b;
            int size2 = qf7Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = qf7Var2.getItem(i6);
                if (menuItem.hasSubMenu() && qf7Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                ry3 ry3Var = jg1Var.a.c;
                ListAdapter adapter = ry3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    nf7Var = (nf7) headerViewListAdapter.getWrappedAdapter();
                } else {
                    nf7Var = (nf7) adapter;
                    i4 = 0;
                }
                int count = nf7Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == nf7Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - ry3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= ry3Var.getChildCount()) ? null : ry3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            jg1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = ig7.X;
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
                fg7.a(orVar, z2);
            }
            eg7.a(orVar, null);
            ry3 ry3Var2 = ((jg1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            ry3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.I.getWindowVisibleDisplayFrame(rect);
            if (this.J == 1) {
                if (ry3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        ig7Var.I = view;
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
                            ig7Var.f = width;
                            ig7Var.w = true;
                            ig7Var.s = true;
                            ig7Var.k(i2);
                        }
                        width = i3 - m;
                        ig7Var.f = width;
                        ig7Var.w = true;
                        ig7Var.s = true;
                        ig7Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        ig7Var.f = width;
                        ig7Var.w = true;
                        ig7Var.s = true;
                        ig7Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        ig7Var.f = width;
                        ig7Var.w = true;
                        ig7Var.s = true;
                        ig7Var.k(i2);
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
                ig7Var.f = this.M;
            }
            if (this.L) {
                ig7Var.k(this.N);
            }
            Rect rect2 = this.a;
            ig7Var.Q = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new jg1(ig7Var, qf7Var, this.J));
        ig7Var.g();
        ry3 ry3Var3 = ig7Var.c;
        ry3Var3.setOnKeyListener(this);
        if (jg1Var == null && this.P && qf7Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, ry3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(qf7Var.m);
            ry3Var3.addHeaderView(frameLayout, null, false);
            ig7Var.g();
        }
    }
}
