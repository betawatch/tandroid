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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ane {
    public static final zme a = new zme();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        l(editTextBoldCursor, 34, i, uleVar);
    }

    public static void B(View view, Drawable drawable, wme wmeVar, ule uleVar) {
        view.setBackground(drawable);
        j(view, drawable, wmeVar, null, uleVar);
    }

    public static void C(TextView textView, int i, ule uleVar) {
        n(textView, 3, i, -1, 0, 0.0f, uleVar);
    }

    public static void D(TextView textView, int i, ule uleVar) {
        n(textView, 1, i, -1, 0, 0.0f, uleVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, ule uleVar) {
        editTextBoldCursor.v(yle.u0(i, uleVar), yle.u0(i2, uleVar), yle.u0(i3, uleVar));
        T(editTextBoldCursor, 31, i, uleVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, uleVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, uleVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, ule uleVar) {
        n(textView, 2, i, -1, 0, 0.0f, uleVar);
    }

    public static void H(RecyclerView recyclerView, int i, ule uleVar) {
        l(recyclerView, 21, i, uleVar);
    }

    public static void I(int i, qx qxVar) {
        l(qxVar, 20, i, null);
    }

    public static void J(ch9 ch9Var, int i, ule uleVar) {
        l(ch9Var, 20, i, uleVar);
    }

    public static wme K(float f, int i) {
        return new wme(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zme L(boolean z, int i, HashSet hashSet) {
        zme zmeVar = a;
        if (zmeVar.e) {
            zmeVar = new zme();
        }
        zmeVar.e = true;
        zmeVar.b = z;
        zmeVar.c = i;
        zmeVar.d = hashSet;
        zmeVar.a.clear();
        return zmeVar;
    }

    public static wme M(int i) {
        return new wme(i, -1, 0.0f, 0);
    }

    public static ume N(View view, int i, int i2, int i3, int i4, float f, ule uleVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        ume[] umeVarArr = o(view, true).a;
        ume umeVar = umeVarArr[i];
        if (umeVar == null) {
            umeVar = new ume();
            umeVarArr[i] = umeVar;
        }
        ume umeVar2 = umeVar;
        umeVar2.c(i2, i3, i4, f, uleVar);
        umeVar2.g = i5;
        umeVar2.i = porterDuffColorFilter;
        return umeVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, ule uleVar) {
        radioButton.b(yle.u0(i, uleVar), yle.u0(i2, uleVar));
        l(radioButton, 23, i, uleVar);
        l(radioButton, 24, i2, uleVar);
    }

    public static int P(int i, int i2, int i3, float f, ule uleVar) {
        int u0 = yle.u0(i, uleVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : qle.b(u0) : yle.s(u0, yle.u0(i2, uleVar)) : so2.f(f, u0, yle.u0(i2, uleVar)) : yle.q1(f, u0) : so2.p(u0, (int) f);
    }

    public static void Q(View view, qw9 qw9Var, wme wmeVar, wme wmeVar2) {
        R(view, qw9Var, wmeVar, wmeVar2, null);
    }

    public static void R(View view, Drawable drawable, wme wmeVar, wme wmeVar2, ule uleVar) {
        view.setBackground(drawable);
        j(view, drawable, wmeVar, wmeVar2, uleVar);
    }

    public static void S(View view, ume umeVar, int i) {
        byte b2 = umeVar.l;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    ((a) view).M(i, b2 == 2);
                    break;
                }
                break;
            case 3:
            case 4:
                if (view instanceof a) {
                    ((a) view).L(i, b2 == 4);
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
                        if (view instanceof ch9) {
                            ((ch9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = umeVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != umeVar.g) {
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
                                case ex7.S /* 30 */:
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

    public static ume T(View view, int i, int i2, ule uleVar) {
        ume w = w(i, view);
        w.c(i2, -1, 0, 0.0f, uleVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(vo voVar, int i, ule uleVar) {
        m(voVar, i, -1, 0, 0.0f, uleVar);
    }

    public static void V(bwa bwaVar, int i) {
        W(bwaVar, i, null);
    }

    public static void W(bwa bwaVar, int i, ule uleVar) {
        m(bwaVar, i, -1, 0, 0.0f, uleVar);
    }

    public static void X(TextView textView, int i, ule uleVar) {
        m(textView, i, -1, 0, 0.0f, uleVar);
    }

    public static void Y(TextView textView, wme wmeVar, ule uleVar) {
        m(textView, wmeVar.a, wmeVar.b, wmeVar.c, wmeVar.d, uleVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = yle.X0(context, i, yle.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        ume T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = yle.v0(null, i2, false);
    }

    public static void a(a aVar, int i, ule uleVar, boolean z) {
        l(aVar, z ? 4 : 3, i, uleVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(View view) {
        int i;
        int b2;
        int b3;
        boolean z;
        int b4;
        int textColor;
        int currentTextColor;
        int currentHintTextColor;
        int defaultColor;
        int color;
        a aVar;
        t5 t5Var;
        vme o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                ume umeVar = o.a[i2];
                if (umeVar != null && !umeVar.a()) {
                    int b5 = umeVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == umeVar.g || currentHintTextColor == b5)) {
                                if (currentHintTextColor != b5) {
                                    textView.setHintTextColor(b5);
                                }
                                umeVar.g = b5;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == umeVar.g || defaultColor == b5)) {
                                if (defaultColor != b5) {
                                    textView2.setLinkTextColor(b5);
                                }
                                umeVar.g = b5;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == umeVar.g || highlightColor == b5) {
                                if (highlightColor != b5) {
                                    textView3.setHighlightColor(b5);
                                }
                                umeVar.g = b5;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == umeVar.i) {
                                    if (b5 != umeVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b5, umeVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        umeVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            umeVar.g = b5;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.P0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != umeVar.g || color == b5) {
                                        if (color != b5) {
                                            view.setBackgroundColor(b5);
                                        }
                                        umeVar.g = b5;
                                    }
                                }
                            }
                            if ((view instanceof r6) && (aVar = ((r6) view).b) != null && aVar.P0 && (t5Var = aVar.J) != null && t5Var == view) {
                                color = t5Var == view ? aVar.x : 0;
                            } else {
                                Drawable background = view.getBackground();
                                if (background instanceof ColorDrawable) {
                                    color = ((ColorDrawable) background).getColor();
                                }
                            }
                            if (color != umeVar.g) {
                            }
                            if (color != b5) {
                            }
                            umeVar.g = b5;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == umeVar.g || currentTextColor == b5)) {
                            if (currentTextColor != b5) {
                                textView4.setTextColor(b5);
                            }
                            umeVar.g = b5;
                        }
                    } else {
                        boolean z2 = view instanceof bwa;
                        if (z2) {
                            textColor = ((bwa) view).getTextColor();
                        } else if (view instanceof vo) {
                            textColor = ((vo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (umeVar.g & 16777215) || i3 == (16777215 & b5)) {
                            if (textColor != b5) {
                                if (z2) {
                                    ((bwa) view).setTextColor(b5);
                                } else {
                                    ((vo) view).setTextColor(b5);
                                }
                            }
                            umeVar.g = b5;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    ume umeVar2 = (ume) o.b.get(i4);
                    Drawable drawable = (Drawable) umeVar2.j.get();
                    if (drawable == null || umeVar2.a() || (!(umeVar2.k || drawable.getColorFilter() == umeVar2.i) || (b4 = umeVar2.b()) == umeVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b4, umeVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        umeVar2.i = porterDuffColorFilter2;
                        umeVar2.g = b4;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                ume umeVar3 = o.e;
                if (umeVar3 != null && !umeVar3.a()) {
                    int b6 = umeVar3.b();
                    int t = t(o.d);
                    if (t == umeVar3.g || t == b6) {
                        if (t != b6) {
                            Drawable drawable2 = o.d;
                            Drawable drawable3 = drawable2 instanceof InsetDrawable ? ((InsetDrawable) drawable2).getDrawable() : drawable2;
                            if (drawable3 instanceof RippleDrawable) {
                                RippleDrawable rippleDrawable = (RippleDrawable) drawable3;
                                drawable3 = (rippleDrawable.getNumberOfLayers() <= 0 || rippleDrawable.getId(0) == 16908334) ? null : rippleDrawable.getDrawable(0);
                            }
                            if (drawable3 instanceof ShapeDrawable) {
                                ((ShapeDrawable) drawable3).getPaint().setColor(b6);
                                drawable2.invalidateSelf();
                            } else if (drawable3 instanceof ColorDrawable) {
                                ((ColorDrawable) drawable3).setColor(b6);
                            }
                        }
                        umeVar3.g = b6;
                    }
                }
                ume umeVar4 = o.f;
                if (umeVar4 != null && !umeVar4.a() && (o.d instanceof RippleDrawable) && (b3 = umeVar4.b()) != umeVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b3));
                    umeVar4.g = b3;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    ume umeVar5 = (ume) o.c.get(i5);
                    if (!umeVar5.a()) {
                        int b7 = umeVar5.b();
                        if (umeVar5.m) {
                            byte b8 = umeVar5.l;
                            switch (b8) {
                                case 1:
                                    if (view instanceof a) {
                                        b2 = ((a) view).v0;
                                        break;
                                    } else {
                                        i = umeVar5.g;
                                        b2 = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        b2 = ((a) view).w0;
                                        break;
                                    } else {
                                        i = umeVar5.g;
                                        b2 = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        b2 = ((a) view).t0;
                                        break;
                                    } else {
                                        i = umeVar5.g;
                                        b2 = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        b2 = ((a) view).u0;
                                        break;
                                    } else {
                                        i = umeVar5.g;
                                        b2 = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        b2 = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = umeVar5.g;
                                        b2 = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        b2 = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = umeVar5.g;
                                        b2 = ~i;
                                        break;
                                    }
                                default:
                                    switch (b8) {
                                        case 20:
                                            if (view instanceof ch9) {
                                                b2 = ((ch9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = umeVar5.g;
                                                b2 = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                b2 = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = umeVar5.g;
                                                b2 = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = umeVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = umeVar5.g;
                                                b2 = ~i;
                                                break;
                                            } else {
                                                b2 = umeVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                b2 = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = umeVar5.g;
                                                b2 = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                b2 = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = umeVar5.g;
                                                b2 = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b8) {
                                                    case ex7.S /* 30 */:
                                                        b2 = editTextBoldCursor.getCursorColor();
                                                        break;
                                                    case 31:
                                                        b2 = editTextBoldCursor.getLineColor();
                                                        break;
                                                    case 32:
                                                        b2 = editTextBoldCursor.getActiveLineColor();
                                                        break;
                                                    case 33:
                                                        b2 = editTextBoldCursor.getErrorLineColor();
                                                        break;
                                                    case 34:
                                                        b2 = editTextBoldCursor.getHintColor();
                                                        break;
                                                    case 35:
                                                        b2 = editTextBoldCursor.getHeaderHintColor();
                                                        break;
                                                    case 36:
                                                        b2 = editTextBoldCursor.getHandlesColor();
                                                        break;
                                                }
                                            }
                                            i = umeVar5.g;
                                            b2 = ~i;
                                            break;
                                    }
                            }
                            if (b2 != umeVar5.g || b2 == b7) {
                                if (b2 != b7) {
                                    if (umeVar5.m) {
                                        S(view, umeVar5, b7);
                                    } else {
                                        yme ymeVar = umeVar5.o;
                                        if (ymeVar != null) {
                                            ymeVar.a(b7, view);
                                        }
                                    }
                                }
                                umeVar5.g = b7;
                            }
                        } else {
                            xme xmeVar = umeVar5.n;
                            if (xmeVar != null) {
                                b2 = xmeVar.b(view);
                                if (b2 != umeVar5.g) {
                                }
                                if (b2 != b7) {
                                }
                                umeVar5.g = b7;
                            } else {
                                i = umeVar5.g;
                                b2 = ~i;
                                if (b2 != umeVar5.g) {
                                }
                                if (b2 != b7) {
                                }
                                umeVar5.g = b7;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, ule uleVar, boolean z) {
        l(aVar, z ? 2 : 1, i, uleVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        zme L = L(z, 0, null);
        try {
            List j = nm.j();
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

    public static void c(a01 a01Var, int i) {
        l(a01Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        zme L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, ule uleVar) {
        l(aVar, 5, i, uleVar);
    }

    public static wme e(int i) {
        return new wme(i, -1, 0.0f, 5);
    }

    public static void f(ume umeVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(umeVar.a));
        int i = umeVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static wme g(int i, int i2) {
        return new wme(i, -1, i2, 1);
    }

    public static void h(int i, ule uleVar, View view) {
        int P = P(i, -1, 0, 0.0f, uleVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, uleVar, P, null);
    }

    public static void i(View view, wme wmeVar, ule uleVar) {
        int i = wmeVar.a;
        int i2 = wmeVar.b;
        byte b2 = wmeVar.c;
        float f = wmeVar.d;
        int P = P(i, i2, b2, f, uleVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, uleVar, P, null);
    }

    public static void j(View view, Drawable drawable, wme wmeVar, wme wmeVar2, ule uleVar) {
        vme o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (wmeVar != null) {
                ume umeVar = new ume();
                o.e = umeVar;
                umeVar.c(wmeVar.a, wmeVar.b, wmeVar.c, wmeVar.d, uleVar);
                umeVar.g = t(drawable);
            }
            if (wmeVar2 != null) {
                ume umeVar2 = new ume();
                o.f = umeVar2;
                umeVar2.c(wmeVar2.a, wmeVar2.b, wmeVar2.c, wmeVar2.d, uleVar);
                umeVar2.g = umeVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, ule uleVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, uleVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        vme o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        ume umeVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ume umeVar2 = (ume) o.b.get(size);
            Drawable drawable2 = (Drawable) umeVar2.j.get();
            if (drawable2 == drawable) {
                umeVar = umeVar2;
            } else if (drawable2 == null || (!umeVar2.k && drawable2.getColorFilter() != umeVar2.i)) {
                o.b.remove(size);
            }
        }
        if (umeVar == null) {
            umeVar = new ume();
            umeVar.j = new WeakReference(drawable);
            o.b.add(umeVar);
        }
        ume umeVar3 = umeVar;
        umeVar3.c(i, i2, i3, f, uleVar);
        umeVar3.g = P;
        umeVar3.i = porterDuffColorFilter;
        umeVar3.h = mode;
        umeVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, ule uleVar) {
        ume T = T(view, i, i2, uleVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, ule uleVar) {
        int P = P(i, i2, i3, f, uleVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof bwa) {
            ((bwa) view).setTextColor(P);
        } else {
            ((vo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, uleVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, ule uleVar) {
        int P = P(i2, i3, i4, f, uleVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, uleVar, P, null);
    }

    public static vme o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof vme) {
            return (vme) tag;
        }
        if (!z) {
            return null;
        }
        vme vmeVar = new vme();
        view.setTag(R.id.theme_bind, vmeVar);
        return vmeVar;
    }

    public static wme p(int i, int i2) {
        return new wme(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        zme L = L(true, 1, hashSet);
        try {
            List j = nm.j();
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

    public static void s(ImageView imageView, int i, ule uleVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, uleVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, uleVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        l(editTextBoldCursor, 30, i, uleVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ume w(int i, View view) {
        vme o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((ume) o.c.get(i2)).l == i) {
                return (ume) o.c.get(i2);
            }
        }
        ume umeVar = new ume();
        umeVar.l = i;
        o.c.add(umeVar);
        return umeVar;
    }

    public static void x(View view, Drawable drawable, int i, ule uleVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, uleVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        l(editTextBoldCursor, 36, i, uleVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, ule uleVar) {
        l(editTextBoldCursor, 35, i, uleVar);
    }
}
