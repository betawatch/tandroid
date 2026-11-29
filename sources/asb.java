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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class asb {
    public static final zrb a = new zrb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        l(editTextBoldCursor, 34, i, wqbVar);
    }

    public static void B(View view, Drawable drawable, wrb wrbVar, wqb wqbVar) {
        view.setBackground(drawable);
        j(view, drawable, wrbVar, null, wqbVar);
    }

    public static void C(TextView textView, int i, wqb wqbVar) {
        n(textView, 3, i, -1, 0, 0.0f, wqbVar);
    }

    public static void D(TextView textView, int i, wqb wqbVar) {
        n(textView, 1, i, -1, 0, 0.0f, wqbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, wqb wqbVar) {
        editTextBoldCursor.u(brb.v0(i, wqbVar), brb.v0(i2, wqbVar), brb.v0(i3, wqbVar));
        T(editTextBoldCursor, 31, i, wqbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, wqbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, wqbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, wqb wqbVar) {
        n(textView, 2, i, -1, 0, 0.0f, wqbVar);
    }

    public static void H(RecyclerView recyclerView, int i, wqb wqbVar) {
        l(recyclerView, 21, i, wqbVar);
    }

    public static void I(int i, la5 la5Var) {
        l(la5Var, 20, i, null);
    }

    public static void J(u99 u99Var, int i, wqb wqbVar) {
        l(u99Var, 20, i, wqbVar);
    }

    public static wrb K(float f, int i) {
        return new wrb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zrb L(boolean z, int i, HashSet hashSet) {
        zrb zrbVar = a;
        if (zrbVar.e) {
            zrbVar = new zrb();
        }
        zrbVar.e = true;
        zrbVar.b = z;
        zrbVar.c = i;
        zrbVar.d = hashSet;
        zrbVar.a.clear();
        return zrbVar;
    }

    public static wrb M(int i) {
        return new wrb(i, -1, 0.0f, 0);
    }

    public static urb N(View view, int i, int i2, int i3, int i4, float f, wqb wqbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        urb[] urbVarArr = o(view, true).a;
        urb urbVar = urbVarArr[i];
        if (urbVar == null) {
            urbVar = new urb();
            urbVarArr[i] = urbVar;
        }
        urb urbVar2 = urbVar;
        urbVar2.c(i2, i3, i4, f, wqbVar);
        urbVar2.g = i5;
        urbVar2.i = porterDuffColorFilter;
        return urbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, wqb wqbVar) {
        radioButton.b(brb.v0(i, wqbVar), brb.v0(i2, wqbVar));
        l(radioButton, 23, i, wqbVar);
        l(radioButton, 24, i2, wqbVar);
    }

    public static int P(int i, int i2, int i3, float f, wqb wqbVar) {
        int v0 = brb.v0(i, wqbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? v0 : sqb.b(v0) : brb.v(v0, brb.v0(i2, wqbVar)) : co2.f(f, v0, brb.v0(i2, wqbVar)) : brb.p1(f, v0) : co2.p(v0, (int) f);
    }

    public static void Q(View view, hg0 hg0Var, wrb wrbVar, wrb wrbVar2) {
        R(view, hg0Var, wrbVar, wrbVar2, null);
    }

    public static void R(View view, Drawable drawable, wrb wrbVar, wrb wrbVar2, wqb wqbVar) {
        view.setBackground(drawable);
        j(view, drawable, wrbVar, wrbVar2, wqbVar);
    }

    public static void S(View view, urb urbVar, int i) {
        byte b2 = urbVar.l;
        switch (b2) {
            case 1:
            case 2:
                if (view instanceof a) {
                    ((a) view).I(i, b2 == 2);
                    break;
                }
                break;
            case 3:
            case 4:
                if (view instanceof a) {
                    ((a) view).H(i, b2 == 4);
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
                        if (view instanceof u99) {
                            ((u99) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = urbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != urbVar.g) {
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
                                case op7.S /* 30 */:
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

    public static urb T(View view, int i, int i2, wqb wqbVar) {
        urb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, wqbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(jo joVar, int i, wqb wqbVar) {
        m(joVar, i, -1, 0, 0.0f, wqbVar);
    }

    public static void V(yoa yoaVar, int i) {
        W(yoaVar, i, null);
    }

    public static void W(yoa yoaVar, int i, wqb wqbVar) {
        m(yoaVar, i, -1, 0, 0.0f, wqbVar);
    }

    public static void X(TextView textView, int i, wqb wqbVar) {
        m(textView, i, -1, 0, 0.0f, wqbVar);
    }

    public static void Y(TextView textView, wrb wrbVar, wqb wqbVar) {
        m(textView, wrbVar.a, wrbVar.b, wrbVar.c, wrbVar.d, wqbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = brb.V0(context, i, brb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        urb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = brb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, wqb wqbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, wqbVar);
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
        vrb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                urb urbVar = o.a[i2];
                if (urbVar != null && !urbVar.a()) {
                    int b4 = urbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == urbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                urbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == urbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                urbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == urbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                urbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == urbVar.i) {
                                    if (b4 != urbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, urbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        urbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            urbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != urbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        urbVar.g = b4;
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
                            if (color != urbVar.g) {
                            }
                            if (color != b4) {
                            }
                            urbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == urbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            urbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof yoa;
                        if (z2) {
                            textColor = ((yoa) view).getTextColor();
                        } else if (view instanceof jo) {
                            textColor = ((jo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (urbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((yoa) view).setTextColor(b4);
                                } else {
                                    ((jo) view).setTextColor(b4);
                                }
                            }
                            urbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    urb urbVar2 = (urb) o.b.get(i4);
                    Drawable drawable = (Drawable) urbVar2.j.get();
                    if (drawable == null || urbVar2.a() || (!(urbVar2.k || drawable.getColorFilter() == urbVar2.i) || (b3 = urbVar2.b()) == urbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, urbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        urbVar2.i = porterDuffColorFilter2;
                        urbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                urb urbVar3 = o.e;
                if (urbVar3 != null && !urbVar3.a()) {
                    int b5 = urbVar3.b();
                    int t = t(o.d);
                    if (t == urbVar3.g || t == b5) {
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
                        urbVar3.g = b5;
                    }
                }
                urb urbVar4 = o.f;
                if (urbVar4 != null && !urbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = urbVar4.b()) != urbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    urbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    urb urbVar5 = (urb) o.c.get(i5);
                    if (!urbVar5.a()) {
                        int b6 = urbVar5.b();
                        if (urbVar5.m) {
                            byte b7 = urbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        f = ((a) view).s0;
                                        break;
                                    } else {
                                        i = urbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        f = ((a) view).t0;
                                        break;
                                    } else {
                                        i = urbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        f = ((a) view).q0;
                                        break;
                                    } else {
                                        i = urbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        f = ((a) view).r0;
                                        break;
                                    } else {
                                        i = urbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        f = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = urbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        f = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = urbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof u99) {
                                                f = ((u99) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = urbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                f = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = urbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = urbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = urbVar5.g;
                                                f = ~i;
                                                break;
                                            } else {
                                                f = urbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = urbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = urbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case op7.S /* 30 */:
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
                                            i = urbVar5.g;
                                            f = ~i;
                                            break;
                                    }
                            }
                            if (f != urbVar5.g || f == b6) {
                                if (f != b6) {
                                    if (urbVar5.m) {
                                        S(view, urbVar5, b6);
                                    } else {
                                        yrb yrbVar = urbVar5.o;
                                        if (yrbVar != null) {
                                            yrbVar.a(b6, view);
                                        }
                                    }
                                }
                                urbVar5.g = b6;
                            }
                        } else {
                            xrb xrbVar = urbVar5.n;
                            if (xrbVar != null) {
                                f = xrbVar.f(view);
                                if (f != urbVar5.g) {
                                }
                                if (f != b6) {
                                }
                                urbVar5.g = b6;
                            } else {
                                i = urbVar5.g;
                                f = ~i;
                                if (f != urbVar5.g) {
                                }
                                if (f != b6) {
                                }
                                urbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, wqb wqbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, wqbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        zrb L = L(z, 0, null);
        try {
            List j = hm.j();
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

    public static void c(w95 w95Var, int i) {
        l(w95Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        zrb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, wqb wqbVar) {
        l(aVar, 5, i, wqbVar);
    }

    public static wrb e(int i) {
        return new wrb(i, -1, 0.0f, 5);
    }

    public static void f(urb urbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(urbVar.a));
        int i = urbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static wrb g(int i, int i2) {
        return new wrb(i, -1, i2, 1);
    }

    public static void h(int i, wqb wqbVar, View view) {
        int P = P(i, -1, 0, 0.0f, wqbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, wqbVar, P, null);
    }

    public static void i(View view, wrb wrbVar, wqb wqbVar) {
        int i = wrbVar.a;
        int i2 = wrbVar.b;
        byte b2 = wrbVar.c;
        float f = wrbVar.d;
        int P = P(i, i2, b2, f, wqbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, wqbVar, P, null);
    }

    public static void j(View view, Drawable drawable, wrb wrbVar, wrb wrbVar2, wqb wqbVar) {
        vrb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (wrbVar != null) {
                urb urbVar = new urb();
                o.e = urbVar;
                urbVar.c(wrbVar.a, wrbVar.b, wrbVar.c, wrbVar.d, wqbVar);
                urbVar.g = t(drawable);
            }
            if (wrbVar2 != null) {
                urb urbVar2 = new urb();
                o.f = urbVar2;
                urbVar2.c(wrbVar2.a, wrbVar2.b, wrbVar2.c, wrbVar2.d, wqbVar);
                urbVar2.g = urbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, wqb wqbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, wqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        vrb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        urb urbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            urb urbVar2 = (urb) o.b.get(size);
            Drawable drawable2 = (Drawable) urbVar2.j.get();
            if (drawable2 == drawable) {
                urbVar = urbVar2;
            } else if (drawable2 == null || (!urbVar2.k && drawable2.getColorFilter() != urbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (urbVar == null) {
            urbVar = new urb();
            urbVar.j = new WeakReference(drawable);
            o.b.add(urbVar);
        }
        urb urbVar3 = urbVar;
        urbVar3.c(i, i2, i3, f, wqbVar);
        urbVar3.g = P;
        urbVar3.i = porterDuffColorFilter;
        urbVar3.h = mode;
        urbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, wqb wqbVar) {
        urb T = T(view, i, i2, wqbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, wqb wqbVar) {
        int P = P(i, i2, i3, f, wqbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof yoa) {
            ((yoa) view).setTextColor(P);
        } else {
            ((jo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, wqbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, wqb wqbVar) {
        int P = P(i2, i3, i4, f, wqbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, wqbVar, P, null);
    }

    public static vrb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof vrb) {
            return (vrb) tag;
        }
        if (!z) {
            return null;
        }
        vrb vrbVar = new vrb();
        view.setTag(R.id.theme_bind, vrbVar);
        return vrbVar;
    }

    public static wrb p(int i, int i2) {
        return new wrb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        zrb L = L(true, 1, hashSet);
        try {
            List j = hm.j();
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

    public static void s(ImageView imageView, int i, wqb wqbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, wqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, wqbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        l(editTextBoldCursor, 30, i, wqbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static urb w(int i, View view) {
        vrb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((urb) o.c.get(i2)).l == i) {
                return (urb) o.c.get(i2);
            }
        }
        urb urbVar = new urb();
        urbVar.l = i;
        o.c.add(urbVar);
        return urbVar;
    }

    public static void x(View view, Drawable drawable, int i, wqb wqbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, wqbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        l(editTextBoldCursor, 36, i, wqbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, wqb wqbVar) {
        l(editTextBoldCursor, 35, i, wqbVar);
    }
}
