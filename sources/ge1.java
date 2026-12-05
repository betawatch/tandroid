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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ge1 extends y67 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View E;
    public View F;
    public int G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public boolean M;
    public h77 N;
    public ViewTreeObserver O;
    public z67 P;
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
    public final qt9 w = new qt9((Object) this, (byte) 14);
    public int x = 0;
    public int y = 0;
    public boolean L = false;

    public ge1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.E = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = zoc.a;
        this.G = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // lra
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((fe1) arrayList.get(0)).a.P.isShowing();
    }

    @Override // i77
    public final boolean b(jlb jlbVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fe1 fe1Var = (fe1) obj;
            if (jlbVar == fe1Var.b) {
                fe1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!jlbVar.hasVisibleItems()) {
            return false;
        }
        l(jlbVar);
        h77 h77Var = this.N;
        if (h77Var != null) {
            h77Var.L(jlbVar);
        }
        return true;
    }

    @Override // i77
    public final boolean c() {
        return false;
    }

    @Override // lra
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

    @Override // lra
    public final yt3 e() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((fe1) a10.g(1, arrayList)).a.c;
    }

    @Override // i77
    public final void f(o67 o67Var, boolean z) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (o67Var == ((fe1) arrayList.get(i)).b) {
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
            o67 o67Var2 = fe1Var.b;
            g77 g77Var = fe1Var.a;
            aq aqVar = g77Var.P;
            o67Var2.r(this);
            if (this.Q) {
                c77.b(aqVar, null);
                aqVar.setAnimationStyle(0);
            }
            g77Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.G = ((fe1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.E;
                WeakHashMap weakHashMap = zoc.a;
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
            h77 h77Var = this.N;
            if (h77Var != null) {
                h77Var.f(o67Var, true);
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

    @Override // lra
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
            u((o67) obj);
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

    @Override // i77
    public final void h(h77 h77Var) {
        this.N = h77Var;
    }

    @Override // i77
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
            ((l67) adapter).notifyDataSetChanged();
        }
    }

    @Override // y67
    public final void l(o67 o67Var) {
        o67Var.b(this, this.b);
        if (a()) {
            u(o67Var);
        } else {
            this.h.add(o67Var);
        }
    }

    @Override // y67
    public final void n(View view) {
        if (this.E != view) {
            this.E = view;
            int i = this.x;
            WeakHashMap weakHashMap = zoc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // y67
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

    @Override // y67
    public final void p(int i) {
        if (this.x != i) {
            this.x = i;
            View view = this.E;
            WeakHashMap weakHashMap = zoc.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // y67
    public final void q(int i) {
        this.H = true;
        this.J = i;
    }

    @Override // y67
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.P = (z67) onDismissListener;
    }

    @Override // y67
    public final void s(boolean z) {
        this.M = z;
    }

    @Override // y67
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
    public final void u(o67 o67Var) {
        boolean z;
        boolean z2;
        View view;
        fe1 fe1Var;
        int i;
        int i2;
        int i3;
        int width;
        MenuItem menuItem;
        l67 l67Var;
        int i4;
        int firstVisiblePosition;
        Context context = this.b;
        ?? from = LayoutInflater.from(context);
        l67 l67Var2 = new l67(o67Var, from, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.L) {
            l67Var2.c = true;
        } else if (a()) {
            int size = o67Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = o67Var.getItem(i5);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            l67Var2.c = z;
        }
        int m = y67.m(l67Var2, context, this.c);
        g77 g77Var = new g77(context, null, this.d);
        g77Var.T = this.w;
        g77Var.G = this;
        aq aqVar = g77Var.P;
        aqVar.setOnDismissListener(this);
        g77Var.F = this.E;
        g77Var.x = this.y;
        g77Var.O = true;
        aqVar.setFocusable(true);
        aqVar.setInputMethodMode(2);
        g77Var.p(l67Var2);
        g77Var.r(m);
        g77Var.x = this.y;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            fe1Var = (fe1) a10.g(1, arrayList);
            o67 o67Var2 = fe1Var.b;
            int size2 = o67Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = o67Var2.getItem(i6);
                if (menuItem.hasSubMenu() && o67Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (menuItem == null) {
                view = null;
                z2 = 0;
            } else {
                yt3 yt3Var = fe1Var.a.c;
                ListAdapter adapter = yt3Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    l67Var = (l67) headerViewListAdapter.getWrappedAdapter();
                } else {
                    l67Var = (l67) adapter;
                    i4 = 0;
                }
                int count = l67Var.getCount();
                int i7 = 0;
                z2 = 0;
                z2 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (menuItem == l67Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                view = (i7 == -1 || (firstVisiblePosition = (i7 + i4) - yt3Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= yt3Var.getChildCount()) ? null : yt3Var.getChildAt(firstVisiblePosition);
            }
        } else {
            z2 = 0;
            view = null;
            fe1Var = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = g77.U;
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
                d77.a(aqVar, z2);
            }
            c77.a(aqVar, null);
            yt3 yt3Var2 = ((fe1) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            yt3Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.F.getWindowVisibleDisplayFrame(rect);
            if (this.G == 1) {
                if (yt3Var2.getWidth() + iArr[0] + m > rect.right) {
                    i = 0;
                    boolean z3 = i != 1;
                    this.G = i;
                    if (Build.VERSION.SDK_INT < 26) {
                        g77Var.F = view;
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
                            g77Var.f = width;
                            g77Var.w = true;
                            g77Var.s = true;
                            g77Var.k(i2);
                        }
                        width = i3 - m;
                        g77Var.f = width;
                        g77Var.w = true;
                        g77Var.s = true;
                        g77Var.k(i2);
                    } else if (z3) {
                        width = i3 + m;
                        g77Var.f = width;
                        g77Var.w = true;
                        g77Var.s = true;
                        g77Var.k(i2);
                    } else {
                        m = view.getWidth();
                        width = i3 - m;
                        g77Var.f = width;
                        g77Var.w = true;
                        g77Var.s = true;
                        g77Var.k(i2);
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
                g77Var.f = this.J;
            }
            if (this.I) {
                g77Var.k(this.K);
            }
            Rect rect2 = this.a;
            g77Var.N = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new fe1(g77Var, o67Var, this.G));
        g77Var.g();
        yt3 yt3Var3 = g77Var.c;
        yt3Var3.setOnKeyListener(this);
        if (fe1Var == null && this.M && o67Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, yt3Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(o67Var.m);
            yt3Var3.addHeaderView(frameLayout, null, false);
            g77Var.g();
        }
    }
}
