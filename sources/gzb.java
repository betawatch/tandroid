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
import android.view.ViewGroup;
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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class gzb {
    public static final fzb a = new fzb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        l(editTextBoldCursor, 34, i, aybVar);
    }

    public static void B(View view, Drawable drawable, czb czbVar, ayb aybVar) {
        view.setBackground(drawable);
        j(view, drawable, czbVar, null, aybVar);
    }

    public static void C(TextView textView, int i, ayb aybVar) {
        n(textView, 3, i, -1, 0, 0.0f, aybVar);
    }

    public static void D(TextView textView, int i, ayb aybVar) {
        n(textView, 1, i, -1, 0, 0.0f, aybVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, ayb aybVar) {
        editTextBoldCursor.v(eyb.u0(i, aybVar), eyb.u0(i2, aybVar), eyb.u0(i3, aybVar));
        T(editTextBoldCursor, 31, i, aybVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, aybVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, aybVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, ayb aybVar) {
        n(textView, 2, i, -1, 0, 0.0f, aybVar);
    }

    public static void H(RecyclerView recyclerView, int i, ayb aybVar) {
        l(recyclerView, 21, i, aybVar);
    }

    public static void I(int i, ef5 ef5Var) {
        l(ef5Var, 20, i, null);
    }

    public static void J(eg9 eg9Var, int i, ayb aybVar) {
        l(eg9Var, 20, i, aybVar);
    }

    public static czb K(float f, int i) {
        return new czb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static fzb L(boolean z, int i, HashSet hashSet) {
        fzb fzbVar = a;
        if (fzbVar.e) {
            fzbVar = new fzb();
        }
        fzbVar.e = true;
        fzbVar.b = z;
        fzbVar.c = i;
        fzbVar.d = hashSet;
        fzbVar.a.clear();
        return fzbVar;
    }

    public static czb M(int i) {
        return new czb(i, -1, 0.0f, 0);
    }

    public static azb N(View view, int i, int i2, int i3, int i4, float f, ayb aybVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        azb[] azbVarArr = o(view, true).a;
        azb azbVar = azbVarArr[i];
        if (azbVar == null) {
            azbVar = new azb();
            azbVarArr[i] = azbVar;
        }
        azb azbVar2 = azbVar;
        azbVar2.c(i2, i3, i4, f, aybVar);
        azbVar2.g = i5;
        azbVar2.i = porterDuffColorFilter;
        return azbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, ayb aybVar) {
        radioButton.b(eyb.u0(i, aybVar), eyb.u0(i2, aybVar));
        l(radioButton, 23, i, aybVar);
        l(radioButton, 24, i2, aybVar);
    }

    public static int P(int i, int i2, int i3, float f, ayb aybVar) {
        int u0 = eyb.u0(i, aybVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : wxb.b(u0) : eyb.s(u0, eyb.u0(i2, aybVar)) : hp2.f(f, u0, eyb.u0(i2, aybVar)) : eyb.p1(f, u0) : hp2.o(u0, (int) f);
    }

    public static void Q(View view, xv9 xv9Var, czb czbVar, czb czbVar2) {
        R(view, xv9Var, czbVar, czbVar2, null);
    }

    public static void R(View view, Drawable drawable, czb czbVar, czb czbVar2, ayb aybVar) {
        view.setBackground(drawable);
        j(view, drawable, czbVar, czbVar2, aybVar);
    }

    public static void S(View view, azb azbVar, int i) {
        byte b2 = azbVar.l;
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
                        if (view instanceof eg9) {
                            ((eg9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = azbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != azbVar.g) {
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
                                case sv7.S /* 30 */:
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

    public static azb T(View view, int i, int i2, ayb aybVar) {
        azb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, aybVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, ayb aybVar) {
        m(joVar, i, -1, 0, 0.0f, aybVar);
    }

    public static void V(wva wvaVar, int i) {
        W(wvaVar, i, null);
    }

    public static void W(wva wvaVar, int i, ayb aybVar) {
        m(wvaVar, i, -1, 0, 0.0f, aybVar);
    }

    public static void X(TextView textView, int i, ayb aybVar) {
        m(textView, i, -1, 0, 0.0f, aybVar);
    }

    public static void Y(TextView textView, czb czbVar, ayb aybVar) {
        m(textView, czbVar.a, czbVar.b, czbVar.c, czbVar.d, aybVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = eyb.V0(context, i, eyb.u0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        azb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = eyb.v0(null, i2, false);
    }

    public static void a(a aVar, int i, ayb aybVar, boolean z) {
        l(aVar, z ? 4 : 3, i, aybVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(View view) {
        int i;
        int g;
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
        bzb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                azb azbVar = o.a[i2];
                if (azbVar != null && !azbVar.a()) {
                    int b4 = azbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == azbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                azbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == azbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                azbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == azbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                azbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == azbVar.i) {
                                    if (b4 != azbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, azbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        azbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            azbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != azbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        azbVar.g = b4;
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
                            if (color != azbVar.g) {
                            }
                            if (color != b4) {
                            }
                            azbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == azbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            azbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof wva;
                        if (z2) {
                            textColor = ((wva) view).getTextColor();
                        } else if (view instanceof jo) {
                            textColor = ((jo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (azbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((wva) view).setTextColor(b4);
                                } else {
                                    ((jo) view).setTextColor(b4);
                                }
                            }
                            azbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    azb azbVar2 = (azb) o.b.get(i4);
                    Drawable drawable = (Drawable) azbVar2.j.get();
                    if (drawable == null || azbVar2.a() || (!(azbVar2.k || drawable.getColorFilter() == azbVar2.i) || (b3 = azbVar2.b()) == azbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, azbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        azbVar2.i = porterDuffColorFilter2;
                        azbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                azb azbVar3 = o.e;
                if (azbVar3 != null && !azbVar3.a()) {
                    int b5 = azbVar3.b();
                    int t = t(o.d);
                    if (t == azbVar3.g || t == b5) {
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
                        azbVar3.g = b5;
                    }
                }
                azb azbVar4 = o.f;
                if (azbVar4 != null && !azbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = azbVar4.b()) != azbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    azbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    azb azbVar5 = (azb) o.c.get(i5);
                    if (!azbVar5.a()) {
                        int b6 = azbVar5.b();
                        if (azbVar5.m) {
                            byte b7 = azbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        g = ((a) view).s0;
                                        break;
                                    } else {
                                        i = azbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        g = ((a) view).t0;
                                        break;
                                    } else {
                                        i = azbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        g = ((a) view).q0;
                                        break;
                                    } else {
                                        i = azbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        g = ((a) view).r0;
                                        break;
                                    } else {
                                        i = azbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        g = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = azbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        g = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = azbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof eg9) {
                                                g = ((eg9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = azbVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                g = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = azbVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = azbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = azbVar5.g;
                                                g = ~i;
                                                break;
                                            } else {
                                                g = azbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                g = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = azbVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                g = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = azbVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case sv7.S /* 30 */:
                                                        g = editTextBoldCursor.getCursorColor();
                                                        break;
                                                    case 31:
                                                        g = editTextBoldCursor.getLineColor();
                                                        break;
                                                    case 32:
                                                        g = editTextBoldCursor.getActiveLineColor();
                                                        break;
                                                    case 33:
                                                        g = editTextBoldCursor.getErrorLineColor();
                                                        break;
                                                    case 34:
                                                        g = editTextBoldCursor.getHintColor();
                                                        break;
                                                    case 35:
                                                        g = editTextBoldCursor.getHeaderHintColor();
                                                        break;
                                                    case 36:
                                                        g = editTextBoldCursor.getHandlesColor();
                                                        break;
                                                }
                                            }
                                            i = azbVar5.g;
                                            g = ~i;
                                            break;
                                    }
                            }
                            if (g != azbVar5.g || g == b6) {
                                if (g != b6) {
                                    if (azbVar5.m) {
                                        S(view, azbVar5, b6);
                                    } else {
                                        ezb ezbVar = azbVar5.o;
                                        if (ezbVar != null) {
                                            ezbVar.e(b6, view);
                                        }
                                    }
                                }
                                azbVar5.g = b6;
                            }
                        } else {
                            dzb dzbVar = azbVar5.n;
                            if (dzbVar != null) {
                                g = dzbVar.g(view);
                                if (g != azbVar5.g) {
                                }
                                if (g != b6) {
                                }
                                azbVar5.g = b6;
                            } else {
                                i = azbVar5.g;
                                g = ~i;
                                if (g != azbVar5.g) {
                                }
                                if (g != b6) {
                                }
                                azbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, ayb aybVar, boolean z) {
        l(aVar, z ? 2 : 1, i, aybVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        fzb L = L(z, 0, null);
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

    public static void c(pe5 pe5Var, int i) {
        l(pe5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        fzb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, ayb aybVar) {
        l(aVar, 5, i, aybVar);
    }

    public static czb e(int i) {
        return new czb(i, -1, 0.0f, 5);
    }

    public static void f(azb azbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(azbVar.a));
        int i = azbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static czb g(int i, int i2) {
        return new czb(i, -1, i2, 1);
    }

    public static void h(int i, ayb aybVar, View view) {
        int P = P(i, -1, 0, 0.0f, aybVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, aybVar, P, null);
    }

    public static void i(View view, czb czbVar, ayb aybVar) {
        int i = czbVar.a;
        int i2 = czbVar.b;
        byte b2 = czbVar.c;
        float f = czbVar.d;
        int P = P(i, i2, b2, f, aybVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, aybVar, P, null);
    }

    public static void j(View view, Drawable drawable, czb czbVar, czb czbVar2, ayb aybVar) {
        bzb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (czbVar != null) {
                azb azbVar = new azb();
                o.e = azbVar;
                azbVar.c(czbVar.a, czbVar.b, czbVar.c, czbVar.d, aybVar);
                azbVar.g = t(drawable);
            }
            if (czbVar2 != null) {
                azb azbVar2 = new azb();
                o.f = azbVar2;
                azbVar2.c(czbVar2.a, czbVar2.b, czbVar2.c, czbVar2.d, aybVar);
                azbVar2.g = azbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, ayb aybVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, aybVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        bzb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        azb azbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            azb azbVar2 = (azb) o.b.get(size);
            Drawable drawable2 = (Drawable) azbVar2.j.get();
            if (drawable2 == drawable) {
                azbVar = azbVar2;
            } else if (drawable2 == null || (!azbVar2.k && drawable2.getColorFilter() != azbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (azbVar == null) {
            azbVar = new azb();
            azbVar.j = new WeakReference(drawable);
            o.b.add(azbVar);
        }
        azb azbVar3 = azbVar;
        azbVar3.c(i, i2, i3, f, aybVar);
        azbVar3.g = P;
        azbVar3.i = porterDuffColorFilter;
        azbVar3.h = mode;
        azbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, ayb aybVar) {
        azb T = T(view, i, i2, aybVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, ayb aybVar) {
        int P = P(i, i2, i3, f, aybVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof wva) {
            ((wva) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, aybVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, ayb aybVar) {
        int P = P(i2, i3, i4, f, aybVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, aybVar, P, null);
    }

    public static bzb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof bzb) {
            return (bzb) tag;
        }
        if (!z) {
            return null;
        }
        bzb bzbVar = new bzb();
        view.setTag(R.id.theme_bind, bzbVar);
        return bzbVar;
    }

    public static czb p(int i, int i2) {
        return new czb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        fzb L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, ayb aybVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, aybVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, aybVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        l(editTextBoldCursor, 30, i, aybVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static azb w(int i, View view) {
        bzb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((azb) o.c.get(i2)).l == i) {
                return (azb) o.c.get(i2);
            }
        }
        azb azbVar = new azb();
        azbVar.l = i;
        o.c.add(azbVar);
        return azbVar;
    }

    public static void x(View view, Drawable drawable, int i, ayb aybVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, aybVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        l(editTextBoldCursor, 36, i, aybVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, ayb aybVar) {
        l(editTextBoldCursor, 35, i, aybVar);
    }
}
