// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class bwe {
    public static final awe a = new awe();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, wue wueVar) {
        l(editTextBoldCursor, 34, i, wueVar);
    }

    public static void B(View view, Drawable drawable, xve xveVar, wue wueVar) {
        view.setBackground(drawable);
        j(view, drawable, xveVar, null, wueVar);
    }

    public static void C(TextView textView, int i, wue wueVar) {
        n(textView, 3, i, -1, 0, 0.0f, wueVar);
    }

    public static void D(TextView textView, int i, wue wueVar) {
        n(textView, 1, i, -1, 0, 0.0f, wueVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, wue wueVar) {
        editTextBoldCursor.v(ave.u0(i, wueVar), ave.u0(i2, wueVar), ave.u0(i3, wueVar));
        T(editTextBoldCursor, 31, i, wueVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, wueVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, wueVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, wue wueVar) {
        n(textView, 2, i, -1, 0, 0.0f, wueVar);
    }

    public static void H(RecyclerView recyclerView, int i, wue wueVar) {
        l(recyclerView, 21, i, wueVar);
    }

    public static void I(int i, mx mxVar) {
        l(mxVar, 20, i, null);
    }

    public static void J(rb9 rb9Var, int i, wue wueVar) {
        l(rb9Var, 20, i, wueVar);
    }

    public static xve K(float f, int i) {
        return new xve(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static awe L(boolean z, int i, HashSet hashSet) {
        awe aweVar = a;
        if (aweVar.e) {
            aweVar = new awe();
        }
        aweVar.e = true;
        aweVar.b = z;
        aweVar.c = i;
        aweVar.d = hashSet;
        aweVar.a.clear();
        return aweVar;
    }

    public static xve M(int i) {
        return new xve(i, -1, 0.0f, 0);
    }

    public static vve N(View view, int i, int i2, int i3, int i4, float f, wue wueVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        vve[] vveVarArr = o(view, true).a;
        vve vveVar = vveVarArr[i];
        if (vveVar == null) {
            vveVar = new vve();
            vveVarArr[i] = vveVar;
        }
        vve vveVar2 = vveVar;
        vveVar2.c(i2, i3, i4, f, wueVar);
        vveVar2.g = i5;
        vveVar2.i = porterDuffColorFilter;
        return vveVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, wue wueVar) {
        radioButton.b(ave.u0(i, wueVar), ave.u0(i2, wueVar));
        l(radioButton, 23, i, wueVar);
        l(radioButton, 24, i2, wueVar);
    }

    public static int P(int i, int i2, int i3, float f, wue wueVar) {
        int u0 = ave.u0(i, wueVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : sue.b(u0) : ave.s(u0, ave.u0(i2, wueVar)) : en2.f(f, u0, ave.u0(i2, wueVar)) : ave.q1(f, u0) : en2.p(u0, (int) f);
    }

    public static void Q(View view, rq9 rq9Var, xve xveVar, xve xveVar2) {
        R(view, rq9Var, xveVar, xveVar2, null);
    }

    public static void R(View view, Drawable drawable, xve xveVar, xve xveVar2, wue wueVar) {
        view.setBackground(drawable);
        j(view, drawable, xveVar, xveVar2, wueVar);
    }

    public static void S(View view, vve vveVar, int i) {
        byte b2 = vveVar.l;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    ((a) view).L(i, b2 == 2);
                    break;
                }
                break;
            case 3:
            case 4:
                if (view instanceof a) {
                    ((a) view).K(i, b2 == 4);
                    break;
                }
                break;
            case 5:
                if (view instanceof a) {
                    ((a) view).setTitleColor(i);
                    break;
                }
                break;
            case 6:
                if (view instanceof a) {
                    ((a) view).setSubtitleColor(i);
                    break;
                }
                break;
            default:
                switch (b2) {
                    case 20:
                        if (view instanceof rb9) {
                            ((rb9) view).setSelectorDrawableColor(i);
                            break;
                        }
                        break;
                    case 21:
                        if (view instanceof RecyclerView) {
                            ((RecyclerView) view).setGlowColor(i);
                            break;
                        }
                        break;
                    case 22:
                        WeakReference weakReference = vveVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != vveVar.g) {
                            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                            view.invalidate();
                            break;
                        }
                        break;
                    case 23:
                        if (view instanceof RadioButton) {
                            ((RadioButton) view).setBackgroundColor(i);
                            break;
                        }
                        break;
                    case 24:
                        if (view instanceof RadioButton) {
                            ((RadioButton) view).setCheckedColor(i);
                            break;
                        }
                        break;
                    default:
                        if (view instanceof EditTextBoldCursor) {
                            EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                            switch (b2) {
                                case ws7.S /* 30 */:
                                    editTextBoldCursor.setCursorColor(i);
                                    break;
                                case 31:
                                    editTextBoldCursor.setLineColor(i);
                                    break;
                                case 32:
                                    editTextBoldCursor.setActiveLineColor(i);
                                    break;
                                case 33:
                                    editTextBoldCursor.setErrorLineColor(i);
                                    break;
                                case 34:
                                    editTextBoldCursor.setHintColor(i);
                                    break;
                                case 35:
                                    editTextBoldCursor.setHeaderHintColor(i);
                                    break;
                                case 36:
                                    editTextBoldCursor.setHandlesColor(i);
                                    break;
                            }
                        }
                        break;
                }
        }
    }

    public static vve T(View view, int i, int i2, wue wueVar) {
        vve w = w(i, view);
        w.c(i2, -1, 0, 0.0f, wueVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(xo xoVar, int i, wue wueVar) {
        m(xoVar, i, -1, 0, 0.0f, wueVar);
    }

    public static void V(kpa kpaVar, int i) {
        W(kpaVar, i, null);
    }

    public static void W(kpa kpaVar, int i, wue wueVar) {
        m(kpaVar, i, -1, 0, 0.0f, wueVar);
    }

    public static void X(TextView textView, int i, wue wueVar) {
        m(textView, i, -1, 0, 0.0f, wueVar);
    }

    public static void Y(TextView textView, xve xveVar, wue wueVar) {
        m(textView, xveVar.a, xveVar.b, xveVar.c, xveVar.d, wueVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = ave.X0(context, i, ave.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        vve T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = ave.v0(null, i2, false);
    }

    public static void a(a aVar, int i, wue wueVar, boolean z) {
        l(aVar, z ? 4 : 3, i, wueVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(View view) {
        int i;
        int f;
        int b2;
        boolean z;
        int b3;
        int textColor;
        int currentTextColor;
        int currentHintTextColor;
        int defaultColor;
        int color;
        a aVar;
        v5 v5Var;
        wve o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                vve vveVar = o.a[i2];
                if (vveVar != null && !vveVar.a()) {
                    int b4 = vveVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == vveVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                vveVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == vveVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                vveVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == vveVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                vveVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == vveVar.i) {
                                    if (b4 != vveVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, vveVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        vveVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            vveVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.P0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != vveVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        vveVar.g = b4;
                                    }
                                }
                            }
                            if ((view instanceof t6) && (aVar = ((t6) view).b) != null && aVar.P0 && (v5Var = aVar.J) != null && v5Var == view) {
                                color = v5Var == view ? aVar.x : 0;
                            } else {
                                Drawable background = view.getBackground();
                                if (background instanceof ColorDrawable) {
                                    color = ((ColorDrawable) background).getColor();
                                }
                            }
                            if (color != vveVar.g) {
                            }
                            if (color != b4) {
                            }
                            vveVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == vveVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            vveVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof kpa;
                        if (z2) {
                            textColor = ((kpa) view).getTextColor();
                        } else if (view instanceof xo) {
                            textColor = ((xo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (vveVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((kpa) view).setTextColor(b4);
                                } else {
                                    ((xo) view).setTextColor(b4);
                                }
                            }
                            vveVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    vve vveVar2 = (vve) o.b.get(i4);
                    Drawable drawable = (Drawable) vveVar2.j.get();
                    if (drawable == null || vveVar2.a() || (!(vveVar2.k || drawable.getColorFilter() == vveVar2.i) || (b3 = vveVar2.b()) == vveVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, vveVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        vveVar2.i = porterDuffColorFilter2;
                        vveVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                vve vveVar3 = o.e;
                if (vveVar3 != null && !vveVar3.a()) {
                    int b5 = vveVar3.b();
                    int t = t(o.d);
                    if (t == vveVar3.g || t == b5) {
                        if (t != b5) {
                            Drawable drawable2 = o.d;
                            Drawable drawable3 = drawable2 instanceof InsetDrawable ? ((InsetDrawable) drawable2).getDrawable() : drawable2;
                            if (drawable3 instanceof RippleDrawable) {
                                RippleDrawable rippleDrawable = (RippleDrawable) drawable3;
                                drawable3 = (rippleDrawable.getNumberOfLayers() <= 0 || rippleDrawable.getId(0) == 16908334) ? null : rippleDrawable.getDrawable(0);
                            }
                            if (drawable3 instanceof ShapeDrawable) {
                                ((ShapeDrawable) drawable3).getPaint().setColor(b5);
                                drawable2.invalidateSelf();
                            } else if (drawable3 instanceof ColorDrawable) {
                                ((ColorDrawable) drawable3).setColor(b5);
                            }
                        }
                        vveVar3.g = b5;
                    }
                }
                vve vveVar4 = o.f;
                if (vveVar4 != null && !vveVar4.a() && (o.d instanceof RippleDrawable) && (b2 = vveVar4.b()) != vveVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    vveVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    vve vveVar5 = (vve) o.c.get(i5);
                    if (!vveVar5.a()) {
                        int b6 = vveVar5.b();
                        if (vveVar5.m) {
                            byte b7 = vveVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        f = ((a) view).v0;
                                        break;
                                    } else {
                                        i = vveVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        f = ((a) view).w0;
                                        break;
                                    } else {
                                        i = vveVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        f = ((a) view).t0;
                                        break;
                                    } else {
                                        i = vveVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        f = ((a) view).u0;
                                        break;
                                    } else {
                                        i = vveVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        f = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = vveVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        f = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = vveVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof rb9) {
                                                f = ((rb9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = vveVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                f = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = vveVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = vveVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = vveVar5.g;
                                                f = ~i;
                                                break;
                                            } else {
                                                f = vveVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = vveVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = vveVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case ws7.S /* 30 */:
                                                        f = editTextBoldCursor.getCursorColor();
                                                        break;
                                                    case 31:
                                                        f = editTextBoldCursor.getLineColor();
                                                        break;
                                                    case 32:
                                                        f = editTextBoldCursor.getActiveLineColor();
                                                        break;
                                                    case 33:
                                                        f = editTextBoldCursor.getErrorLineColor();
                                                        break;
                                                    case 34:
                                                        f = editTextBoldCursor.getHintColor();
                                                        break;
                                                    case 35:
                                                        f = editTextBoldCursor.getHeaderHintColor();
                                                        break;
                                                    case 36:
                                                        f = editTextBoldCursor.getHandlesColor();
                                                        break;
                                                }
                                            }
                                            i = vveVar5.g;
                                            f = ~i;
                                            break;
                                    }
                            }
                            if (f != vveVar5.g || f == b6) {
                                if (f != b6) {
                                    if (vveVar5.m) {
                                        S(view, vveVar5, b6);
                                    } else {
                                        zve zveVar = vveVar5.o;
                                        if (zveVar != null) {
                                            zveVar.b(b6, view);
                                        }
                                    }
                                }
                                vveVar5.g = b6;
                            }
                        } else {
                            yve yveVar = vveVar5.n;
                            if (yveVar != null) {
                                f = yveVar.f(view);
                                if (f != vveVar5.g) {
                                }
                                if (f != b6) {
                                }
                                vveVar5.g = b6;
                            } else {
                                i = vveVar5.g;
                                f = ~i;
                                if (f != vveVar5.g) {
                                }
                                if (f != b6) {
                                }
                                vveVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, wue wueVar, boolean z) {
        l(aVar, z ? 2 : 1, i, wueVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        awe L = L(z, 0, null);
        try {
            List j = pm.j();
            if (j == null) {
                j = new ArrayList();
            }
            for (int i = 0; i < j.size(); i++) {
                L.b((View) j.get(i));
            }
            L.b(actionBarLayout);
        } finally {
            L.a();
        }
    }

    public static void c(pz0 pz0Var, int i) {
        l(pz0Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        awe L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, wue wueVar) {
        l(aVar, 5, i, wueVar);
    }

    public static xve e(int i) {
        return new xve(i, -1, 0.0f, 5);
    }

    public static void f(vve vveVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(vveVar.a));
        int i = vveVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static xve g(int i, int i2) {
        return new xve(i, -1, i2, 1);
    }

    public static void h(int i, wue wueVar, View view) {
        int P = P(i, -1, 0, 0.0f, wueVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, wueVar, P, null);
    }

    public static void i(View view, xve xveVar, wue wueVar) {
        int i = xveVar.a;
        int i2 = xveVar.b;
        byte b2 = xveVar.c;
        float f = xveVar.d;
        int P = P(i, i2, b2, f, wueVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, wueVar, P, null);
    }

    public static void j(View view, Drawable drawable, xve xveVar, xve xveVar2, wue wueVar) {
        wve o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (xveVar != null) {
                vve vveVar = new vve();
                o.e = vveVar;
                vveVar.c(xveVar.a, xveVar.b, xveVar.c, xveVar.d, wueVar);
                vveVar.g = t(drawable);
            }
            if (xveVar2 != null) {
                vve vveVar2 = new vve();
                o.f = vveVar2;
                vveVar2.c(xveVar2.a, xveVar2.b, xveVar2.c, xveVar2.d, wueVar);
                vveVar2.g = vveVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, wue wueVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, wueVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        wve o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        vve vveVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vve vveVar2 = (vve) o.b.get(size);
            Drawable drawable2 = (Drawable) vveVar2.j.get();
            if (drawable2 == drawable) {
                vveVar = vveVar2;
            } else if (drawable2 == null || (!vveVar2.k && drawable2.getColorFilter() != vveVar2.i)) {
                o.b.remove(size);
            }
        }
        if (vveVar == null) {
            vveVar = new vve();
            vveVar.j = new WeakReference(drawable);
            o.b.add(vveVar);
        }
        vve vveVar3 = vveVar;
        vveVar3.c(i, i2, i3, f, wueVar);
        vveVar3.g = P;
        vveVar3.i = porterDuffColorFilter;
        vveVar3.h = mode;
        vveVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, wue wueVar) {
        vve T = T(view, i, i2, wueVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, wue wueVar) {
        int P = P(i, i2, i3, f, wueVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof kpa) {
            ((kpa) view).setTextColor(P);
        } else {
            ((xo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, wueVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, wue wueVar) {
        int P = P(i2, i3, i4, f, wueVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, wueVar, P, null);
    }

    public static wve o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof wve) {
            return (wve) tag;
        }
        if (!z) {
            return null;
        }
        wve wveVar = new wve();
        view.setTag(R.id.theme_bind, wveVar);
        return wveVar;
    }

    public static xve p(int i, int i2) {
        return new xve(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        awe L = L(true, 1, hashSet);
        try {
            List j = pm.j();
            if (j == null) {
                j = new ArrayList();
            }
            for (int i = 0; i < j.size(); i++) {
                L.b((View) j.get(i));
            }
            return hashSet;
        } finally {
            L.a();
        }
    }

    public static void s(ImageView imageView, int i, wue wueVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, wueVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, wueVar, P, porterDuffColorFilter).h = mode;
    }

    public static int t(Drawable drawable) {
        if (drawable instanceof InsetDrawable) {
            drawable = ((InsetDrawable) drawable).getDrawable();
        }
        if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            drawable = (rippleDrawable.getNumberOfLayers() <= 0 || rippleDrawable.getId(0) == 16908334) ? null : rippleDrawable.getDrawable(0);
        }
        if (drawable instanceof ShapeDrawable) {
            return ((ShapeDrawable) drawable).getPaint().getColor();
        }
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    public static void u(EditTextBoldCursor editTextBoldCursor, int i) {
        v(editTextBoldCursor, i, null);
    }

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, wue wueVar) {
        l(editTextBoldCursor, 30, i, wueVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static vve w(int i, View view) {
        wve o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((vve) o.c.get(i2)).l == i) {
                return (vve) o.c.get(i2);
            }
        }
        vve vveVar = new vve();
        vveVar.l = i;
        o.c.add(vveVar);
        return vveVar;
    }

    public static void x(View view, Drawable drawable, int i, wue wueVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, wueVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, wue wueVar) {
        l(editTextBoldCursor, 36, i, wueVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, wue wueVar) {
        l(editTextBoldCursor, 35, i, wueVar);
    }
}
