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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qe1 extends i87 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public r87 N;
    public ViewTreeObserver O;
    public j87 P;
    public boolean Q;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final tq r = new tq(this, 2);
    public final id s = new id(this, 5);
    public final fid w = new fid(this, 15);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public qe1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = aqc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // usa
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((pe1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // s87
    public final boolean b(nmb nmbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pe1 pe1Var = (pe1) obj;
            if (nmbVar == pe1Var.b) {
                pe1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!nmbVar.hasVisibleItems()) {
            return false;
        }
        l(nmbVar);
        r87 r87Var = this.N;
        if (r87Var != null) {
            r87Var.I0(nmbVar);
        }
        return true;
    }

    @Override // s87
    public final boolean c() {
        return false;
    }

    @Override // usa
    public final gu3 d() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((pe1) k10.g(1, arrayList)).a.c;
    }

    @Override // usa
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            pe1[] pe1VarArr = (pe1[]) arrayList.toArray(new pe1[size]);
            for (int i = size - 1; i >= 0; i--) {
                pe1 pe1Var = pe1VarArr[i];
                if (pe1Var.a.P.isShowing()) {
                    pe1Var.a.dismiss();
                }
            }
        }
    }

    @Override // s87
    public final void e(y77 y77Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (y77Var == ((pe1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((pe1) arrayList.get(i2)).b.c(false);
            }
            pe1 pe1Var = (pe1) arrayList.remove(i);
            y77 y77Var2 = pe1Var.b;
            q87 q87Var = pe1Var.a;
            mq mqVar = q87Var.P;
            y77Var2.r(this);
            if (this.Q) {
                m87.b(mqVar, null);
                mqVar.setAnimationStyle(0);
            }
            q87Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((pe1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = aqc.a;
                this.G = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((pe1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            r87 r87Var = this.N;
            if (r87Var != null) {
                r87Var.e(y77Var, true);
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

    @Override // usa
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
            u((y77) obj);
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

    @Override // s87
    public final void h(r87 r87Var) {
        this.N = r87Var;
    }

    @Override // s87
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((pe1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((v77) adapter).notifyDataSetChanged();
        }
    }

    @Override // i87
    public final void l(y77 y77Var) {
        y77Var.b(this, this.b);
        if (a()) {
            u(y77Var);
        } else {
            this.h.add(y77Var);
        }
    }

    @Override // i87
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = aqc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // i87
    public final void o(boolean z) {
        this.L = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        pe1 pe1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                pe1Var = null;
                break;
            }
            pe1Var = (pe1) arrayList.get(i);
            if (!pe1Var.a.P.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (pe1Var != null) {
            pe1Var.b.c(false);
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

    @Override // i87
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = aqc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // i87
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // i87
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (j87) onDismissListener;
    }

    @Override // i87
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // i87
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
    public final void u(y77 y77Var) {
        boolean z;
        boolean z2;
        View view;
        pe1 pe1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        v77 v77Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        v77 v77Var2 = new v77(y77Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            v77Var2.c = true;
        } else if (a()) {
            int size = y77Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = y77Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            v77Var2.c = z;
        }
        int m = i87.m(v77Var2, context, this.c);
        q87 q87Var = new q87(context, null, this.d);
        q87Var.T = this.w;
        q87Var.G = this;
        mq mqVar = q87Var.P;
        mqVar.setOnDismissListener(this);
        q87Var.F = this.E;
        q87Var.x = this.y;
        q87Var.O = true;
        mqVar.setFocusable(true);
        mqVar.setInputMethodMode(2);
        q87Var.o(v77Var2);
        q87Var.r(m);
        q87Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            pe1Var = (pe1) k10.g(1, arrayList);
            y77 y77Var2 = pe1Var.b;
            int size2 = y77Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = y77Var2.getItem(i6);
                if (menuItem.hasSubMenu() && y77Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                gu3 gu3Var = pe1Var.a.c;
                ListAdapter adapter = gu3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    v77Var = (v77) headerViewListAdapter.getWrappedAdapter();
                } else {
                    v77Var = (v77) adapter;
                    i4 = 0;
                }
                int count = v77Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == v77Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - gu3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= gu3Var.getChildCount()) ? null : gu3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            pe1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = q87.U;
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
                n87.a(mqVar, z2);
            }
            m87.a(mqVar, null);
            gu3 gu3Var2 = ((pe1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            gu3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (gu3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        q87Var.F = view;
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
                            q87Var.f = width;
                            q87Var.w = true;
                            q87Var.s = true;
                            q87Var.k(i2);
                        }
                        width = i3 - m;
                        q87Var.f = width;
                        q87Var.w = true;
                        q87Var.s = true;
                        q87Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        q87Var.f = width;
                        q87Var.w = true;
                        q87Var.s = true;
                        q87Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        q87Var.f = width;
                        q87Var.w = true;
                        q87Var.s = true;
                        q87Var.k(i2);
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
                q87Var.f = this.J;
            }
            if (this.I) {
                q87Var.k(this.K);
            }
            Rect rect2 = this.a;
            q87Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new pe1(q87Var, y77Var, this.G));
        q87Var.g();
        gu3 gu3Var3 = q87Var.c;
        gu3Var3.setOnKeyListener(this);
        if (pe1Var == null && this.M && y77Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, gu3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(y77Var.m);
            gu3Var3.addHeaderView(frameLayout, null, false);
            q87Var.g();
        }
    }
}
