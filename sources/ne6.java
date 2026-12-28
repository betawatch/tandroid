// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ne6 implements csa {
    public static final Method T;
    public static final Method U;
    public static final Method V;
    public r63 H;
    public View I;
    public AdapterView.OnItemClickListener J;
    public final Handler O;
    public Rect Q;
    public boolean R;
    public final zq S;
    public final Context a;
    public ListAdapter b;
    public kv3 c;
    public int f;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public final int d = -2;
    public int e = -2;
    public final short n = 1002;
    public int x = 0;
    public final int y = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public final le6 K = new le6(this, 1);
    public final q44 L = new q44(this, 3);
    public final me6 M = new me6(this);
    public final le6 N = new le6(this, 0);
    public final Rect P = new Rect();

    static {
        int i = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i <= 28) {
            try {
                T = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                V = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                U = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ne6(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        this.a = context;
        this.O = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ka9.o, i, 0);
        this.f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.r = true;
        }
        obtainStyledAttributes.recycle();
        zq zqVar = new zq(context, attributeSet, i, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ka9.s, i, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            zqVar.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        zqVar.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : ypg.a(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.S = zqVar;
        zqVar.setInputMethodMode(1);
    }

    @Override // csa
    public final boolean a() {
        return this.S.isShowing();
    }

    public final int b() {
        return this.f;
    }

    public final void d(int i) {
        this.f = i;
    }

    @Override // csa
    public final void dismiss() {
        zq zqVar = this.S;
        zqVar.dismiss();
        zqVar.setContentView(null);
        this.c = null;
        this.O.removeCallbacks(this.K);
    }

    @Override // csa
    public final kv3 f() {
        return this.c;
    }

    @Override // csa
    public final void g() {
        int i;
        int a;
        int paddingBottom;
        kv3 kv3Var;
        kv3 kv3Var2 = this.c;
        Context context = this.a;
        zq zqVar = this.S;
        if (kv3Var2 == null) {
            kv3 q = q(context, !this.R);
            this.c = q;
            q.setAdapter(this.b);
            this.c.setOnItemClickListener(this.J);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new ie6(this, (byte) 0));
            this.c.setOnScrollListener(this.M);
            zqVar.setContentView(this.c);
        }
        Drawable background = zqVar.getBackground();
        Rect rect = this.P;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.r) {
                this.h = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        boolean z = zqVar.getInputMethodMode() == 2;
        View view = this.I;
        int i3 = this.h;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = U;
            if (method != null) {
                try {
                    a = ((Integer) method.invoke(zqVar, view, Integer.valueOf(i3), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            a = zqVar.getMaxAvailableHeight(view, i3);
        } else {
            a = je6.a(zqVar, view, i3, z);
        }
        int i4 = this.d;
        if (i4 == -1) {
            paddingBottom = a + i;
        } else {
            int i5 = this.e;
            int a2 = this.c.a(i5 != -2 ? i5 != -1 ? View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), TLObject.FLAG_30) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), TLObject.FLAG_31), a);
            paddingBottom = a2 + (a2 > 0 ? this.c.getPaddingBottom() + this.c.getPaddingTop() + i : 0);
        }
        boolean z2 = zqVar.getInputMethodMode() == 2;
        zqVar.setWindowLayoutType(this.n);
        if (zqVar.isShowing()) {
            View view2 = this.I;
            WeakHashMap weakHashMap = fef.a;
            if (view2.isAttachedToWindow()) {
                int i6 = this.e;
                if (i6 == -1) {
                    i6 = -1;
                } else if (i6 == -2) {
                    i6 = this.I.getWidth();
                }
                if (i4 == -1) {
                    i4 = z2 ? paddingBottom : -1;
                    int i7 = this.e;
                    if (z2) {
                        zqVar.setWidth(i7 == -1 ? -1 : 0);
                        zqVar.setHeight(0);
                    } else {
                        zqVar.setWidth(i7 == -1 ? -1 : 0);
                        zqVar.setHeight(-1);
                    }
                } else if (i4 == -2) {
                    i4 = paddingBottom;
                }
                zqVar.setOutsideTouchable(true);
                View view3 = this.I;
                int i8 = i6;
                int i9 = this.f;
                int i10 = this.h;
                int i11 = i8 < 0 ? -1 : i8;
                if (i4 < 0) {
                    i4 = -1;
                }
                zqVar.update(view3, i9, i10, i11, i4);
                return;
            }
            return;
        }
        int i12 = this.e;
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = this.I.getWidth();
        }
        if (i4 == -1) {
            i4 = -1;
        } else if (i4 == -2) {
            i4 = paddingBottom;
        }
        zqVar.setWidth(i12);
        zqVar.setHeight(i4);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = T;
            if (method2 != null) {
                try {
                    method2.invoke(zqVar, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            ke6.b(zqVar, true);
        }
        zqVar.setOutsideTouchable(true);
        zqVar.setTouchInterceptor(this.L);
        if (this.w) {
            zqVar.setOverlapAnchor(this.s);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = V;
            if (method3 != null) {
                try {
                    method3.invoke(zqVar, this.Q);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            ke6.a(zqVar, this.Q);
        }
        zqVar.showAsDropDown(this.I, this.f, this.h, this.x);
        this.c.setSelection(-1);
        if ((!this.R || this.c.isInTouchMode()) && (kv3Var = this.c) != null) {
            kv3Var.setListSelectionHidden(true);
            kv3Var.requestLayout();
        }
        if (this.R) {
            return;
        }
        this.O.post(this.N);
    }

    public final Drawable h() {
        return this.S.getBackground();
    }

    public final void j(Drawable drawable) {
        this.S.setBackgroundDrawable(drawable);
    }

    public final void l(int i) {
        this.h = i;
        this.r = true;
    }

    public final int o() {
        if (this.r) {
            return this.h;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        r63 r63Var = this.H;
        if (r63Var == null) {
            this.H = new r63(this, (byte) 1);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(r63Var);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.H);
        }
        kv3 kv3Var = this.c;
        if (kv3Var != null) {
            kv3Var.setAdapter(this.b);
        }
    }

    public kv3 q(Context context, boolean z) {
        return new kv3(context, z);
    }

    public final void r(int i) {
        Drawable background = this.S.getBackground();
        if (background == null) {
            this.e = i;
            return;
        }
        Rect rect = this.P;
        background.getPadding(rect);
        this.e = rect.left + rect.right + i;
    }
}
