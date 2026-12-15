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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class ezb {
    public static final dzb a = new dzb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        l(editTextBoldCursor, 34, i, yxbVar);
    }

    public static void B(View view, Drawable drawable, azb azbVar, yxb yxbVar) {
        view.setBackground(drawable);
        j(view, drawable, azbVar, null, yxbVar);
    }

    public static void C(TextView textView, int i, yxb yxbVar) {
        n(textView, 3, i, -1, 0, 0.0f, yxbVar);
    }

    public static void D(TextView textView, int i, yxb yxbVar) {
        n(textView, 1, i, -1, 0, 0.0f, yxbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, yxb yxbVar) {
        editTextBoldCursor.v(cyb.u0(i, yxbVar), cyb.u0(i2, yxbVar), cyb.u0(i3, yxbVar));
        T(editTextBoldCursor, 31, i, yxbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, yxbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, yxbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, yxb yxbVar) {
        n(textView, 2, i, -1, 0, 0.0f, yxbVar);
    }

    public static void H(RecyclerView recyclerView, int i, yxb yxbVar) {
        l(recyclerView, 21, i, yxbVar);
    }

    public static void I(int i, df5 df5Var) {
        l(df5Var, 20, i, null);
    }

    public static void J(dg9 dg9Var, int i, yxb yxbVar) {
        l(dg9Var, 20, i, yxbVar);
    }

    public static azb K(float f, int i) {
        return new azb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static dzb L(boolean z, int i, HashSet hashSet) {
        dzb dzbVar = a;
        if (dzbVar.e) {
            dzbVar = new dzb();
        }
        dzbVar.e = true;
        dzbVar.b = z;
        dzbVar.c = i;
        dzbVar.d = hashSet;
        dzbVar.a.clear();
        return dzbVar;
    }

    public static azb M(int i) {
        return new azb(i, -1, 0.0f, 0);
    }

    public static yyb N(View view, int i, int i2, int i3, int i4, float f, yxb yxbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        yyb[] yybVarArr = o(view, true).a;
        yyb yybVar = yybVarArr[i];
        if (yybVar == null) {
            yybVar = new yyb();
            yybVarArr[i] = yybVar;
        }
        yyb yybVar2 = yybVar;
        yybVar2.c(i2, i3, i4, f, yxbVar);
        yybVar2.g = i5;
        yybVar2.i = porterDuffColorFilter;
        return yybVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, yxb yxbVar) {
        radioButton.b(cyb.u0(i, yxbVar), cyb.u0(i2, yxbVar));
        l(radioButton, 23, i, yxbVar);
        l(radioButton, 24, i2, yxbVar);
    }

    public static int P(int i, int i2, int i3, float f, yxb yxbVar) {
        int u0 = cyb.u0(i, yxbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : uxb.b(u0) : cyb.s(u0, cyb.u0(i2, yxbVar)) : hp2.f(f, u0, cyb.u0(i2, yxbVar)) : cyb.p1(f, u0) : hp2.o(u0, (int) f);
    }

    public static void Q(View view, wv9 wv9Var, azb azbVar, azb azbVar2) {
        R(view, wv9Var, azbVar, azbVar2, null);
    }

    public static void R(View view, Drawable drawable, azb azbVar, azb azbVar2, yxb yxbVar) {
        view.setBackground(drawable);
        j(view, drawable, azbVar, azbVar2, yxbVar);
    }

    public static void S(View view, yyb yybVar, int i) {
        byte b2 = yybVar.l;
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
                        if (view instanceof dg9) {
                            ((dg9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = yybVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != yybVar.g) {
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
                                case rv7.S /* 30 */:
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

    public static yyb T(View view, int i, int i2, yxb yxbVar) {
        yyb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, yxbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, yxb yxbVar) {
        m(joVar, i, -1, 0, 0.0f, yxbVar);
    }

    public static void V(vva vvaVar, int i) {
        W(vvaVar, i, null);
    }

    public static void W(vva vvaVar, int i, yxb yxbVar) {
        m(vvaVar, i, -1, 0, 0.0f, yxbVar);
    }

    public static void X(TextView textView, int i, yxb yxbVar) {
        m(textView, i, -1, 0, 0.0f, yxbVar);
    }

    public static void Y(TextView textView, azb azbVar, yxb yxbVar) {
        m(textView, azbVar.a, azbVar.b, azbVar.c, azbVar.d, yxbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = cyb.V0(context, i, cyb.u0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        yyb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = cyb.v0(null, i2, false);
    }

    public static void a(a aVar, int i, yxb yxbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, yxbVar);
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
        zyb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                yyb yybVar = o.a[i2];
                if (yybVar != null && !yybVar.a()) {
                    int b4 = yybVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == yybVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                yybVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == yybVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                yybVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == yybVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                yybVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == yybVar.i) {
                                    if (b4 != yybVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, yybVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        yybVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            yybVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != yybVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        yybVar.g = b4;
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
                            if (color != yybVar.g) {
                            }
                            if (color != b4) {
                            }
                            yybVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == yybVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            yybVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof vva;
                        if (z2) {
                            textColor = ((vva) view).getTextColor();
                        } else if (view instanceof jo) {
                            textColor = ((jo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (yybVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((vva) view).setTextColor(b4);
                                } else {
                                    ((jo) view).setTextColor(b4);
                                }
                            }
                            yybVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    yyb yybVar2 = (yyb) o.b.get(i4);
                    Drawable drawable = (Drawable) yybVar2.j.get();
                    if (drawable == null || yybVar2.a() || (!(yybVar2.k || drawable.getColorFilter() == yybVar2.i) || (b3 = yybVar2.b()) == yybVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, yybVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        yybVar2.i = porterDuffColorFilter2;
                        yybVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                yyb yybVar3 = o.e;
                if (yybVar3 != null && !yybVar3.a()) {
                    int b5 = yybVar3.b();
                    int t = t(o.d);
                    if (t == yybVar3.g || t == b5) {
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
                        yybVar3.g = b5;
                    }
                }
                yyb yybVar4 = o.f;
                if (yybVar4 != null && !yybVar4.a() && (o.d instanceof RippleDrawable) && (b2 = yybVar4.b()) != yybVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    yybVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    yyb yybVar5 = (yyb) o.c.get(i5);
                    if (!yybVar5.a()) {
                        int b6 = yybVar5.b();
                        if (yybVar5.m) {
                            byte b7 = yybVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        g = ((a) view).s0;
                                        break;
                                    } else {
                                        i = yybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        g = ((a) view).t0;
                                        break;
                                    } else {
                                        i = yybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        g = ((a) view).q0;
                                        break;
                                    } else {
                                        i = yybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        g = ((a) view).r0;
                                        break;
                                    } else {
                                        i = yybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        g = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = yybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        g = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = yybVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof dg9) {
                                                g = ((dg9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = yybVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                g = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = yybVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = yybVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = yybVar5.g;
                                                g = ~i;
                                                break;
                                            } else {
                                                g = yybVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                g = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = yybVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                g = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = yybVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case rv7.S /* 30 */:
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
                                            i = yybVar5.g;
                                            g = ~i;
                                            break;
                                    }
                            }
                            if (g != yybVar5.g || g == b6) {
                                if (g != b6) {
                                    if (yybVar5.m) {
                                        S(view, yybVar5, b6);
                                    } else {
                                        czb czbVar = yybVar5.o;
                                        if (czbVar != null) {
                                            czbVar.e(b6, view);
                                        }
                                    }
                                }
                                yybVar5.g = b6;
                            }
                        } else {
                            bzb bzbVar = yybVar5.n;
                            if (bzbVar != null) {
                                g = bzbVar.g(view);
                                if (g != yybVar5.g) {
                                }
                                if (g != b6) {
                                }
                                yybVar5.g = b6;
                            } else {
                                i = yybVar5.g;
                                g = ~i;
                                if (g != yybVar5.g) {
                                }
                                if (g != b6) {
                                }
                                yybVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, yxb yxbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, yxbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        dzb L = L(z, 0, null);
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

    public static void c(oe5 oe5Var, int i) {
        l(oe5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        dzb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, yxb yxbVar) {
        l(aVar, 5, i, yxbVar);
    }

    public static azb e(int i) {
        return new azb(i, -1, 0.0f, 5);
    }

    public static void f(yyb yybVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(yybVar.a));
        int i = yybVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static azb g(int i, int i2) {
        return new azb(i, -1, i2, 1);
    }

    public static void h(int i, yxb yxbVar, View view) {
        int P = P(i, -1, 0, 0.0f, yxbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, yxbVar, P, null);
    }

    public static void i(View view, azb azbVar, yxb yxbVar) {
        int i = azbVar.a;
        int i2 = azbVar.b;
        byte b2 = azbVar.c;
        float f = azbVar.d;
        int P = P(i, i2, b2, f, yxbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, yxbVar, P, null);
    }

    public static void j(View view, Drawable drawable, azb azbVar, azb azbVar2, yxb yxbVar) {
        zyb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (azbVar != null) {
                yyb yybVar = new yyb();
                o.e = yybVar;
                yybVar.c(azbVar.a, azbVar.b, azbVar.c, azbVar.d, yxbVar);
                yybVar.g = t(drawable);
            }
            if (azbVar2 != null) {
                yyb yybVar2 = new yyb();
                o.f = yybVar2;
                yybVar2.c(azbVar2.a, azbVar2.b, azbVar2.c, azbVar2.d, yxbVar);
                yybVar2.g = yybVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, yxb yxbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, yxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        zyb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        yyb yybVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yyb yybVar2 = (yyb) o.b.get(size);
            Drawable drawable2 = (Drawable) yybVar2.j.get();
            if (drawable2 == drawable) {
                yybVar = yybVar2;
            } else if (drawable2 == null || (!yybVar2.k && drawable2.getColorFilter() != yybVar2.i)) {
                o.b.remove(size);
            }
        }
        if (yybVar == null) {
            yybVar = new yyb();
            yybVar.j = new WeakReference(drawable);
            o.b.add(yybVar);
        }
        yyb yybVar3 = yybVar;
        yybVar3.c(i, i2, i3, f, yxbVar);
        yybVar3.g = P;
        yybVar3.i = porterDuffColorFilter;
        yybVar3.h = mode;
        yybVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, yxb yxbVar) {
        yyb T = T(view, i, i2, yxbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, yxb yxbVar) {
        int P = P(i, i2, i3, f, yxbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof vva) {
            ((vva) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, yxbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, yxb yxbVar) {
        int P = P(i2, i3, i4, f, yxbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, yxbVar, P, null);
    }

    public static zyb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof zyb) {
            return (zyb) tag;
        }
        if (!z) {
            return null;
        }
        zyb zybVar = new zyb();
        view.setTag(R.id.theme_bind, zybVar);
        return zybVar;
    }

    public static azb p(int i, int i2) {
        return new azb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        dzb L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, yxb yxbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, yxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, yxbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        l(editTextBoldCursor, 30, i, yxbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static yyb w(int i, View view) {
        zyb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((yyb) o.c.get(i2)).l == i) {
                return (yyb) o.c.get(i2);
            }
        }
        yyb yybVar = new yyb();
        yybVar.l = i;
        o.c.add(yybVar);
        return yybVar;
    }

    public static void x(View view, Drawable drawable, int i, yxb yxbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, yxbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        l(editTextBoldCursor, 36, i, yxbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, yxb yxbVar) {
        l(editTextBoldCursor, 35, i, yxbVar);
    }
}
