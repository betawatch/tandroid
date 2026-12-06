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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class qwb {
    public static final pwb a = new pwb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        l(editTextBoldCursor, 34, i, nvbVar);
    }

    public static void B(View view, Drawable drawable, mwb mwbVar, nvb nvbVar) {
        view.setBackground(drawable);
        j(view, drawable, mwbVar, null, nvbVar);
    }

    public static void C(TextView textView, int i, nvb nvbVar) {
        n(textView, 3, i, -1, 0, 0.0f, nvbVar);
    }

    public static void D(TextView textView, int i, nvb nvbVar) {
        n(textView, 1, i, -1, 0, 0.0f, nvbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, nvb nvbVar) {
        editTextBoldCursor.v(svb.w0(i, nvbVar), svb.w0(i2, nvbVar), svb.w0(i3, nvbVar));
        T(editTextBoldCursor, 31, i, nvbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, nvbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, nvbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, nvb nvbVar) {
        n(textView, 2, i, -1, 0, 0.0f, nvbVar);
    }

    public static void H(RecyclerView recyclerView, int i, nvb nvbVar) {
        l(recyclerView, 21, i, nvbVar);
    }

    public static void I(int i, bd5 bd5Var) {
        l(bd5Var, 20, i, null);
    }

    public static void J(ce9 ce9Var, int i, nvb nvbVar) {
        l(ce9Var, 20, i, nvbVar);
    }

    public static mwb K(float f, int i) {
        return new mwb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static pwb L(boolean z, int i, HashSet hashSet) {
        pwb pwbVar = a;
        if (pwbVar.e) {
            pwbVar = new pwb();
        }
        pwbVar.e = true;
        pwbVar.b = z;
        pwbVar.c = i;
        pwbVar.d = hashSet;
        pwbVar.a.clear();
        return pwbVar;
    }

    public static mwb M(int i) {
        return new mwb(i, -1, 0.0f, 0);
    }

    public static kwb N(View view, int i, int i2, int i3, int i4, float f, nvb nvbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        kwb[] kwbVarArr = o(view, true).a;
        kwb kwbVar = kwbVarArr[i];
        if (kwbVar == null) {
            kwbVar = new kwb();
            kwbVarArr[i] = kwbVar;
        }
        kwb kwbVar2 = kwbVar;
        kwbVar2.c(i2, i3, i4, f, nvbVar);
        kwbVar2.g = i5;
        kwbVar2.i = porterDuffColorFilter;
        return kwbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, nvb nvbVar) {
        radioButton.b(svb.w0(i, nvbVar), svb.w0(i2, nvbVar));
        l(radioButton, 23, i, nvbVar);
        l(radioButton, 24, i2, nvbVar);
    }

    public static int P(int i, int i2, int i3, float f, nvb nvbVar) {
        int w0 = svb.w0(i, nvbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? w0 : jvb.b(w0) : svb.v(w0, svb.w0(i2, nvbVar)) : qo2.f(f, w0, svb.w0(i2, nvbVar)) : svb.r1(f, w0) : qo2.o(w0, (int) f);
    }

    public static void Q(View view, kg0 kg0Var, mwb mwbVar, mwb mwbVar2) {
        R(view, kg0Var, mwbVar, mwbVar2, null);
    }

    public static void R(View view, Drawable drawable, mwb mwbVar, mwb mwbVar2, nvb nvbVar) {
        view.setBackground(drawable);
        j(view, drawable, mwbVar, mwbVar2, nvbVar);
    }

    public static void S(View view, kwb kwbVar, int i) {
        byte b2 = kwbVar.l;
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
                        if (view instanceof ce9) {
                            ((ce9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = kwbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != kwbVar.g) {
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
                                case yt7.S /* 30 */:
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

    public static kwb T(View view, int i, int i2, nvb nvbVar) {
        kwb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, nvbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(ao aoVar, int i, nvb nvbVar) {
        m(aoVar, i, -1, 0, 0.0f, nvbVar);
    }

    public static void V(tta ttaVar, int i) {
        W(ttaVar, i, null);
    }

    public static void W(tta ttaVar, int i, nvb nvbVar) {
        m(ttaVar, i, -1, 0, 0.0f, nvbVar);
    }

    public static void X(TextView textView, int i, nvb nvbVar) {
        m(textView, i, -1, 0, 0.0f, nvbVar);
    }

    public static void Y(TextView textView, mwb mwbVar, nvb nvbVar) {
        m(textView, mwbVar.a, mwbVar.b, mwbVar.c, mwbVar.d, nvbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable W0 = svb.W0(context, i, svb.w0(i2, null));
        view.setBackground(W0);
        if (W0 == null) {
            return;
        }
        kwb T = T(view, 22, i2, null);
        T.j = new WeakReference(W0);
        T.g = svb.x0(null, i2, false);
    }

    public static void a(a aVar, int i, nvb nvbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, nvbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(View view) {
        int i;
        int h;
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
        lwb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                kwb kwbVar = o.a[i2];
                if (kwbVar != null && !kwbVar.a()) {
                    int b4 = kwbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == kwbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                kwbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == kwbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                kwbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == kwbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                kwbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == kwbVar.i) {
                                    if (b4 != kwbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, kwbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        kwbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            kwbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != kwbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        kwbVar.g = b4;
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
                            if (color != kwbVar.g) {
                            }
                            if (color != b4) {
                            }
                            kwbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == kwbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            kwbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof tta;
                        if (z2) {
                            textColor = ((tta) view).getTextColor();
                        } else if (view instanceof ao) {
                            textColor = ((ao) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (kwbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((tta) view).setTextColor(b4);
                                } else {
                                    ((ao) view).setTextColor(b4);
                                }
                            }
                            kwbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    kwb kwbVar2 = (kwb) o.b.get(i4);
                    Drawable drawable = (Drawable) kwbVar2.j.get();
                    if (drawable == null || kwbVar2.a() || (!(kwbVar2.k || drawable.getColorFilter() == kwbVar2.i) || (b3 = kwbVar2.b()) == kwbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, kwbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        kwbVar2.i = porterDuffColorFilter2;
                        kwbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                kwb kwbVar3 = o.e;
                if (kwbVar3 != null && !kwbVar3.a()) {
                    int b5 = kwbVar3.b();
                    int t = t(o.d);
                    if (t == kwbVar3.g || t == b5) {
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
                        kwbVar3.g = b5;
                    }
                }
                kwb kwbVar4 = o.f;
                if (kwbVar4 != null && !kwbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = kwbVar4.b()) != kwbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    kwbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    kwb kwbVar5 = (kwb) o.c.get(i5);
                    if (!kwbVar5.a()) {
                        int b6 = kwbVar5.b();
                        if (kwbVar5.m) {
                            byte b7 = kwbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        h = ((a) view).s0;
                                        break;
                                    } else {
                                        i = kwbVar5.g;
                                        h = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        h = ((a) view).t0;
                                        break;
                                    } else {
                                        i = kwbVar5.g;
                                        h = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        h = ((a) view).q0;
                                        break;
                                    } else {
                                        i = kwbVar5.g;
                                        h = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        h = ((a) view).r0;
                                        break;
                                    } else {
                                        i = kwbVar5.g;
                                        h = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        h = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = kwbVar5.g;
                                        h = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        h = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = kwbVar5.g;
                                        h = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof ce9) {
                                                h = ((ce9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = kwbVar5.g;
                                                h = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                h = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = kwbVar5.g;
                                                h = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = kwbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = kwbVar5.g;
                                                h = ~i;
                                                break;
                                            } else {
                                                h = kwbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                h = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = kwbVar5.g;
                                                h = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                h = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = kwbVar5.g;
                                                h = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case yt7.S /* 30 */:
                                                        h = editTextBoldCursor.getCursorColor();
                                                        break;
                                                    case 31:
                                                        h = editTextBoldCursor.getLineColor();
                                                        break;
                                                    case 32:
                                                        h = editTextBoldCursor.getActiveLineColor();
                                                        break;
                                                    case 33:
                                                        h = editTextBoldCursor.getErrorLineColor();
                                                        break;
                                                    case 34:
                                                        h = editTextBoldCursor.getHintColor();
                                                        break;
                                                    case 35:
                                                        h = editTextBoldCursor.getHeaderHintColor();
                                                        break;
                                                    case 36:
                                                        h = editTextBoldCursor.getHandlesColor();
                                                        break;
                                                }
                                            }
                                            i = kwbVar5.g;
                                            h = ~i;
                                            break;
                                    }
                            }
                            if (h != kwbVar5.g || h == b6) {
                                if (h != b6) {
                                    if (kwbVar5.m) {
                                        S(view, kwbVar5, b6);
                                    } else {
                                        owb owbVar = kwbVar5.o;
                                        if (owbVar != null) {
                                            owbVar.e(b6, view);
                                        }
                                    }
                                }
                                kwbVar5.g = b6;
                            }
                        } else {
                            nwb nwbVar = kwbVar5.n;
                            if (nwbVar != null) {
                                h = nwbVar.h(view);
                                if (h != kwbVar5.g) {
                                }
                                if (h != b6) {
                                }
                                kwbVar5.g = b6;
                            } else {
                                i = kwbVar5.g;
                                h = ~i;
                                if (h != kwbVar5.g) {
                                }
                                if (h != b6) {
                                }
                                kwbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, nvb nvbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, nvbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        pwb L = L(z, 0, null);
        try {
            List j = ul.j();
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

    public static void c(mc5 mc5Var, int i) {
        l(mc5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        pwb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, nvb nvbVar) {
        l(aVar, 5, i, nvbVar);
    }

    public static mwb e(int i) {
        return new mwb(i, -1, 0.0f, 5);
    }

    public static void f(kwb kwbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(kwbVar.a));
        int i = kwbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static mwb g(int i, int i2) {
        return new mwb(i, -1, i2, 1);
    }

    public static void h(int i, nvb nvbVar, View view) {
        int P = P(i, -1, 0, 0.0f, nvbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, nvbVar, P, null);
    }

    public static void i(View view, mwb mwbVar, nvb nvbVar) {
        int i = mwbVar.a;
        int i2 = mwbVar.b;
        byte b2 = mwbVar.c;
        float f = mwbVar.d;
        int P = P(i, i2, b2, f, nvbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, nvbVar, P, null);
    }

    public static void j(View view, Drawable drawable, mwb mwbVar, mwb mwbVar2, nvb nvbVar) {
        lwb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (mwbVar != null) {
                kwb kwbVar = new kwb();
                o.e = kwbVar;
                kwbVar.c(mwbVar.a, mwbVar.b, mwbVar.c, mwbVar.d, nvbVar);
                kwbVar.g = t(drawable);
            }
            if (mwbVar2 != null) {
                kwb kwbVar2 = new kwb();
                o.f = kwbVar2;
                kwbVar2.c(mwbVar2.a, mwbVar2.b, mwbVar2.c, mwbVar2.d, nvbVar);
                kwbVar2.g = kwbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, nvb nvbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, nvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        lwb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        kwb kwbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            kwb kwbVar2 = (kwb) o.b.get(size);
            Drawable drawable2 = (Drawable) kwbVar2.j.get();
            if (drawable2 == drawable) {
                kwbVar = kwbVar2;
            } else if (drawable2 == null || (!kwbVar2.k && drawable2.getColorFilter() != kwbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (kwbVar == null) {
            kwbVar = new kwb();
            kwbVar.j = new WeakReference(drawable);
            o.b.add(kwbVar);
        }
        kwb kwbVar3 = kwbVar;
        kwbVar3.c(i, i2, i3, f, nvbVar);
        kwbVar3.g = P;
        kwbVar3.i = porterDuffColorFilter;
        kwbVar3.h = mode;
        kwbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, nvb nvbVar) {
        kwb T = T(view, i, i2, nvbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, nvb nvbVar) {
        int P = P(i, i2, i3, f, nvbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof tta) {
            ((tta) view).setTextColor(P);
        } else {
            ((ao) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, nvbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, nvb nvbVar) {
        int P = P(i2, i3, i4, f, nvbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, nvbVar, P, null);
    }

    public static lwb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof lwb) {
            return (lwb) tag;
        }
        if (!z) {
            return null;
        }
        lwb lwbVar = new lwb();
        view.setTag(R.id.theme_bind, lwbVar);
        return lwbVar;
    }

    public static mwb p(int i, int i2) {
        return new mwb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        pwb L = L(true, 1, hashSet);
        try {
            List j = ul.j();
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

    public static void s(ImageView imageView, int i, nvb nvbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, nvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, nvbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        l(editTextBoldCursor, 30, i, nvbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kwb w(int i, View view) {
        lwb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((kwb) o.c.get(i2)).l == i) {
                return (kwb) o.c.get(i2);
            }
        }
        kwb kwbVar = new kwb();
        kwbVar.l = i;
        o.c.add(kwbVar);
        return kwbVar;
    }

    public static void x(View view, Drawable drawable, int i, nvb nvbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, nvbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        l(editTextBoldCursor, 36, i, nvbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, nvb nvbVar) {
        l(editTextBoldCursor, 35, i, nvbVar);
    }
}
