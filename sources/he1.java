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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class he1 extends z57 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public i67 Q;
    public ViewTreeObserver R;
    public a67 S;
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
    public final tm6 w = new tm6(this, 13);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public he1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = fqf.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // dna
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((ge1) arrayList.get(0)).a.S.isShowing();
    }

    @Override // j67
    public final boolean b(chb chbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ge1 ge1Var = (ge1) obj;
            if (chbVar == ge1Var.b) {
                ge1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!chbVar.hasVisibleItems()) {
            return false;
        }
        l(chbVar);
        i67 i67Var = this.Q;
        if (i67Var != null) {
            i67Var.l0(chbVar);
        }
        return true;
    }

    @Override // j67
    public final boolean c() {
        return false;
    }

    @Override // j67
    public final void d(p57 p57Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (p57Var == ((ge1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((ge1) arrayList.get(i2)).b.c(false);
            }
            ge1 ge1Var = (ge1) arrayList.remove(i);
            p57 p57Var2 = ge1Var.b;
            h67 h67Var = ge1Var.a;
            br brVar = h67Var.S;
            p57Var2.r(this);
            if (this.T) {
                d67.b(brVar, null);
                brVar.setAnimationStyle(0);
            }
            h67Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((ge1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = fqf.a;
                this.J = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((ge1) arrayList.get(0)).b.c(false);
                    return;
                }
                return;
            }
            dismiss();
            i67 i67Var = this.Q;
            if (i67Var != null) {
                i67Var.d(p57Var, true);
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

    @Override // dna
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            ge1[] ge1VarArr = (ge1[]) arrayList.toArray(new ge1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ge1 ge1Var = ge1VarArr[i];
                if (ge1Var.a.S.isShowing()) {
                    ge1Var.a.dismiss();
                }
            }
        }
    }

    @Override // dna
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
            u((p57) obj);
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

    @Override // dna
    public final vt3 f() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ge1) c50.g(1, arrayList)).a.c;
    }

    @Override // j67
    public final void h(i67 i67Var) {
        this.Q = i67Var;
    }

    @Override // j67
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ge1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((m57) adapter).notifyDataSetChanged();
        }
    }

    @Override // z57
    public final void l(p57 p57Var) {
        p57Var.b(this, this.b);
        if (a()) {
            u(p57Var);
        } else {
            this.h.add(p57Var);
        }
    }

    @Override // z57
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = fqf.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // z57
    public final void o(boolean z) {
        this.O = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ge1 ge1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ge1Var = null;
                break;
            }
            ge1Var = (ge1) arrayList.get(i);
            if (!ge1Var.a.S.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (ge1Var != null) {
            ge1Var.b.c(false);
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

    @Override // z57
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.H;
            WeakHashMap weakHashMap = fqf.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // z57
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override // z57
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (a67) onDismissListener;
    }

    @Override // z57
    public final void s(boolean z) {
        this.P = z;
    }

    @Override // z57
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
    public final void u(p57 p57Var) {
        boolean z;
        boolean z2;
        View view;
        ge1 ge1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        m57 m57Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        m57 m57Var2 = new m57(p57Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.O) {
            m57Var2.c = true;
        } else if (a()) {
            int size = p57Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = p57Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            m57Var2.c = z;
        }
        int m = z57.m(m57Var2, context, this.c);
        h67 h67Var = new h67(context, null, this.d);
        h67Var.W = this.w;
        h67Var.J = this;
        br brVar = h67Var.S;
        brVar.setOnDismissListener(this);
        h67Var.I = this.H;
        h67Var.x = this.y;
        h67Var.R = true;
        brVar.setFocusable(true);
        brVar.setInputMethodMode(2);
        h67Var.p(m57Var2);
        h67Var.r(m);
        h67Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            ge1Var = (ge1) c50.g(1, arrayList);
            p57 p57Var2 = ge1Var.b;
            int size2 = p57Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = p57Var2.getItem(i6);
                if (menuItem.hasSubMenu() && p57Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                vt3 vt3Var = ge1Var.a.c;
                ListAdapter adapter = vt3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    m57Var = (m57) headerViewListAdapter.getWrappedAdapter();
                } else {
                    m57Var = (m57) adapter;
                    i4 = 0;
                }
                int count = m57Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == m57Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - vt3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= vt3Var.getChildCount()) ? null : vt3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            ge1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = h67.X;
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
                e67.a(brVar, z2);
            }
            d67.a(brVar, null);
            vt3 vt3Var2 = ((ge1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            vt3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.I.getWindowVisibleDisplayFrame(rect);
            if (this.J == 1) {
                if (vt3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.J = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        h67Var.I = view;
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
                            h67Var.f = width;
                            h67Var.w = true;
                            h67Var.s = true;
                            h67Var.l(i2);
                        }
                        width = i3 - m;
                        h67Var.f = width;
                        h67Var.w = true;
                        h67Var.s = true;
                        h67Var.l(i2);
                    } else if (z3) {
                        width = i3 + m;
                        h67Var.f = width;
                        h67Var.w = true;
                        h67Var.s = true;
                        h67Var.l(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        h67Var.f = width;
                        h67Var.w = true;
                        h67Var.s = true;
                        h67Var.l(i2);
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
                h67Var.f = this.M;
            }
            if (this.L) {
                h67Var.l(this.N);
            }
            Rect rect2 = this.a;
            h67Var.Q = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new ge1(h67Var, p57Var, this.J));
        h67Var.e();
        vt3 vt3Var3 = h67Var.c;
        vt3Var3.setOnKeyListener(this);
        if (ge1Var == null && this.P && p57Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, vt3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(p57Var.m);
            vt3Var3.addHeaderView(frameLayout, null, false);
            h67Var.e();
        }
    }
}
