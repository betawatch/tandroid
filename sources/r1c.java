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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class r1c {
    public static final q1c a = new q1c();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        l(editTextBoldCursor, 34, i, k0cVar);
    }

    public static void B(View view, Drawable drawable, n1c n1cVar, k0c k0cVar) {
        view.setBackground(drawable);
        j(view, drawable, n1cVar, null, k0cVar);
    }

    public static void C(TextView textView, int i, k0c k0cVar) {
        n(textView, 3, i, -1, 0, 0.0f, k0cVar);
    }

    public static void D(TextView textView, int i, k0c k0cVar) {
        n(textView, 1, i, -1, 0, 0.0f, k0cVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, k0c k0cVar) {
        editTextBoldCursor.v(p0c.u0(i, k0cVar), p0c.u0(i2, k0cVar), p0c.u0(i3, k0cVar));
        T(editTextBoldCursor, 31, i, k0cVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, k0cVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, k0cVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, k0c k0cVar) {
        n(textView, 2, i, -1, 0, 0.0f, k0cVar);
    }

    public static void H(RecyclerView recyclerView, int i, k0c k0cVar) {
        l(recyclerView, 21, i, k0cVar);
    }

    public static void I(int i, rf5 rf5Var) {
        l(rf5Var, 20, i, null);
    }

    public static void J(bi9 bi9Var, int i, k0c k0cVar) {
        l(bi9Var, 20, i, k0cVar);
    }

    public static n1c K(float f, int i) {
        return new n1c(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static q1c L(boolean z, int i, HashSet hashSet) {
        q1c q1cVar = a;
        if (q1cVar.e) {
            q1cVar = new q1c();
        }
        q1cVar.e = true;
        q1cVar.b = z;
        q1cVar.c = i;
        q1cVar.d = hashSet;
        q1cVar.a.clear();
        return q1cVar;
    }

    public static n1c M(int i) {
        return new n1c(i, -1, 0.0f, 0);
    }

    public static l1c N(View view, int i, int i2, int i3, int i4, float f, k0c k0cVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        l1c[] l1cVarArr = o(view, true).a;
        l1c l1cVar = l1cVarArr[i];
        if (l1cVar == null) {
            l1cVar = new l1c();
            l1cVarArr[i] = l1cVar;
        }
        l1c l1cVar2 = l1cVar;
        l1cVar2.c(i2, i3, i4, f, k0cVar);
        l1cVar2.g = i5;
        l1cVar2.i = porterDuffColorFilter;
        return l1cVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, k0c k0cVar) {
        radioButton.b(p0c.u0(i, k0cVar), p0c.u0(i2, k0cVar));
        l(radioButton, 23, i, k0cVar);
        l(radioButton, 24, i2, k0cVar);
    }

    public static int P(int i, int i2, int i3, float f, k0c k0cVar) {
        int u0 = p0c.u0(i, k0cVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : g0c.b(u0) : p0c.s(u0, p0c.u0(i2, k0cVar)) : fp2.f(f, u0, p0c.u0(i2, k0cVar)) : p0c.p1(f, u0) : fp2.p(u0, (int) f);
    }

    public static void Q(View view, tx9 tx9Var, n1c n1cVar, n1c n1cVar2) {
        R(view, tx9Var, n1cVar, n1cVar2, null);
    }

    public static void R(View view, Drawable drawable, n1c n1cVar, n1c n1cVar2, k0c k0cVar) {
        view.setBackground(drawable);
        j(view, drawable, n1cVar, n1cVar2, k0cVar);
    }

    public static void S(View view, l1c l1cVar, int i) {
        byte b2 = l1cVar.l;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    ((a) view).K(i, b2 == 2);
                    break;
                }
                break;
            case 3:
            case 4:
                if (view instanceof a) {
                    ((a) view).J(i, b2 == 4);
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
                        if (view instanceof bi9) {
                            ((bi9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = l1cVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != l1cVar.g) {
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
                                case xw7.S /* 30 */:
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

    public static l1c T(View view, int i, int i2, k0c k0cVar) {
        l1c w = w(i, view);
        w.c(i2, -1, 0, 0.0f, k0cVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, k0c k0cVar) {
        m(joVar, i, -1, 0, 0.0f, k0cVar);
    }

    public static void V(xxa xxaVar, int i) {
        W(xxaVar, i, null);
    }

    public static void W(xxa xxaVar, int i, k0c k0cVar) {
        m(xxaVar, i, -1, 0, 0.0f, k0cVar);
    }

    public static void X(TextView textView, int i, k0c k0cVar) {
        m(textView, i, -1, 0, 0.0f, k0cVar);
    }

    public static void Y(TextView textView, n1c n1cVar, k0c k0cVar) {
        m(textView, n1cVar.a, n1cVar.b, n1cVar.c, n1cVar.d, k0cVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable W0 = p0c.W0(context, i, p0c.u0(i2, null));
        view.setBackground(W0);
        if (W0 == null) {
            return;
        }
        l1c T = T(view, 22, i2, null);
        T.j = new WeakReference(W0);
        T.g = p0c.v0(null, i2, false);
    }

    public static void a(a aVar, int i, k0c k0cVar, boolean z) {
        l(aVar, z ? 4 : 3, i, k0cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(View view) {
        int i;
        int e;
        int b2;
        boolean z;
        int b3;
        int textColor;
        int currentTextColor;
        int currentHintTextColor;
        int defaultColor;
        int color;
        a aVar;
        u5 u5Var;
        m1c o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                l1c l1cVar = o.a[i2];
                if (l1cVar != null && !l1cVar.a()) {
                    int b4 = l1cVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == l1cVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                l1cVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == l1cVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                l1cVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == l1cVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                l1cVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == l1cVar.i) {
                                    if (b4 != l1cVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, l1cVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        l1cVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            l1cVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != l1cVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        l1cVar.g = b4;
                                    }
                                }
                            }
                            if ((view instanceof s6) && (aVar = ((s6) view).b) != null && aVar.M0 && (u5Var = aVar.G) != null && u5Var == view) {
                                color = u5Var == view ? aVar.x : 0;
                            } else {
                                Drawable background = view.getBackground();
                                if (background instanceof ColorDrawable) {
                                    color = ((ColorDrawable) background).getColor();
                                }
                            }
                            if (color != l1cVar.g) {
                            }
                            if (color != b4) {
                            }
                            l1cVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == l1cVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            l1cVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof xxa;
                        if (z2) {
                            textColor = ((xxa) view).getTextColor();
                        } else if (view instanceof jo) {
                            textColor = ((jo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (l1cVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((xxa) view).setTextColor(b4);
                                } else {
                                    ((jo) view).setTextColor(b4);
                                }
                            }
                            l1cVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    l1c l1cVar2 = (l1c) o.b.get(i4);
                    Drawable drawable = (Drawable) l1cVar2.j.get();
                    if (drawable == null || l1cVar2.a() || (!(l1cVar2.k || drawable.getColorFilter() == l1cVar2.i) || (b3 = l1cVar2.b()) == l1cVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, l1cVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        l1cVar2.i = porterDuffColorFilter2;
                        l1cVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                l1c l1cVar3 = o.e;
                if (l1cVar3 != null && !l1cVar3.a()) {
                    int b5 = l1cVar3.b();
                    int t = t(o.d);
                    if (t == l1cVar3.g || t == b5) {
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
                        l1cVar3.g = b5;
                    }
                }
                l1c l1cVar4 = o.f;
                if (l1cVar4 != null && !l1cVar4.a() && (o.d instanceof RippleDrawable) && (b2 = l1cVar4.b()) != l1cVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    l1cVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    l1c l1cVar5 = (l1c) o.c.get(i5);
                    if (!l1cVar5.a()) {
                        int b6 = l1cVar5.b();
                        if (l1cVar5.m) {
                            byte b7 = l1cVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        e = ((a) view).s0;
                                        break;
                                    } else {
                                        i = l1cVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        e = ((a) view).t0;
                                        break;
                                    } else {
                                        i = l1cVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        e = ((a) view).q0;
                                        break;
                                    } else {
                                        i = l1cVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        e = ((a) view).r0;
                                        break;
                                    } else {
                                        i = l1cVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        e = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = l1cVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        e = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = l1cVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof bi9) {
                                                e = ((bi9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = l1cVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                e = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = l1cVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = l1cVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = l1cVar5.g;
                                                e = ~i;
                                                break;
                                            } else {
                                                e = l1cVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = l1cVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = l1cVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case xw7.S /* 30 */:
                                                        e = editTextBoldCursor.getCursorColor();
                                                        break;
                                                    case 31:
                                                        e = editTextBoldCursor.getLineColor();
                                                        break;
                                                    case 32:
                                                        e = editTextBoldCursor.getActiveLineColor();
                                                        break;
                                                    case 33:
                                                        e = editTextBoldCursor.getErrorLineColor();
                                                        break;
                                                    case 34:
                                                        e = editTextBoldCursor.getHintColor();
                                                        break;
                                                    case 35:
                                                        e = editTextBoldCursor.getHeaderHintColor();
                                                        break;
                                                    case 36:
                                                        e = editTextBoldCursor.getHandlesColor();
                                                        break;
                                                }
                                            }
                                            i = l1cVar5.g;
                                            e = ~i;
                                            break;
                                    }
                            }
                            if (e != l1cVar5.g || e == b6) {
                                if (e != b6) {
                                    if (l1cVar5.m) {
                                        S(view, l1cVar5, b6);
                                    } else {
                                        p1c p1cVar = l1cVar5.o;
                                        if (p1cVar != null) {
                                            p1cVar.d(b6, view);
                                        }
                                    }
                                }
                                l1cVar5.g = b6;
                            }
                        } else {
                            o1c o1cVar = l1cVar5.n;
                            if (o1cVar != null) {
                                e = o1cVar.e(view);
                                if (e != l1cVar5.g) {
                                }
                                if (e != b6) {
                                }
                                l1cVar5.g = b6;
                            } else {
                                i = l1cVar5.g;
                                e = ~i;
                                if (e != l1cVar5.g) {
                                }
                                if (e != b6) {
                                }
                                l1cVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, k0c k0cVar, boolean z) {
        l(aVar, z ? 2 : 1, i, k0cVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        q1c L = L(z, 0, null);
        try {
            List j = bm.j();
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

    public static void c(bf5 bf5Var, int i) {
        l(bf5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        q1c L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, k0c k0cVar) {
        l(aVar, 5, i, k0cVar);
    }

    public static n1c e(int i) {
        return new n1c(i, -1, 0.0f, 5);
    }

    public static void f(l1c l1cVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(l1cVar.a));
        int i = l1cVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static n1c g(int i, int i2) {
        return new n1c(i, -1, i2, 1);
    }

    public static void h(int i, k0c k0cVar, View view) {
        int P = P(i, -1, 0, 0.0f, k0cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, k0cVar, P, null);
    }

    public static void i(View view, n1c n1cVar, k0c k0cVar) {
        int i = n1cVar.a;
        int i2 = n1cVar.b;
        byte b2 = n1cVar.c;
        float f = n1cVar.d;
        int P = P(i, i2, b2, f, k0cVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, k0cVar, P, null);
    }

    public static void j(View view, Drawable drawable, n1c n1cVar, n1c n1cVar2, k0c k0cVar) {
        m1c o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (n1cVar != null) {
                l1c l1cVar = new l1c();
                o.e = l1cVar;
                l1cVar.c(n1cVar.a, n1cVar.b, n1cVar.c, n1cVar.d, k0cVar);
                l1cVar.g = t(drawable);
            }
            if (n1cVar2 != null) {
                l1c l1cVar2 = new l1c();
                o.f = l1cVar2;
                l1cVar2.c(n1cVar2.a, n1cVar2.b, n1cVar2.c, n1cVar2.d, k0cVar);
                l1cVar2.g = l1cVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, k0c k0cVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, k0cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        m1c o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        l1c l1cVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            l1c l1cVar2 = (l1c) o.b.get(size);
            Drawable drawable2 = (Drawable) l1cVar2.j.get();
            if (drawable2 == drawable) {
                l1cVar = l1cVar2;
            } else if (drawable2 == null || (!l1cVar2.k && drawable2.getColorFilter() != l1cVar2.i)) {
                o.b.remove(size);
            }
        }
        if (l1cVar == null) {
            l1cVar = new l1c();
            l1cVar.j = new WeakReference(drawable);
            o.b.add(l1cVar);
        }
        l1c l1cVar3 = l1cVar;
        l1cVar3.c(i, i2, i3, f, k0cVar);
        l1cVar3.g = P;
        l1cVar3.i = porterDuffColorFilter;
        l1cVar3.h = mode;
        l1cVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, k0c k0cVar) {
        l1c T = T(view, i, i2, k0cVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, k0c k0cVar) {
        int P = P(i, i2, i3, f, k0cVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof xxa) {
            ((xxa) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, k0cVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, k0c k0cVar) {
        int P = P(i2, i3, i4, f, k0cVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, k0cVar, P, null);
    }

    public static m1c o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof m1c) {
            return (m1c) tag;
        }
        if (!z) {
            return null;
        }
        m1c m1cVar = new m1c();
        view.setTag(R.id.theme_bind, m1cVar);
        return m1cVar;
    }

    public static n1c p(int i, int i2) {
        return new n1c(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        q1c L = L(true, 1, hashSet);
        try {
            List j = bm.j();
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

    public static void s(ImageView imageView, int i, k0c k0cVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, k0cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, k0cVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        l(editTextBoldCursor, 30, i, k0cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static l1c w(int i, View view) {
        m1c o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((l1c) o.c.get(i2)).l == i) {
                return (l1c) o.c.get(i2);
            }
        }
        l1c l1cVar = new l1c();
        l1cVar.l = i;
        o.c.add(l1cVar);
        return l1cVar;
    }

    public static void x(View view, Drawable drawable, int i, k0c k0cVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, k0cVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        l(editTextBoldCursor, 36, i, k0cVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, k0c k0cVar) {
        l(editTextBoldCursor, 35, i, k0cVar);
    }
}
