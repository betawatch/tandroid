package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public final int H;
    public final int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public h0a N;
    public int O;
    public int P;
    public final int Q;
    public CharSequence R;
    public CharSequence S;
    public ColorStateList T;
    public ColorStateList U;
    public boolean V;
    public boolean W;
    public ActionMenuView a;
    public final ArrayList a0;
    public es b;
    public final ArrayList b0;
    public es c;
    public final int[] c0;
    public vq d;
    public final cl2 d0;
    public xq e;
    public ArrayList e0;
    public final Drawable f;
    public final q8b f0;
    public nve g0;
    public final CharSequence h;
    public c9 h0;
    public ive i0;
    public boolean j0;
    public OnBackInvokedCallback k0;
    public OnBackInvokedDispatcher l0;
    public boolean m0;
    public vq n;
    public final oca n0;
    public View r;
    public Context s;
    public int w;
    public int x;
    public int y;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.Q = 8388627;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        this.c0 = new int[2];
        this.d0 = new cl2(new gve(this, (byte) 1));
        this.e0 = new ArrayList();
        this.f0 = new q8b((Object) this, (byte) 6);
        this.n0 = new oca((Object) this, (byte) 15);
        Context context2 = getContext();
        int[] iArr = dc9.x;
        cc7 L = cc7.L(context2, attributeSet, iArr, R.attr.toolbarStyle);
        cif.k(this, context, iArr, attributeSet, (TypedArray) L.c, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) L.c;
        this.x = typedArray.getResourceId(28, 0);
        this.y = typedArray.getResourceId(19, 0);
        this.Q = typedArray.getInteger(0, 8388627);
        this.H = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.M = dimensionPixelOffset;
        this.L = dimensionPixelOffset;
        this.K = dimensionPixelOffset;
        this.J = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.J = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.K = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.L = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.M = dimensionPixelOffset5;
        }
        this.I = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, TLObject.FLAG_31);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, TLObject.FLAG_31);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        h0a h0aVar = this.N;
        h0aVar.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            h0aVar.e = dimensionPixelSize;
            h0aVar.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            h0aVar.f = dimensionPixelSize2;
            h0aVar.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            h0aVar.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.O = typedArray.getDimensionPixelOffset(10, TLObject.FLAG_31);
        this.P = typedArray.getDimensionPixelOffset(6, TLObject.FLAG_31);
        this.f = L.z(4);
        this.h = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.s = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable z = L.z(16);
        if (z != null) {
            setNavigationIcon(z);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable z2 = L.z(11);
        if (z2 != null) {
            setLogo(z2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(L.x(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(L.x(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        L.Q();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new fqb(getContext());
    }

    public static jve h() {
        jve jveVar = new jve(-2, -2);
        jveVar.b = (byte) 0;
        jveVar.a = 8388627;
        return jveVar;
    }

    public static jve i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof jve;
        if (z) {
            jve jveVar = (jve) layoutParams;
            jve jveVar2 = new jve(jveVar);
            jveVar2.b = (byte) 0;
            jveVar2.b = jveVar.b;
            return jveVar2;
        }
        if (z) {
            jve jveVar3 = new jve((jve) layoutParams);
            jveVar3.b = (byte) 0;
            return jveVar3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            jve jveVar4 = new jve(layoutParams);
            jveVar4.b = (byte) 0;
            return jveVar4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        jve jveVar5 = new jve(marginLayoutParams);
        jveVar5.b = (byte) 0;
        ((ViewGroup.MarginLayoutParams) jveVar5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) jveVar5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) jveVar5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) jveVar5).bottomMargin = marginLayoutParams.bottomMargin;
        return jveVar5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        WeakHashMap weakHashMap = cif.a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                jve jveVar = (jve) childAt.getLayoutParams();
                if (jveVar.b == 0 && s(childAt)) {
                    int i3 = jveVar.a;
                    WeakHashMap weakHashMap2 = cif.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            jve jveVar2 = (jve) childAt2.getLayoutParams();
            if (jveVar2.b == 0 && s(childAt2)) {
                int i5 = jveVar2.a;
                WeakHashMap weakHashMap3 = cif.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        jve h = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (jve) layoutParams;
        h.b = (byte) 1;
        if (!z || this.r == null) {
            addView(view, h);
        } else {
            view.setLayoutParams(h);
            this.b0.add(view);
        }
    }

    public final void c() {
        if (this.n == null) {
            vq vqVar = new vq(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.n = vqVar;
            vqVar.setImageDrawable(this.f);
            this.n.setContentDescription(this.h);
            jve h = h();
            h.a = (this.H & ex7.w1) | 8388611;
            h.b = (byte) 2;
            this.n.setLayoutParams(h);
            this.n.setOnClickListener(new g6(this, (byte) 18));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof jve);
    }

    public final void d() {
        if (this.N == null) {
            h0a h0aVar = new h0a();
            h0aVar.a = 0;
            h0aVar.b = 0;
            h0aVar.c = TLObject.FLAG_31;
            h0aVar.d = TLObject.FLAG_31;
            h0aVar.e = 0;
            h0aVar.f = 0;
            h0aVar.g = false;
            h0aVar.h = false;
            this.N = h0aVar;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.a;
        if (actionMenuView.J == null) {
            p97 p97Var = (p97) actionMenuView.getMenu();
            if (this.i0 == null) {
                this.i0 = new ive(this);
            }
            this.a.setExpandedActionViewsExclusive(true);
            p97Var.b(this.i0, this.s);
            t();
        }
    }

    public final void f() {
        if (this.a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.a = actionMenuView;
            actionMenuView.setPopupTheme(this.w);
            this.a.setOnMenuItemClickListener(this.f0);
            ActionMenuView actionMenuView2 = this.a;
            whe wheVar = new whe(this, (byte) 3);
            actionMenuView2.getClass();
            actionMenuView2.O = wheVar;
            jve h = h();
            h.a = (this.H & ex7.w1) | 8388613;
            this.a.setLayoutParams(h);
            b(this.a, false);
        }
    }

    public final void g() {
        if (this.d == null) {
            this.d = new vq(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            jve h = h();
            h.a = (this.H & ex7.w1) | 8388611;
            this.d.setLayoutParams(h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        jve jveVar = new jve(context, attributeSet);
        jveVar.a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dc9.b);
        jveVar.a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        jveVar.b = (byte) 0;
        return jveVar;
    }

    public CharSequence getCollapseContentDescription() {
        vq vqVar = this.n;
        if (vqVar != null) {
            return vqVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        vq vqVar = this.n;
        if (vqVar != null) {
            return vqVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        h0a h0aVar = this.N;
        if (h0aVar != null) {
            return h0aVar.g ? h0aVar.a : h0aVar.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.P;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        h0a h0aVar = this.N;
        if (h0aVar != null) {
            return h0aVar.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        h0a h0aVar = this.N;
        if (h0aVar != null) {
            return h0aVar.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        h0a h0aVar = this.N;
        if (h0aVar != null) {
            return h0aVar.g ? h0aVar.b : h0aVar.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.O;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        p97 p97Var;
        ActionMenuView actionMenuView = this.a;
        return (actionMenuView == null || (p97Var = actionMenuView.J) == null || !p97Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.P, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = cif.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = cif.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.O, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        xq xqVar = this.e;
        if (xqVar != null) {
            return xqVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        xq xqVar = this.e;
        if (xqVar != null) {
            return xqVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.a.getMenu();
    }

    public View getNavButtonView() {
        return this.d;
    }

    public CharSequence getNavigationContentDescription() {
        vq vqVar = this.d;
        if (vqVar != null) {
            return vqVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        vq vqVar = this.d;
        if (vqVar != null) {
            return vqVar.getDrawable();
        }
        return null;
    }

    public c9 getOuterActionMenuPresenter() {
        return this.h0;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.s;
    }

    public int getPopupTheme() {
        return this.w;
    }

    public CharSequence getSubtitle() {
        return this.S;
    }

    public final TextView getSubtitleTextView() {
        return this.c;
    }

    public CharSequence getTitle() {
        return this.R;
    }

    public int getTitleMarginBottom() {
        return this.M;
    }

    public int getTitleMarginEnd() {
        return this.K;
    }

    public int getTitleMarginStart() {
        return this.J;
    }

    public int getTitleMarginTop() {
        return this.L;
    }

    public final TextView getTitleTextView() {
        return this.b;
    }

    public ec3 getWrapper() {
        Drawable drawable;
        nve nveVar = this.g0;
        if (nveVar == null) {
            nveVar = new nve();
            nveVar.n = 0;
            nveVar.a = this;
            nveVar.h = getTitle();
            nveVar.i = getSubtitle();
            nveVar.g = nveVar.h != null;
            nveVar.f = getNavigationIcon();
            cc7 L = cc7.L(getContext(), null, dc9.a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) L.c;
            nveVar.o = L.z(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                nveVar.g = true;
                nveVar.h = text;
                if ((nveVar.b & 8) != 0) {
                    setTitle(text);
                    if (nveVar.g) {
                        cif.m(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                nveVar.i = text2;
                if ((nveVar.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable z = L.z(20);
            if (z != null) {
                nveVar.e = z;
                nveVar.c();
            }
            Drawable z2 = L.z(17);
            if (z2 != null) {
                nveVar.d = z2;
                nveVar.c();
            }
            if (nveVar.f == null && (drawable = nveVar.o) != null) {
                nveVar.f = drawable;
                if ((nveVar.b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            nveVar.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = nveVar.c;
                if (view != null && (nveVar.b & 16) != 0) {
                    removeView(view);
                }
                nveVar.c = inflate;
                if (inflate != null && (nveVar.b & 16) != 0) {
                    addView(inflate);
                }
                nveVar.a(nveVar.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.N.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.x = resourceId2;
                es esVar = this.b;
                if (esVar != null) {
                    esVar.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.y = resourceId3;
                es esVar2 = this.c;
                if (esVar2 != null) {
                    esVar2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            L.Q();
            if (R.string.abc_action_bar_up_description != nveVar.n) {
                nveVar.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = nveVar.n;
                    nveVar.j = i != 0 ? getContext().getString(i) : null;
                    nveVar.b();
                }
            }
            nveVar.j = getNavigationContentDescription();
            setNavigationOnClickListener(new tf3(nveVar));
            this.g0 = nveVar;
        }
        return nveVar;
    }

    public final int j(int i, View view) {
        jve jveVar = (jve) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = jveVar.a & ex7.w1;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.Q & ex7.w1;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) jveVar).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i4 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) jveVar).topMargin;
        if (i4 < i5) {
            i4 = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - i4) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) jveVar).bottomMargin;
            if (i6 < i7) {
                i4 = Math.max(0, i4 - (i7 - i6));
            }
        }
        return paddingTop + i4;
    }

    public final void m() {
        ArrayList arrayList = this.e0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.d0.c).iterator();
        while (it.hasNext()) {
            ((vu4) it.next()).a.k();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.e0 = currentMenuItems2;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.b0.contains(view);
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        jve jveVar = (jve) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) jveVar).leftMargin - iArr[0];
        int max = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int j = j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, j, max + measuredWidth, view.getMeasuredHeight() + j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) jveVar).rightMargin + max;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.n0);
        t();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.W = false;
        }
        if (!this.W) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.W = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.W = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0298 A[LOOP:1: B:101:0x0296->B:102:0x0298, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02b8 A[LOOP:2: B:105:0x02b6->B:106:0x02b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x030a A[LOOP:3: B:114:0x0308->B:115:0x030a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0280 A[LOOP:0: B:97:0x027e->B:98:0x0280, LOOP_END] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean s;
        boolean s2;
        boolean z2;
        int i7;
        es esVar;
        int size;
        int i8;
        int i9;
        int size2;
        int i10;
        int size3;
        int i11;
        int i12;
        int i13;
        int size4;
        int i14;
        int paddingTop;
        int i15;
        int i16;
        int i17;
        int i18;
        WeakHashMap weakHashMap = cif.a;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i19 = width - paddingRight;
        int[] iArr = this.c0;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int min = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (s(this.d)) {
            vq vqVar = this.d;
            if (z3) {
                i6 = p(vqVar, i19, min, iArr);
                i5 = paddingLeft;
                if (s(this.n)) {
                    vq vqVar2 = this.n;
                    if (z3) {
                        i6 = p(vqVar2, i6, min, iArr);
                    } else {
                        i5 = o(vqVar2, i5, min, iArr);
                    }
                }
                if (s(this.a)) {
                    ActionMenuView actionMenuView = this.a;
                    if (z3) {
                        i5 = o(actionMenuView, i5, min, iArr);
                    } else {
                        i6 = p(actionMenuView, i6, min, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i5);
                iArr[1] = Math.max(0, currentContentInsetRight - (i19 - i6));
                int max = Math.max(i5, currentContentInsetLeft);
                int min2 = Math.min(i6, i19 - currentContentInsetRight);
                if (s(this.r)) {
                    View view = this.r;
                    if (z3) {
                        min2 = p(view, min2, min, iArr);
                    } else {
                        max = o(view, max, min, iArr);
                    }
                }
                if (s(this.e)) {
                    xq xqVar = this.e;
                    if (z3) {
                        min2 = p(xqVar, min2, min, iArr);
                    } else {
                        max = o(xqVar, max, min, iArr);
                    }
                }
                s = s(this.b);
                s2 = s(this.c);
                if (s) {
                    z2 = z3;
                    i7 = 0;
                } else {
                    jve jveVar = (jve) this.b.getLayoutParams();
                    z2 = z3;
                    i7 = this.b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) jveVar).topMargin + ((ViewGroup.MarginLayoutParams) jveVar).bottomMargin;
                }
                if (s2) {
                    jve jveVar2 = (jve) this.c.getLayoutParams();
                    i7 = this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) jveVar2).topMargin + ((ViewGroup.MarginLayoutParams) jveVar2).bottomMargin + i7;
                }
                if (s) {
                    if (s2) {
                        esVar = this.c;
                    }
                    ArrayList arrayList = this.a0;
                    a(3, arrayList);
                    size = arrayList.size();
                    i8 = max;
                    for (i9 = 0; i9 < size; i9++) {
                        i8 = o((View) arrayList.get(i9), i8, min, iArr);
                    }
                    a(5, arrayList);
                    size2 = arrayList.size();
                    for (i10 = 0; i10 < size2; i10++) {
                        min2 = p((View) arrayList.get(i10), min2, min, iArr);
                    }
                    a(1, arrayList);
                    int i20 = iArr[0];
                    int i21 = iArr[1];
                    size3 = arrayList.size();
                    int i22 = i20;
                    i11 = 0;
                    int i23 = 0;
                    while (i11 < size3) {
                        View view2 = (View) arrayList.get(i11);
                        jve jveVar3 = (jve) view2.getLayoutParams();
                        int i24 = i21;
                        int i25 = ((ViewGroup.MarginLayoutParams) jveVar3).leftMargin - i22;
                        int i26 = ((ViewGroup.MarginLayoutParams) jveVar3).rightMargin - i24;
                        int max2 = Math.max(0, i25);
                        int max3 = Math.max(0, i26);
                        int max4 = Math.max(0, -i25);
                        int max5 = Math.max(0, -i26);
                        i23 += view2.getMeasuredWidth() + max2 + max3;
                        i11++;
                        i22 = max4;
                        i21 = max5;
                    }
                    i13 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i23 / 2);
                    int i27 = i23 + i13;
                    if (i13 >= i8) {
                        i8 = i27 > min2 ? i13 - (i27 - min2) : i13;
                    }
                    size4 = arrayList.size();
                    for (i12 = 0; i12 < size4; i12++) {
                        i8 = o((View) arrayList.get(i12), i8, min, iArr);
                    }
                    arrayList.clear();
                }
                esVar = this.b;
                es esVar2 = !s2 ? this.c : this.b;
                jve jveVar4 = (jve) esVar.getLayoutParams();
                jve jveVar5 = (jve) esVar2.getLayoutParams();
                int i28 = i7;
                boolean z4 = (!s && this.b.getMeasuredWidth() > 0) || (s2 && this.c.getMeasuredWidth() > 0);
                i14 = this.Q & ex7.w1;
                int i29 = max;
                if (i14 != 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) jveVar4).topMargin + this.L;
                } else if (i14 != 80) {
                    int i30 = (((height - paddingTop2) - paddingBottom) - i28) / 2;
                    int i31 = ((ViewGroup.MarginLayoutParams) jveVar4).topMargin + this.L;
                    if (i30 < i31) {
                        i30 = i31;
                    } else {
                        int i32 = (((height - paddingBottom) - i28) - i30) - paddingTop2;
                        int i33 = ((ViewGroup.MarginLayoutParams) jveVar4).bottomMargin;
                        int i34 = this.M;
                        if (i32 < i33 + i34) {
                            i30 = Math.max(0, i30 - ((((ViewGroup.MarginLayoutParams) jveVar5).bottomMargin + i34) - i32));
                        }
                    }
                    paddingTop = paddingTop2 + i30;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) jveVar5).bottomMargin) - this.M) - i28;
                }
                if (z2) {
                    int i35 = (z4 ? this.J : 0) - iArr[0];
                    max = Math.max(0, i35) + i29;
                    iArr[0] = Math.max(0, -i35);
                    if (s) {
                        jve jveVar6 = (jve) this.b.getLayoutParams();
                        int measuredWidth = this.b.getMeasuredWidth() + max;
                        int measuredHeight = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(max, paddingTop, measuredWidth, measuredHeight);
                        i15 = measuredWidth + this.K;
                        paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) jveVar6).bottomMargin;
                    } else {
                        i15 = max;
                    }
                    if (s2) {
                        int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((jve) this.c.getLayoutParams())).topMargin;
                        int measuredWidth2 = this.c.getMeasuredWidth() + max;
                        this.c.layout(max, i36, measuredWidth2, this.c.getMeasuredHeight() + i36);
                        i16 = measuredWidth2 + this.K;
                    } else {
                        i16 = max;
                    }
                    if (z4) {
                        max = Math.max(i15, i16);
                    }
                } else {
                    int i37 = (z4 ? this.J : 0) - iArr[1];
                    min2 -= Math.max(0, i37);
                    iArr[1] = Math.max(0, -i37);
                    if (s) {
                        jve jveVar7 = (jve) this.b.getLayoutParams();
                        int measuredWidth3 = min2 - this.b.getMeasuredWidth();
                        int measuredHeight2 = this.b.getMeasuredHeight() + paddingTop;
                        this.b.layout(measuredWidth3, paddingTop, min2, measuredHeight2);
                        i17 = measuredWidth3 - this.K;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) jveVar7).bottomMargin;
                    } else {
                        i17 = min2;
                    }
                    if (s2) {
                        int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((jve) this.c.getLayoutParams())).topMargin;
                        this.c.layout(min2 - this.c.getMeasuredWidth(), i38, min2, this.c.getMeasuredHeight() + i38);
                        i18 = min2 - this.K;
                    } else {
                        i18 = min2;
                    }
                    if (z4) {
                        min2 = Math.min(i17, i18);
                    }
                    max = i29;
                }
                ArrayList arrayList2 = this.a0;
                a(3, arrayList2);
                size = arrayList2.size();
                i8 = max;
                while (i9 < size) {
                }
                a(5, arrayList2);
                size2 = arrayList2.size();
                while (i10 < size2) {
                }
                a(1, arrayList2);
                int i202 = iArr[0];
                int i212 = iArr[1];
                size3 = arrayList2.size();
                int i222 = i202;
                i11 = 0;
                int i232 = 0;
                while (i11 < size3) {
                }
                i13 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i232 / 2);
                int i272 = i232 + i13;
                if (i13 >= i8) {
                }
                size4 = arrayList2.size();
                while (i12 < size4) {
                }
                arrayList2.clear();
            }
            i5 = o(vqVar, paddingLeft, min, iArr);
        } else {
            i5 = paddingLeft;
        }
        i6 = i19;
        if (s(this.n)) {
        }
        if (s(this.a)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i5);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i19 - i6));
        int max6 = Math.max(i5, currentContentInsetLeft2);
        int min22 = Math.min(i6, i19 - currentContentInsetRight2);
        if (s(this.r)) {
        }
        if (s(this.e)) {
        }
        s = s(this.b);
        s2 = s(this.c);
        if (s) {
        }
        if (s2) {
        }
        if (s) {
        }
        if (!s2) {
        }
        jve jveVar42 = (jve) esVar.getLayoutParams();
        jve jveVar52 = (jve) esVar2.getLayoutParams();
        int i282 = i7;
        if (s) {
        }
        i14 = this.Q & ex7.w1;
        int i292 = max6;
        if (i14 != 48) {
        }
        if (z2) {
        }
        ArrayList arrayList22 = this.a0;
        a(3, arrayList22);
        size = arrayList22.size();
        i8 = max6;
        while (i9 < size) {
        }
        a(5, arrayList22);
        size2 = arrayList22.size();
        while (i10 < size2) {
        }
        a(1, arrayList22);
        int i2022 = iArr[0];
        int i2122 = iArr[1];
        size3 = arrayList22.size();
        int i2222 = i2022;
        i11 = 0;
        int i2322 = 0;
        while (i11 < size3) {
        }
        i13 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (i2322 / 2);
        int i2722 = i2322 + i13;
        if (i13 >= i8) {
        }
        size4 = arrayList22.size();
        while (i12 < size4) {
        }
        arrayList22.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean a = akf.a(this);
        int i10 = !a ? 1 : 0;
        int i11 = 0;
        if (s(this.d)) {
            r(this.d, i, 0, i2, this.I);
            i3 = k(this.d) + this.d.getMeasuredWidth();
            i4 = Math.max(0, l(this.d) + this.d.getMeasuredHeight());
            i5 = View.combineMeasuredStates(0, this.d.getMeasuredState());
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (s(this.n)) {
            r(this.n, i, 0, i2, this.I);
            i3 = k(this.n) + this.n.getMeasuredWidth();
            i4 = Math.max(i4, l(this.n) + this.n.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.n.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i3);
        int max2 = Math.max(0, currentContentInsetStart - i3);
        int[] iArr = this.c0;
        iArr[a ? 1 : 0] = max2;
        if (s(this.a)) {
            r(this.a, i, max, i2, this.I);
            i6 = k(this.a) + this.a.getMeasuredWidth();
            i4 = Math.max(i4, l(this.a) + this.a.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.a.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i6);
        iArr[i10] = Math.max(0, currentContentInsetEnd - i6);
        if (s(this.r)) {
            max3 += q(this.r, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, l(this.r) + this.r.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.r.getMeasuredState());
        }
        if (s(this.e)) {
            max3 += q(this.e, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, l(this.e) + this.e.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((jve) childAt.getLayoutParams()).b == 0 && s(childAt)) {
                max3 += q(childAt, i, max3, i2, 0, iArr);
                int max4 = Math.max(i4, l(childAt) + childAt.getMeasuredHeight());
                i5 = View.combineMeasuredStates(i5, childAt.getMeasuredState());
                i4 = max4;
            } else {
                max3 = max3;
            }
        }
        int i13 = max3;
        int i14 = this.L + this.M;
        int i15 = this.J + this.K;
        if (s(this.b)) {
            q(this.b, i, i13 + i15, i2, i14, iArr);
            int k = k(this.b) + this.b.getMeasuredWidth();
            i7 = l(this.b) + this.b.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i5, this.b.getMeasuredState());
            i9 = k;
        } else {
            i7 = 0;
            i8 = i5;
            i9 = 0;
        }
        if (s(this.c)) {
            i9 = Math.max(i9, q(this.c, i, i13 + i15, i2, i14 + i7, iArr));
            i7 += l(this.c) + this.c.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i8, this.c.getMeasuredState());
        }
        int max5 = Math.max(i4, i7);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i13 + i9;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & i8);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, i8 << 16);
        if (this.j0) {
            int childCount2 = getChildCount();
            for (int i16 = 0; i16 < childCount2; i16++) {
                View childAt2 = getChildAt(i16);
                if (!s(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i11);
        }
        i11 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof lve)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        lve lveVar = (lve) parcelable;
        super.onRestoreInstanceState(lveVar.a);
        ActionMenuView actionMenuView = this.a;
        p97 p97Var = actionMenuView != null ? actionMenuView.J : null;
        int i = lveVar.c;
        if (i != 0 && this.i0 != null && p97Var != null && (findItem = p97Var.findItem(i)) != null) {
            findItem.expandActionView();
        }
        if (lveVar.d) {
            oca ocaVar = this.n0;
            removeCallbacks(ocaVar);
            post(ocaVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        h0a h0aVar = this.N;
        boolean z = i == 1;
        if (z == h0aVar.g) {
            return;
        }
        h0aVar.g = z;
        if (!h0aVar.h) {
            h0aVar.a = h0aVar.e;
            h0aVar.b = h0aVar.f;
            return;
        }
        if (z) {
            int i2 = h0aVar.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = h0aVar.e;
            }
            h0aVar.a = i2;
            int i3 = h0aVar.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = h0aVar.f;
            }
            h0aVar.b = i3;
            return;
        }
        int i4 = h0aVar.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = h0aVar.e;
        }
        h0aVar.a = i4;
        int i5 = h0aVar.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = h0aVar.f;
        }
        h0aVar.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        c9 c9Var;
        t97 t97Var;
        lve lveVar = new lve(super.onSaveInstanceState());
        ive iveVar = this.i0;
        if (iveVar != null && (t97Var = iveVar.b) != null) {
            lveVar.c = t97Var.a;
        }
        ActionMenuView actionMenuView = this.a;
        lveVar.d = (actionMenuView == null || (c9Var = actionMenuView.N) == null || !c9Var.g()) ? false : true;
        return lveVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.V = false;
        }
        if (!this.V) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.V = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.V = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        jve jveVar = (jve) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) jveVar).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int j = j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, j, max, view.getMeasuredHeight() + j);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) jveVar).leftMargin);
    }

    public final int q(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void r(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, TLObject.FLAG_30);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean s(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            t();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        vq vqVar = this.n;
        if (vqVar != null) {
            vqVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.n.setImageDrawable(drawable);
        } else {
            vq vqVar = this.n;
            if (vqVar != null) {
                vqVar.setImageDrawable(this.f);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.j0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = TLObject.FLAG_31;
        }
        if (i != this.P) {
            this.P = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = TLObject.FLAG_31;
        }
        if (i != this.O) {
            this.O = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        xq xqVar = this.e;
        if (drawable != null) {
            if (xqVar == null) {
                xqVar = new xq(getContext(), null, 0);
                this.e = xqVar;
            }
            if (!n(xqVar)) {
                b(this.e, true);
            }
        } else if (xqVar != null && n(xqVar)) {
            removeView(this.e);
            this.b0.remove(this.e);
        }
        xq xqVar2 = this.e;
        if (xqVar2 != null) {
            xqVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.e == null) {
            this.e = new xq(getContext(), null, 0);
        }
        xq xqVar = this.e;
        if (xqVar != null) {
            xqVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        vq vqVar = this.d;
        if (vqVar != null) {
            vqVar.setContentDescription(charSequence);
            g4i.a(this.d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.d)) {
                b(this.d, true);
            }
        } else {
            vq vqVar = this.d;
            if (vqVar != null && n(vqVar)) {
                removeView(this.d);
                this.b0.remove(this.d);
            }
        }
        vq vqVar2 = this.d;
        if (vqVar2 != null) {
            vqVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.d.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.w != i) {
            this.w = i;
            if (i == 0) {
                this.s = getContext();
            } else {
                this.s = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        es esVar = this.c;
        if (!isEmpty) {
            if (esVar == null) {
                Context context = getContext();
                es esVar2 = new es(context, null);
                this.c = esVar2;
                esVar2.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.y;
                if (i != 0) {
                    this.c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.U;
                if (colorStateList != null) {
                    this.c.setTextColor(colorStateList);
                }
            }
            if (!n(this.c)) {
                b(this.c, true);
            }
        } else if (esVar != null && n(esVar)) {
            removeView(this.c);
            this.b0.remove(this.c);
        }
        es esVar3 = this.c;
        if (esVar3 != null) {
            esVar3.setText(charSequence);
        }
        this.S = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.U = colorStateList;
        es esVar = this.c;
        if (esVar != null) {
            esVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        es esVar = this.b;
        if (!isEmpty) {
            if (esVar == null) {
                Context context = getContext();
                es esVar2 = new es(context, null);
                this.b = esVar2;
                esVar2.setSingleLine();
                this.b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.x;
                if (i != 0) {
                    this.b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.T;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
            }
            if (!n(this.b)) {
                b(this.b, true);
            }
        } else if (esVar != null && n(esVar)) {
            removeView(this.b);
            this.b0.remove(this.b);
        }
        es esVar3 = this.b;
        if (esVar3 != null) {
            esVar3.setText(charSequence);
        }
        this.R = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.M = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.K = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.J = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.L = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.T = colorStateList;
        es esVar = this.b;
        if (esVar != null) {
            esVar.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        boolean z;
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        OnBackInvokedDispatcher a = hve.a(this);
        ive iveVar = this.i0;
        byte b = 0;
        if (iveVar != null && iveVar.b != null && a != null) {
            WeakHashMap weakHashMap = cif.a;
            if (isAttachedToWindow() && this.m0) {
                z = true;
                OnBackInvokedDispatcher onBackInvokedDispatcher = this.l0;
                if (z) {
                    if (onBackInvokedDispatcher != null) {
                        hve.d(onBackInvokedDispatcher, this.k0);
                        this.l0 = null;
                        return;
                    }
                    return;
                }
                if (onBackInvokedDispatcher == null) {
                    OnBackInvokedCallback onBackInvokedCallback = this.k0;
                    if (onBackInvokedCallback == null) {
                        onBackInvokedCallback = hve.b(new gve(this, b));
                        this.k0 = onBackInvokedCallback;
                    }
                    hve.c(a, onBackInvokedCallback);
                    this.l0 = a;
                    return;
                }
                return;
            }
        }
        z = false;
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.l0;
        if (z) {
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(wsg.a(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setOnMenuItemClickListener(kve kveVar) {
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(wsg.a(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(wsg.a(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}
