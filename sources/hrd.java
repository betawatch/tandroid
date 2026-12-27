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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class hrd {
    public static final grd a = new grd();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, bqd bqdVar) {
        l(editTextBoldCursor, 34, i, bqdVar);
    }

    public static void B(View view, Drawable drawable, drd drdVar, bqd bqdVar) {
        view.setBackground(drawable);
        j(view, drawable, drdVar, null, bqdVar);
    }

    public static void C(TextView textView, int i, bqd bqdVar) {
        n(textView, 3, i, -1, 0, 0.0f, bqdVar);
    }

    public static void D(TextView textView, int i, bqd bqdVar) {
        n(textView, 1, i, -1, 0, 0.0f, bqdVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, bqd bqdVar) {
        editTextBoldCursor.v(fqd.u0(i, bqdVar), fqd.u0(i2, bqdVar), fqd.u0(i3, bqdVar));
        T(editTextBoldCursor, 31, i, bqdVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, bqdVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, bqdVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, bqd bqdVar) {
        n(textView, 2, i, -1, 0, 0.0f, bqdVar);
    }

    public static void H(RecyclerView recyclerView, int i, bqd bqdVar) {
        l(recyclerView, 21, i, bqdVar);
    }

    public static void I(int i, wk5 wk5Var) {
        l(wk5Var, 20, i, null);
    }

    public static void J(pn9 pn9Var, int i, bqd bqdVar) {
        l(pn9Var, 20, i, bqdVar);
    }

    public static drd K(float f, int i) {
        return new drd(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static grd L(boolean z, int i, HashSet hashSet) {
        grd grdVar = a;
        if (grdVar.e) {
            grdVar = new grd();
        }
        grdVar.e = true;
        grdVar.b = z;
        grdVar.c = i;
        grdVar.d = hashSet;
        grdVar.a.clear();
        return grdVar;
    }

    public static drd M(int i) {
        return new drd(i, -1, 0.0f, 0);
    }

    public static brd N(View view, int i, int i2, int i3, int i4, float f, bqd bqdVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        brd[] brdVarArr = o(view, true).a;
        brd brdVar = brdVarArr[i];
        if (brdVar == null) {
            brdVar = new brd();
            brdVarArr[i] = brdVar;
        }
        brd brdVar2 = brdVar;
        brdVar2.c(i2, i3, i4, f, bqdVar);
        brdVar2.g = i5;
        brdVar2.i = porterDuffColorFilter;
        return brdVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, bqd bqdVar) {
        radioButton.b(fqd.u0(i, bqdVar), fqd.u0(i2, bqdVar));
        l(radioButton, 23, i, bqdVar);
        l(radioButton, 24, i2, bqdVar);
    }

    public static int P(int i, int i2, int i3, float f, bqd bqdVar) {
        int u0 = fqd.u0(i, bqdVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : xpd.b(u0) : fqd.s(u0, fqd.u0(i2, bqdVar)) : fr2.f(f, u0, fqd.u0(i2, bqdVar)) : fqd.q1(f, u0) : fr2.p(u0, (int) f);
    }

    public static void Q(View view, f3a f3aVar, drd drdVar, drd drdVar2) {
        R(view, f3aVar, drdVar, drdVar2, null);
    }

    public static void R(View view, Drawable drawable, drd drdVar, drd drdVar2, bqd bqdVar) {
        view.setBackground(drawable);
        j(view, drawable, drdVar, drdVar2, bqdVar);
    }

    public static void S(View view, brd brdVar, int i) {
        byte b2 = brdVar.l;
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
                        if (view instanceof pn9) {
                            ((pn9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = brdVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != brdVar.g) {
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
                                case q28.S /* 30 */:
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

    public static brd T(View view, int i, int i2, bqd bqdVar) {
        brd w = w(i, view);
        w.c(i2, -1, 0, 0.0f, bqdVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(ip ipVar, int i, bqd bqdVar) {
        m(ipVar, i, -1, 0, 0.0f, bqdVar);
    }

    public static void V(j4b j4bVar, int i) {
        W(j4bVar, i, null);
    }

    public static void W(j4b j4bVar, int i, bqd bqdVar) {
        m(j4bVar, i, -1, 0, 0.0f, bqdVar);
    }

    public static void X(TextView textView, int i, bqd bqdVar) {
        m(textView, i, -1, 0, 0.0f, bqdVar);
    }

    public static void Y(TextView textView, drd drdVar, bqd bqdVar) {
        m(textView, drdVar.a, drdVar.b, drdVar.c, drdVar.d, bqdVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = fqd.X0(context, i, fqd.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        brd T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = fqd.v0(null, i2, false);
    }

    public static void a(a aVar, int i, bqd bqdVar, boolean z) {
        l(aVar, z ? 4 : 3, i, bqdVar);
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
        crd o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                brd brdVar = o.a[i2];
                if (brdVar != null && !brdVar.a()) {
                    int b4 = brdVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == brdVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                brdVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == brdVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                brdVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == brdVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                brdVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == brdVar.i) {
                                    if (b4 != brdVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, brdVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        brdVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            brdVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.P0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != brdVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        brdVar.g = b4;
                                    }
                                }
                            }
                            if ((view instanceof s6) && (aVar = ((s6) view).b) != null && aVar.P0 && (u5Var = aVar.J) != null && u5Var == view) {
                                color = u5Var == view ? aVar.x : 0;
                            } else {
                                Drawable background = view.getBackground();
                                if (background instanceof ColorDrawable) {
                                    color = ((ColorDrawable) background).getColor();
                                }
                            }
                            if (color != brdVar.g) {
                            }
                            if (color != b4) {
                            }
                            brdVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == brdVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            brdVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof j4b;
                        if (z2) {
                            textColor = ((j4b) view).getTextColor();
                        } else if (view instanceof ip) {
                            textColor = ((ip) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (brdVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((j4b) view).setTextColor(b4);
                                } else {
                                    ((ip) view).setTextColor(b4);
                                }
                            }
                            brdVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    brd brdVar2 = (brd) o.b.get(i4);
                    Drawable drawable = (Drawable) brdVar2.j.get();
                    if (drawable == null || brdVar2.a() || (!(brdVar2.k || drawable.getColorFilter() == brdVar2.i) || (b3 = brdVar2.b()) == brdVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, brdVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        brdVar2.i = porterDuffColorFilter2;
                        brdVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                brd brdVar3 = o.e;
                if (brdVar3 != null && !brdVar3.a()) {
                    int b5 = brdVar3.b();
                    int t = t(o.d);
                    if (t == brdVar3.g || t == b5) {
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
                        brdVar3.g = b5;
                    }
                }
                brd brdVar4 = o.f;
                if (brdVar4 != null && !brdVar4.a() && (o.d instanceof RippleDrawable) && (b2 = brdVar4.b()) != brdVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    brdVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    brd brdVar5 = (brd) o.c.get(i5);
                    if (!brdVar5.a()) {
                        int b6 = brdVar5.b();
                        if (brdVar5.m) {
                            byte b7 = brdVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        e = ((a) view).v0;
                                        break;
                                    } else {
                                        i = brdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        e = ((a) view).w0;
                                        break;
                                    } else {
                                        i = brdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        e = ((a) view).t0;
                                        break;
                                    } else {
                                        i = brdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        e = ((a) view).u0;
                                        break;
                                    } else {
                                        i = brdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        e = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = brdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        e = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = brdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof pn9) {
                                                e = ((pn9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = brdVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                e = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = brdVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = brdVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = brdVar5.g;
                                                e = ~i;
                                                break;
                                            } else {
                                                e = brdVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = brdVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = brdVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case q28.S /* 30 */:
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
                                            i = brdVar5.g;
                                            e = ~i;
                                            break;
                                    }
                            }
                            if (e != brdVar5.g || e == b6) {
                                if (e != b6) {
                                    if (brdVar5.m) {
                                        S(view, brdVar5, b6);
                                    } else {
                                        frd frdVar = brdVar5.o;
                                        if (frdVar != null) {
                                            frdVar.d(b6, view);
                                        }
                                    }
                                }
                                brdVar5.g = b6;
                            }
                        } else {
                            erd erdVar = brdVar5.n;
                            if (erdVar != null) {
                                e = erdVar.e(view);
                                if (e != brdVar5.g) {
                                }
                                if (e != b6) {
                                }
                                brdVar5.g = b6;
                            } else {
                                i = brdVar5.g;
                                e = ~i;
                                if (e != brdVar5.g) {
                                }
                                if (e != b6) {
                                }
                                brdVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, bqd bqdVar, boolean z) {
        l(aVar, z ? 2 : 1, i, bqdVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        grd L = L(z, 0, null);
        try {
            List j = an.j();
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

    public static void c(gk5 gk5Var, int i) {
        l(gk5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        grd L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, bqd bqdVar) {
        l(aVar, 5, i, bqdVar);
    }

    public static drd e(int i) {
        return new drd(i, -1, 0.0f, 5);
    }

    public static void f(brd brdVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(brdVar.a));
        int i = brdVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static drd g(int i, int i2) {
        return new drd(i, -1, i2, 1);
    }

    public static void h(int i, bqd bqdVar, View view) {
        int P = P(i, -1, 0, 0.0f, bqdVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, bqdVar, P, null);
    }

    public static void i(View view, drd drdVar, bqd bqdVar) {
        int i = drdVar.a;
        int i2 = drdVar.b;
        byte b2 = drdVar.c;
        float f = drdVar.d;
        int P = P(i, i2, b2, f, bqdVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, bqdVar, P, null);
    }

    public static void j(View view, Drawable drawable, drd drdVar, drd drdVar2, bqd bqdVar) {
        crd o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (drdVar != null) {
                brd brdVar = new brd();
                o.e = brdVar;
                brdVar.c(drdVar.a, drdVar.b, drdVar.c, drdVar.d, bqdVar);
                brdVar.g = t(drawable);
            }
            if (drdVar2 != null) {
                brd brdVar2 = new brd();
                o.f = brdVar2;
                brdVar2.c(drdVar2.a, drdVar2.b, drdVar2.c, drdVar2.d, bqdVar);
                brdVar2.g = brdVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, bqd bqdVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, bqdVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        crd o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        brd brdVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            brd brdVar2 = (brd) o.b.get(size);
            Drawable drawable2 = (Drawable) brdVar2.j.get();
            if (drawable2 == drawable) {
                brdVar = brdVar2;
            } else if (drawable2 == null || (!brdVar2.k && drawable2.getColorFilter() != brdVar2.i)) {
                o.b.remove(size);
            }
        }
        if (brdVar == null) {
            brdVar = new brd();
            brdVar.j = new WeakReference(drawable);
            o.b.add(brdVar);
        }
        brd brdVar3 = brdVar;
        brdVar3.c(i, i2, i3, f, bqdVar);
        brdVar3.g = P;
        brdVar3.i = porterDuffColorFilter;
        brdVar3.h = mode;
        brdVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, bqd bqdVar) {
        brd T = T(view, i, i2, bqdVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, bqd bqdVar) {
        int P = P(i, i2, i3, f, bqdVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof j4b) {
            ((j4b) view).setTextColor(P);
        } else {
            ((ip) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, bqdVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, bqd bqdVar) {
        int P = P(i2, i3, i4, f, bqdVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, bqdVar, P, null);
    }

    public static crd o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof crd) {
            return (crd) tag;
        }
        if (!z) {
            return null;
        }
        crd crdVar = new crd();
        view.setTag(R.id.theme_bind, crdVar);
        return crdVar;
    }

    public static drd p(int i, int i2) {
        return new drd(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        grd L = L(true, 1, hashSet);
        try {
            List j = an.j();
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

    public static void s(ImageView imageView, int i, bqd bqdVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, bqdVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, bqdVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, bqd bqdVar) {
        l(editTextBoldCursor, 30, i, bqdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static brd w(int i, View view) {
        crd o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((brd) o.c.get(i2)).l == i) {
                return (brd) o.c.get(i2);
            }
        }
        brd brdVar = new brd();
        brdVar.l = i;
        o.c.add(brdVar);
        return brdVar;
    }

    public static void x(View view, Drawable drawable, int i, bqd bqdVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, bqdVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, bqd bqdVar) {
        l(editTextBoldCursor, 36, i, bqdVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, bqd bqdVar) {
        l(editTextBoldCursor, 35, i, bqdVar);
    }
}
