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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class le1 extends e77 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public n77 N;
    public ViewTreeObserver O;
    public f77 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final mq r = new mq(this, 2);
    public final jd s = new jd(this, 5);
    public final mhd w = new mhd(this);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public le1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = gpc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // yra
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((ke1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // o77
    public final boolean b(rlb rlbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ke1 ke1Var = (ke1) obj;
            if (rlbVar == ke1Var.b) {
                ke1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!rlbVar.hasVisibleItems()) {
            return false;
        }
        l(rlbVar);
        n77 n77Var = this.N;
        if (n77Var != null) {
            n77Var.I0(rlbVar);
        }
        return true;
    }

    @Override // o77
    public final boolean c() {
        return false;
    }

    @Override // yra
    public final cu3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ke1) f10.g(1, arrayList)).a.c;
    }

    @Override // yra
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            ke1[] ke1VarArr = (ke1[]) arrayList.toArray(new ke1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ke1 ke1Var = ke1VarArr[i];
                if (ke1Var.a.P.isShowing()) {
                    ke1Var.a.dismiss();
                }
            }
        }
    }

    @Override // o77
    public final void e(u67 u67Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (u67Var == ((ke1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((ke1) arrayList.get(i2)).b.c(false);
            }
            ke1 ke1Var = (ke1) arrayList.remove(i);
            u67 u67Var2 = ke1Var.b;
            m77 m77Var = ke1Var.a;
            fq fqVar = m77Var.P;
            u67Var2.r(this);
            if (this.Q) {
                i77.b(fqVar, null);
                fqVar.setAnimationStyle(0);
            }
            m77Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((ke1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = gpc.a;
                this.G = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((ke1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            n77 n77Var = this.N;
            if (n77Var != null) {
                n77Var.e(u67Var, true);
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

    @Override // yra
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
            u((u67) obj);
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

    @Override // o77
    public final void h(n77 n77Var) {
        this.N = n77Var;
    }

    @Override // o77
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ke1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((r67) adapter).notifyDataSetChanged();
        }
    }

    @Override // e77
    public final void l(u67 u67Var) {
        u67Var.b(this, this.b);
        if (a()) {
            u(u67Var);
        } else {
            this.h.add(u67Var);
        }
    }

    @Override // e77
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = gpc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // e77
    public final void o(boolean z) {
        this.L = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ke1 ke1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ke1Var = null;
                break;
            }
            ke1Var = (ke1) arrayList.get(i);
            if (!ke1Var.a.P.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (ke1Var != null) {
            ke1Var.b.c(false);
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

    @Override // e77
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = gpc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // e77
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // e77
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (f77) onDismissListener;
    }

    @Override // e77
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // e77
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
    public final void u(u67 u67Var) {
        boolean z;
        boolean z2;
        View view;
        ke1 ke1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        r67 r67Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        r67 r67Var2 = new r67(u67Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            r67Var2.c = true;
        } else if (a()) {
            int size = u67Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = u67Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            r67Var2.c = z;
        }
        int m = e77.m(r67Var2, context, this.c);
        m77 m77Var = new m77(context, null, this.d);
        m77Var.T = this.w;
        m77Var.G = this;
        fq fqVar = m77Var.P;
        fqVar.setOnDismissListener(this);
        m77Var.F = this.E;
        m77Var.x = this.y;
        m77Var.O = true;
        fqVar.setFocusable(true);
        fqVar.setInputMethodMode(2);
        m77Var.p(r67Var2);
        m77Var.r(m);
        m77Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            ke1Var = (ke1) f10.g(1, arrayList);
            u67 u67Var2 = ke1Var.b;
            int size2 = u67Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = u67Var2.getItem(i6);
                if (menuItem.hasSubMenu() && u67Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                cu3 cu3Var = ke1Var.a.c;
                ListAdapter adapter = cu3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    r67Var = (r67) headerViewListAdapter.getWrappedAdapter();
                } else {
                    r67Var = (r67) adapter;
                    i4 = 0;
                }
                int count = r67Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == r67Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - cu3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= cu3Var.getChildCount()) ? null : cu3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            ke1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = m77.U;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[z2] = Boolean.FALSE;
                        method.invoke(fqVar, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                j77.a(fqVar, z2);
            }
            i77.a(fqVar, null);
            cu3 cu3Var2 = ((ke1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            cu3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (cu3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        m77Var.F = view;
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
                            m77Var.f = width;
                            m77Var.w = true;
                            m77Var.s = true;
                            m77Var.k(i2);
                        }
                        width = i3 - m;
                        m77Var.f = width;
                        m77Var.w = true;
                        m77Var.s = true;
                        m77Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        m77Var.f = width;
                        m77Var.w = true;
                        m77Var.s = true;
                        m77Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        m77Var.f = width;
                        m77Var.w = true;
                        m77Var.s = true;
                        m77Var.k(i2);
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
                m77Var.f = this.J;
            }
            if (this.I) {
                m77Var.k(this.K);
            }
            Rect rect2 = this.a;
            m77Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new ke1(m77Var, u67Var, this.G));
        m77Var.g();
        cu3 cu3Var3 = m77Var.c;
        cu3Var3.setOnKeyListener(this);
        if (ke1Var == null && this.M && u67Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, cu3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(u67Var.m);
            cu3Var3.addHeaderView(frameLayout, null, false);
            m77Var.g();
        }
    }
}
