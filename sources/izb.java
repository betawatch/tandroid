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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class izb {
    public static final hzb a = new hzb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        l(editTextBoldCursor, 34, i, cybVar);
    }

    public static void B(View view, Drawable drawable, ezb ezbVar, cyb cybVar) {
        view.setBackground(drawable);
        j(view, drawable, ezbVar, null, cybVar);
    }

    public static void C(TextView textView, int i, cyb cybVar) {
        n(textView, 3, i, -1, 0, 0.0f, cybVar);
    }

    public static void D(TextView textView, int i, cyb cybVar) {
        n(textView, 1, i, -1, 0, 0.0f, cybVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, cyb cybVar) {
        editTextBoldCursor.v(gyb.u0(i, cybVar), gyb.u0(i2, cybVar), gyb.u0(i3, cybVar));
        T(editTextBoldCursor, 31, i, cybVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, cybVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, cybVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, cyb cybVar) {
        n(textView, 2, i, -1, 0, 0.0f, cybVar);
    }

    public static void H(RecyclerView recyclerView, int i, cyb cybVar) {
        l(recyclerView, 21, i, cybVar);
    }

    public static void I(int i, gf5 gf5Var) {
        l(gf5Var, 20, i, null);
    }

    public static void J(gg9 gg9Var, int i, cyb cybVar) {
        l(gg9Var, 20, i, cybVar);
    }

    public static ezb K(float f, int i) {
        return new ezb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static hzb L(boolean z, int i, HashSet hashSet) {
        hzb hzbVar = a;
        if (hzbVar.e) {
            hzbVar = new hzb();
        }
        hzbVar.e = true;
        hzbVar.b = z;
        hzbVar.c = i;
        hzbVar.d = hashSet;
        hzbVar.a.clear();
        return hzbVar;
    }

    public static ezb M(int i) {
        return new ezb(i, -1, 0.0f, 0);
    }

    public static czb N(View view, int i, int i2, int i3, int i4, float f, cyb cybVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        czb[] czbVarArr = o(view, true).a;
        czb czbVar = czbVarArr[i];
        if (czbVar == null) {
            czbVar = new czb();
            czbVarArr[i] = czbVar;
        }
        czb czbVar2 = czbVar;
        czbVar2.c(i2, i3, i4, f, cybVar);
        czbVar2.g = i5;
        czbVar2.i = porterDuffColorFilter;
        return czbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, cyb cybVar) {
        radioButton.b(gyb.u0(i, cybVar), gyb.u0(i2, cybVar));
        l(radioButton, 23, i, cybVar);
        l(radioButton, 24, i2, cybVar);
    }

    public static int P(int i, int i2, int i3, float f, cyb cybVar) {
        int u0 = gyb.u0(i, cybVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : yxb.b(u0) : gyb.s(u0, gyb.u0(i2, cybVar)) : hp2.f(f, u0, gyb.u0(i2, cybVar)) : gyb.p1(f, u0) : hp2.o(u0, (int) f);
    }

    public static void Q(View view, zv9 zv9Var, ezb ezbVar, ezb ezbVar2) {
        R(view, zv9Var, ezbVar, ezbVar2, null);
    }

    public static void R(View view, Drawable drawable, ezb ezbVar, ezb ezbVar2, cyb cybVar) {
        view.setBackground(drawable);
        j(view, drawable, ezbVar, ezbVar2, cybVar);
    }

    public static void S(View view, czb czbVar, int i) {
        byte b2 = czbVar.l;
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
                        if (view instanceof gg9) {
                            ((gg9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = czbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != czbVar.g) {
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
                                case uv7.S /* 30 */:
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

    public static czb T(View view, int i, int i2, cyb cybVar) {
        czb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, cybVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, cyb cybVar) {
        m(joVar, i, -1, 0, 0.0f, cybVar);
    }

    public static void V(yva yvaVar, int i) {
        W(yvaVar, i, null);
    }

    public static void W(yva yvaVar, int i, cyb cybVar) {
        m(yvaVar, i, -1, 0, 0.0f, cybVar);
    }

    public static void X(TextView textView, int i, cyb cybVar) {
        m(textView, i, -1, 0, 0.0f, cybVar);
    }

    public static void Y(TextView textView, ezb ezbVar, cyb cybVar) {
        m(textView, ezbVar.a, ezbVar.b, ezbVar.c, ezbVar.d, cybVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = gyb.V0(context, i, gyb.u0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        czb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = gyb.v0(null, i2, false);
    }

    public static void a(a aVar, int i, cyb cybVar, boolean z) {
        l(aVar, z ? 4 : 3, i, cybVar);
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
        dzb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                czb czbVar = o.a[i2];
                if (czbVar != null && !czbVar.a()) {
                    int b4 = czbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == czbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                czbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == czbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                czbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == czbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                czbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == czbVar.i) {
                                    if (b4 != czbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, czbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        czbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            czbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != czbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        czbVar.g = b4;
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
                            if (color != czbVar.g) {
                            }
                            if (color != b4) {
                            }
                            czbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == czbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            czbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof yva;
                        if (z2) {
                            textColor = ((yva) view).getTextColor();
                        } else if (view instanceof jo) {
                            textColor = ((jo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (czbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((yva) view).setTextColor(b4);
                                } else {
                                    ((jo) view).setTextColor(b4);
                                }
                            }
                            czbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    czb czbVar2 = (czb) o.b.get(i4);
                    Drawable drawable = (Drawable) czbVar2.j.get();
                    if (drawable == null || czbVar2.a() || (!(czbVar2.k || drawable.getColorFilter() == czbVar2.i) || (b3 = czbVar2.b()) == czbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, czbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        czbVar2.i = porterDuffColorFilter2;
                        czbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                czb czbVar3 = o.e;
                if (czbVar3 != null && !czbVar3.a()) {
                    int b5 = czbVar3.b();
                    int t = t(o.d);
                    if (t == czbVar3.g || t == b5) {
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
                        czbVar3.g = b5;
                    }
                }
                czb czbVar4 = o.f;
                if (czbVar4 != null && !czbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = czbVar4.b()) != czbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    czbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    czb czbVar5 = (czb) o.c.get(i5);
                    if (!czbVar5.a()) {
                        int b6 = czbVar5.b();
                        if (czbVar5.m) {
                            byte b7 = czbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        g = ((a) view).s0;
                                        break;
                                    } else {
                                        i = czbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        g = ((a) view).t0;
                                        break;
                                    } else {
                                        i = czbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        g = ((a) view).q0;
                                        break;
                                    } else {
                                        i = czbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        g = ((a) view).r0;
                                        break;
                                    } else {
                                        i = czbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        g = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = czbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        g = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = czbVar5.g;
                                        g = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof gg9) {
                                                g = ((gg9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = czbVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                g = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = czbVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = czbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = czbVar5.g;
                                                g = ~i;
                                                break;
                                            } else {
                                                g = czbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                g = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = czbVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                g = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = czbVar5.g;
                                                g = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case uv7.S /* 30 */:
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
                                            i = czbVar5.g;
                                            g = ~i;
                                            break;
                                    }
                            }
                            if (g != czbVar5.g || g == b6) {
                                if (g != b6) {
                                    if (czbVar5.m) {
                                        S(view, czbVar5, b6);
                                    } else {
                                        gzb gzbVar = czbVar5.o;
                                        if (gzbVar != null) {
                                            gzbVar.e(b6, view);
                                        }
                                    }
                                }
                                czbVar5.g = b6;
                            }
                        } else {
                            fzb fzbVar = czbVar5.n;
                            if (fzbVar != null) {
                                g = fzbVar.g(view);
                                if (g != czbVar5.g) {
                                }
                                if (g != b6) {
                                }
                                czbVar5.g = b6;
                            } else {
                                i = czbVar5.g;
                                g = ~i;
                                if (g != czbVar5.g) {
                                }
                                if (g != b6) {
                                }
                                czbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, cyb cybVar, boolean z) {
        l(aVar, z ? 2 : 1, i, cybVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        hzb L = L(z, 0, null);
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

    public static void c(re5 re5Var, int i) {
        l(re5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        hzb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, cyb cybVar) {
        l(aVar, 5, i, cybVar);
    }

    public static ezb e(int i) {
        return new ezb(i, -1, 0.0f, 5);
    }

    public static void f(czb czbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(czbVar.a));
        int i = czbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static ezb g(int i, int i2) {
        return new ezb(i, -1, i2, 1);
    }

    public static void h(int i, cyb cybVar, View view) {
        int P = P(i, -1, 0, 0.0f, cybVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, cybVar, P, null);
    }

    public static void i(View view, ezb ezbVar, cyb cybVar) {
        int i = ezbVar.a;
        int i2 = ezbVar.b;
        byte b2 = ezbVar.c;
        float f = ezbVar.d;
        int P = P(i, i2, b2, f, cybVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, cybVar, P, null);
    }

    public static void j(View view, Drawable drawable, ezb ezbVar, ezb ezbVar2, cyb cybVar) {
        dzb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (ezbVar != null) {
                czb czbVar = new czb();
                o.e = czbVar;
                czbVar.c(ezbVar.a, ezbVar.b, ezbVar.c, ezbVar.d, cybVar);
                czbVar.g = t(drawable);
            }
            if (ezbVar2 != null) {
                czb czbVar2 = new czb();
                o.f = czbVar2;
                czbVar2.c(ezbVar2.a, ezbVar2.b, ezbVar2.c, ezbVar2.d, cybVar);
                czbVar2.g = czbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, cyb cybVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, cybVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        dzb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        czb czbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            czb czbVar2 = (czb) o.b.get(size);
            Drawable drawable2 = (Drawable) czbVar2.j.get();
            if (drawable2 == drawable) {
                czbVar = czbVar2;
            } else if (drawable2 == null || (!czbVar2.k && drawable2.getColorFilter() != czbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (czbVar == null) {
            czbVar = new czb();
            czbVar.j = new WeakReference(drawable);
            o.b.add(czbVar);
        }
        czb czbVar3 = czbVar;
        czbVar3.c(i, i2, i3, f, cybVar);
        czbVar3.g = P;
        czbVar3.i = porterDuffColorFilter;
        czbVar3.h = mode;
        czbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, cyb cybVar) {
        czb T = T(view, i, i2, cybVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, cyb cybVar) {
        int P = P(i, i2, i3, f, cybVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof yva) {
            ((yva) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, cybVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, cyb cybVar) {
        int P = P(i2, i3, i4, f, cybVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, cybVar, P, null);
    }

    public static dzb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof dzb) {
            return (dzb) tag;
        }
        if (!z) {
            return null;
        }
        dzb dzbVar = new dzb();
        view.setTag(R.id.theme_bind, dzbVar);
        return dzbVar;
    }

    public static ezb p(int i, int i2) {
        return new ezb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        hzb L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, cyb cybVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, cybVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, cybVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        l(editTextBoldCursor, 30, i, cybVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static czb w(int i, View view) {
        dzb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((czb) o.c.get(i2)).l == i) {
                return (czb) o.c.get(i2);
            }
        }
        czb czbVar = new czb();
        czbVar.l = i;
        o.c.add(czbVar);
        return czbVar;
    }

    public static void x(View view, Drawable drawable, int i, cyb cybVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, cybVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        l(editTextBoldCursor, 36, i, cybVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, cyb cybVar) {
        l(editTextBoldCursor, 35, i, cybVar);
    }
}
