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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class nrb {
    public static final mrb a = new mrb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        l(editTextBoldCursor, 34, i, kqbVar);
    }

    public static void B(View view, Drawable drawable, jrb jrbVar, kqb kqbVar) {
        view.setBackground(drawable);
        j(view, drawable, jrbVar, null, kqbVar);
    }

    public static void C(TextView textView, int i, kqb kqbVar) {
        n(textView, 3, i, -1, 0, 0.0f, kqbVar);
    }

    public static void D(TextView textView, int i, kqb kqbVar) {
        n(textView, 1, i, -1, 0, 0.0f, kqbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, kqb kqbVar) {
        editTextBoldCursor.u(pqb.v0(i, kqbVar), pqb.v0(i2, kqbVar), pqb.v0(i3, kqbVar));
        T(editTextBoldCursor, 31, i, kqbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, kqbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, kqbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, kqb kqbVar) {
        n(textView, 2, i, -1, 0, 0.0f, kqbVar);
    }

    public static void H(RecyclerView recyclerView, int i, kqb kqbVar) {
        l(recyclerView, 21, i, kqbVar);
    }

    public static void I(int i, q95 q95Var) {
        l(q95Var, 20, i, null);
    }

    public static void J(l99 l99Var, int i, kqb kqbVar) {
        l(l99Var, 20, i, kqbVar);
    }

    public static jrb K(float f, int i) {
        return new jrb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static mrb L(boolean z, int i, HashSet hashSet) {
        mrb mrbVar = a;
        if (mrbVar.e) {
            mrbVar = new mrb();
        }
        mrbVar.e = true;
        mrbVar.b = z;
        mrbVar.c = i;
        mrbVar.d = hashSet;
        mrbVar.a.clear();
        return mrbVar;
    }

    public static jrb M(int i) {
        return new jrb(i, -1, 0.0f, 0);
    }

    public static hrb N(View view, int i, int i2, int i3, int i4, float f, kqb kqbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        hrb[] hrbVarArr = o(view, true).a;
        hrb hrbVar = hrbVarArr[i];
        if (hrbVar == null) {
            hrbVar = new hrb();
            hrbVarArr[i] = hrbVar;
        }
        hrb hrbVar2 = hrbVar;
        hrbVar2.c(i2, i3, i4, f, kqbVar);
        hrbVar2.g = i5;
        hrbVar2.i = porterDuffColorFilter;
        return hrbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, kqb kqbVar) {
        radioButton.b(pqb.v0(i, kqbVar), pqb.v0(i2, kqbVar));
        l(radioButton, 23, i, kqbVar);
        l(radioButton, 24, i2, kqbVar);
    }

    public static int P(int i, int i2, int i3, float f, kqb kqbVar) {
        int v0 = pqb.v0(i, kqbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? v0 : gqb.b(v0) : pqb.v(v0, pqb.v0(i2, kqbVar)) : en2.f(f, v0, pqb.v0(i2, kqbVar)) : pqb.p1(f, v0) : en2.o(v0, (int) f);
    }

    public static void Q(View view, hf0 hf0Var, jrb jrbVar, jrb jrbVar2) {
        R(view, hf0Var, jrbVar, jrbVar2, null);
    }

    public static void R(View view, Drawable drawable, jrb jrbVar, jrb jrbVar2, kqb kqbVar) {
        view.setBackground(drawable);
        j(view, drawable, jrbVar, jrbVar2, kqbVar);
    }

    public static void S(View view, hrb hrbVar, int i) {
        byte b2 = hrbVar.l;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    ((a) view).H(i, b2 == 2);
                    break;
                }
                break;
            case 3:
            case 4:
                if (view instanceof a) {
                    ((a) view).G(i, b2 == 4);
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
                        if (view instanceof l99) {
                            ((l99) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = hrbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != hrbVar.g) {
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
                                case ep7.S /* 30 */:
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

    public static hrb T(View view, int i, int i2, kqb kqbVar) {
        hrb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, kqbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(hn hnVar, int i, kqb kqbVar) {
        m(hnVar, i, -1, 0, 0.0f, kqbVar);
    }

    public static void V(qoa qoaVar, int i) {
        W(qoaVar, i, null);
    }

    public static void W(qoa qoaVar, int i, kqb kqbVar) {
        m(qoaVar, i, -1, 0, 0.0f, kqbVar);
    }

    public static void X(TextView textView, int i, kqb kqbVar) {
        m(textView, i, -1, 0, 0.0f, kqbVar);
    }

    public static void Y(TextView textView, jrb jrbVar, kqb kqbVar) {
        m(textView, jrbVar.a, jrbVar.b, jrbVar.c, jrbVar.d, kqbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = pqb.V0(context, i, pqb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        hrb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = pqb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, kqb kqbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, kqbVar);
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
        u5 u5Var;
        irb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                hrb hrbVar = o.a[i2];
                if (hrbVar != null && !hrbVar.a()) {
                    int b4 = hrbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == hrbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                hrbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == hrbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                hrbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == hrbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                hrbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == hrbVar.i) {
                                    if (b4 != hrbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, hrbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        hrbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            hrbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != hrbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        hrbVar.g = b4;
                                    }
                                }
                            }
                            if ((view instanceof r6) && (aVar = ((r6) view).b) != null && aVar.M0 && (u5Var = aVar.G) != null && u5Var == view) {
                                color = u5Var == view ? aVar.x : 0;
                            } else {
                                Drawable background = view.getBackground();
                                if (background instanceof ColorDrawable) {
                                    color = ((ColorDrawable) background).getColor();
                                }
                            }
                            if (color != hrbVar.g) {
                            }
                            if (color != b4) {
                            }
                            hrbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == hrbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            hrbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof qoa;
                        if (z2) {
                            textColor = ((qoa) view).getTextColor();
                        } else if (view instanceof hn) {
                            textColor = ((hn) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (hrbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((qoa) view).setTextColor(b4);
                                } else {
                                    ((hn) view).setTextColor(b4);
                                }
                            }
                            hrbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    hrb hrbVar2 = (hrb) o.b.get(i4);
                    Drawable drawable = (Drawable) hrbVar2.j.get();
                    if (drawable == null || hrbVar2.a() || (!(hrbVar2.k || drawable.getColorFilter() == hrbVar2.i) || (b3 = hrbVar2.b()) == hrbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, hrbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        hrbVar2.i = porterDuffColorFilter2;
                        hrbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                hrb hrbVar3 = o.e;
                if (hrbVar3 != null && !hrbVar3.a()) {
                    int b5 = hrbVar3.b();
                    int t = t(o.d);
                    if (t == hrbVar3.g || t == b5) {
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
                        hrbVar3.g = b5;
                    }
                }
                hrb hrbVar4 = o.f;
                if (hrbVar4 != null && !hrbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = hrbVar4.b()) != hrbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    hrbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    hrb hrbVar5 = (hrb) o.c.get(i5);
                    if (!hrbVar5.a()) {
                        int b6 = hrbVar5.b();
                        if (hrbVar5.m) {
                            byte b7 = hrbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        f = ((a) view).s0;
                                        break;
                                    } else {
                                        i = hrbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        f = ((a) view).t0;
                                        break;
                                    } else {
                                        i = hrbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        f = ((a) view).q0;
                                        break;
                                    } else {
                                        i = hrbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        f = ((a) view).r0;
                                        break;
                                    } else {
                                        i = hrbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        f = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = hrbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        f = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = hrbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof l99) {
                                                f = ((l99) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = hrbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                f = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = hrbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = hrbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = hrbVar5.g;
                                                f = ~i;
                                                break;
                                            } else {
                                                f = hrbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = hrbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = hrbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case ep7.S /* 30 */:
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
                                            i = hrbVar5.g;
                                            f = ~i;
                                            break;
                                    }
                            }
                            if (f != hrbVar5.g || f == b6) {
                                if (f != b6) {
                                    if (hrbVar5.m) {
                                        S(view, hrbVar5, b6);
                                    } else {
                                        lrb lrbVar = hrbVar5.o;
                                        if (lrbVar != null) {
                                            lrbVar.d(b6, view);
                                        }
                                    }
                                }
                                hrbVar5.g = b6;
                            }
                        } else {
                            krb krbVar = hrbVar5.n;
                            if (krbVar != null) {
                                f = krbVar.f(view);
                                if (f != hrbVar5.g) {
                                }
                                if (f != b6) {
                                }
                                hrbVar5.g = b6;
                            } else {
                                i = hrbVar5.g;
                                f = ~i;
                                if (f != hrbVar5.g) {
                                }
                                if (f != b6) {
                                }
                                hrbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, kqb kqbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, kqbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        mrb L = L(z, 0, null);
        try {
            List j = gl.j();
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

    public static void c(b95 b95Var, int i) {
        l(b95Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        mrb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, kqb kqbVar) {
        l(aVar, 5, i, kqbVar);
    }

    public static jrb e(int i) {
        return new jrb(i, -1, 0.0f, 5);
    }

    public static void f(hrb hrbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(hrbVar.a));
        int i = hrbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static jrb g(int i, int i2) {
        return new jrb(i, -1, i2, 1);
    }

    public static void h(int i, kqb kqbVar, View view) {
        int P = P(i, -1, 0, 0.0f, kqbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, kqbVar, P, null);
    }

    public static void i(View view, jrb jrbVar, kqb kqbVar) {
        int i = jrbVar.a;
        int i2 = jrbVar.b;
        byte b2 = jrbVar.c;
        float f = jrbVar.d;
        int P = P(i, i2, b2, f, kqbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, kqbVar, P, null);
    }

    public static void j(View view, Drawable drawable, jrb jrbVar, jrb jrbVar2, kqb kqbVar) {
        irb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (jrbVar != null) {
                hrb hrbVar = new hrb();
                o.e = hrbVar;
                hrbVar.c(jrbVar.a, jrbVar.b, jrbVar.c, jrbVar.d, kqbVar);
                hrbVar.g = t(drawable);
            }
            if (jrbVar2 != null) {
                hrb hrbVar2 = new hrb();
                o.f = hrbVar2;
                hrbVar2.c(jrbVar2.a, jrbVar2.b, jrbVar2.c, jrbVar2.d, kqbVar);
                hrbVar2.g = hrbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, kqb kqbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, kqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        irb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        hrb hrbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hrb hrbVar2 = (hrb) o.b.get(size);
            Drawable drawable2 = (Drawable) hrbVar2.j.get();
            if (drawable2 == drawable) {
                hrbVar = hrbVar2;
            } else if (drawable2 == null || (!hrbVar2.k && drawable2.getColorFilter() != hrbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (hrbVar == null) {
            hrbVar = new hrb();
            hrbVar.j = new WeakReference(drawable);
            o.b.add(hrbVar);
        }
        hrb hrbVar3 = hrbVar;
        hrbVar3.c(i, i2, i3, f, kqbVar);
        hrbVar3.g = P;
        hrbVar3.i = porterDuffColorFilter;
        hrbVar3.h = mode;
        hrbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, kqb kqbVar) {
        hrb T = T(view, i, i2, kqbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, kqb kqbVar) {
        int P = P(i, i2, i3, f, kqbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof qoa) {
            ((qoa) view).setTextColor(P);
        } else {
            ((hn) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, kqbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, kqb kqbVar) {
        int P = P(i2, i3, i4, f, kqbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, kqbVar, P, null);
    }

    public static irb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof irb) {
            return (irb) tag;
        }
        if (!z) {
            return null;
        }
        irb irbVar = new irb();
        view.setTag(R.id.theme_bind, irbVar);
        return irbVar;
    }

    public static jrb p(int i, int i2) {
        return new jrb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        mrb L = L(true, 1, hashSet);
        try {
            List j = gl.j();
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

    public static void s(ImageView imageView, int i, kqb kqbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, kqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, kqbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        l(editTextBoldCursor, 30, i, kqbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static hrb w(int i, View view) {
        irb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((hrb) o.c.get(i2)).l == i) {
                return (hrb) o.c.get(i2);
            }
        }
        hrb hrbVar = new hrb();
        hrbVar.l = i;
        o.c.add(hrbVar);
        return hrbVar;
    }

    public static void x(View view, Drawable drawable, int i, kqb kqbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, kqbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        l(editTextBoldCursor, 36, i, kqbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        l(editTextBoldCursor, 35, i, kqbVar);
    }
}
