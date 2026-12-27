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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class qsd {
    public static final psd a = new psd();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, krd krdVar) {
        l(editTextBoldCursor, 34, i, krdVar);
    }

    public static void B(View view, Drawable drawable, msd msdVar, krd krdVar) {
        view.setBackground(drawable);
        j(view, drawable, msdVar, null, krdVar);
    }

    public static void C(TextView textView, int i, krd krdVar) {
        n(textView, 3, i, -1, 0, 0.0f, krdVar);
    }

    public static void D(TextView textView, int i, krd krdVar) {
        n(textView, 1, i, -1, 0, 0.0f, krdVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, krd krdVar) {
        editTextBoldCursor.v(ord.u0(i, krdVar), ord.u0(i2, krdVar), ord.u0(i3, krdVar));
        T(editTextBoldCursor, 31, i, krdVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, krdVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, krdVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, krd krdVar) {
        n(textView, 2, i, -1, 0, 0.0f, krdVar);
    }

    public static void H(RecyclerView recyclerView, int i, krd krdVar) {
        l(recyclerView, 21, i, krdVar);
    }

    public static void I(int i, yk5 yk5Var) {
        l(yk5Var, 20, i, null);
    }

    public static void J(oo9 oo9Var, int i, krd krdVar) {
        l(oo9Var, 20, i, krdVar);
    }

    public static msd K(float f, int i) {
        return new msd(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static psd L(boolean z, int i, HashSet hashSet) {
        psd psdVar = a;
        if (psdVar.e) {
            psdVar = new psd();
        }
        psdVar.e = true;
        psdVar.b = z;
        psdVar.c = i;
        psdVar.d = hashSet;
        psdVar.a.clear();
        return psdVar;
    }

    public static msd M(int i) {
        return new msd(i, -1, 0.0f, 0);
    }

    public static ksd N(View view, int i, int i2, int i3, int i4, float f, krd krdVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        ksd[] ksdVarArr = o(view, true).a;
        ksd ksdVar = ksdVarArr[i];
        if (ksdVar == null) {
            ksdVar = new ksd();
            ksdVarArr[i] = ksdVar;
        }
        ksd ksdVar2 = ksdVar;
        ksdVar2.c(i2, i3, i4, f, krdVar);
        ksdVar2.g = i5;
        ksdVar2.i = porterDuffColorFilter;
        return ksdVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, krd krdVar) {
        radioButton.b(ord.u0(i, krdVar), ord.u0(i2, krdVar));
        l(radioButton, 23, i, krdVar);
        l(radioButton, 24, i2, krdVar);
    }

    public static int P(int i, int i2, int i3, float f, krd krdVar) {
        int u0 = ord.u0(i, krdVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : grd.b(u0) : ord.s(u0, ord.u0(i2, krdVar)) : gr2.f(f, u0, ord.u0(i2, krdVar)) : ord.q1(f, u0) : gr2.p(u0, (int) f);
    }

    public static void Q(View view, e4a e4aVar, msd msdVar, msd msdVar2) {
        R(view, e4aVar, msdVar, msdVar2, null);
    }

    public static void R(View view, Drawable drawable, msd msdVar, msd msdVar2, krd krdVar) {
        view.setBackground(drawable);
        j(view, drawable, msdVar, msdVar2, krdVar);
    }

    public static void S(View view, ksd ksdVar, int i) {
        byte b2 = ksdVar.l;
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
                        if (view instanceof oo9) {
                            ((oo9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = ksdVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != ksdVar.g) {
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
                                case e38.S /* 30 */:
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

    public static ksd T(View view, int i, int i2, krd krdVar) {
        ksd w = w(i, view);
        w.c(i2, -1, 0, 0.0f, krdVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(ip ipVar, int i, krd krdVar) {
        m(ipVar, i, -1, 0, 0.0f, krdVar);
    }

    public static void V(i5b i5bVar, int i) {
        W(i5bVar, i, null);
    }

    public static void W(i5b i5bVar, int i, krd krdVar) {
        m(i5bVar, i, -1, 0, 0.0f, krdVar);
    }

    public static void X(TextView textView, int i, krd krdVar) {
        m(textView, i, -1, 0, 0.0f, krdVar);
    }

    public static void Y(TextView textView, msd msdVar, krd krdVar) {
        m(textView, msdVar.a, msdVar.b, msdVar.c, msdVar.d, krdVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = ord.X0(context, i, ord.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        ksd T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = ord.v0(null, i2, false);
    }

    public static void a(a aVar, int i, krd krdVar, boolean z) {
        l(aVar, z ? 4 : 3, i, krdVar);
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
        lsd o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                ksd ksdVar = o.a[i2];
                if (ksdVar != null && !ksdVar.a()) {
                    int b4 = ksdVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == ksdVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                ksdVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == ksdVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                ksdVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == ksdVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                ksdVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == ksdVar.i) {
                                    if (b4 != ksdVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, ksdVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        ksdVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            ksdVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.P0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != ksdVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        ksdVar.g = b4;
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
                            if (color != ksdVar.g) {
                            }
                            if (color != b4) {
                            }
                            ksdVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == ksdVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            ksdVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof i5b;
                        if (z2) {
                            textColor = ((i5b) view).getTextColor();
                        } else if (view instanceof ip) {
                            textColor = ((ip) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (ksdVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((i5b) view).setTextColor(b4);
                                } else {
                                    ((ip) view).setTextColor(b4);
                                }
                            }
                            ksdVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    ksd ksdVar2 = (ksd) o.b.get(i4);
                    Drawable drawable = (Drawable) ksdVar2.j.get();
                    if (drawable == null || ksdVar2.a() || (!(ksdVar2.k || drawable.getColorFilter() == ksdVar2.i) || (b3 = ksdVar2.b()) == ksdVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, ksdVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        ksdVar2.i = porterDuffColorFilter2;
                        ksdVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                ksd ksdVar3 = o.e;
                if (ksdVar3 != null && !ksdVar3.a()) {
                    int b5 = ksdVar3.b();
                    int t = t(o.d);
                    if (t == ksdVar3.g || t == b5) {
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
                        ksdVar3.g = b5;
                    }
                }
                ksd ksdVar4 = o.f;
                if (ksdVar4 != null && !ksdVar4.a() && (o.d instanceof RippleDrawable) && (b2 = ksdVar4.b()) != ksdVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    ksdVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    ksd ksdVar5 = (ksd) o.c.get(i5);
                    if (!ksdVar5.a()) {
                        int b6 = ksdVar5.b();
                        if (ksdVar5.m) {
                            byte b7 = ksdVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        e = ((a) view).v0;
                                        break;
                                    } else {
                                        i = ksdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        e = ((a) view).w0;
                                        break;
                                    } else {
                                        i = ksdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        e = ((a) view).t0;
                                        break;
                                    } else {
                                        i = ksdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        e = ((a) view).u0;
                                        break;
                                    } else {
                                        i = ksdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        e = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = ksdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        e = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = ksdVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof oo9) {
                                                e = ((oo9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = ksdVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                e = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = ksdVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = ksdVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = ksdVar5.g;
                                                e = ~i;
                                                break;
                                            } else {
                                                e = ksdVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = ksdVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = ksdVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case e38.S /* 30 */:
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
                                            i = ksdVar5.g;
                                            e = ~i;
                                            break;
                                    }
                            }
                            if (e != ksdVar5.g || e == b6) {
                                if (e != b6) {
                                    if (ksdVar5.m) {
                                        S(view, ksdVar5, b6);
                                    } else {
                                        osd osdVar = ksdVar5.o;
                                        if (osdVar != null) {
                                            osdVar.d(b6, view);
                                        }
                                    }
                                }
                                ksdVar5.g = b6;
                            }
                        } else {
                            nsd nsdVar = ksdVar5.n;
                            if (nsdVar != null) {
                                e = nsdVar.e(view);
                                if (e != ksdVar5.g) {
                                }
                                if (e != b6) {
                                }
                                ksdVar5.g = b6;
                            } else {
                                i = ksdVar5.g;
                                e = ~i;
                                if (e != ksdVar5.g) {
                                }
                                if (e != b6) {
                                }
                                ksdVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, krd krdVar, boolean z) {
        l(aVar, z ? 2 : 1, i, krdVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        psd L = L(z, 0, null);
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

    public static void c(ik5 ik5Var, int i) {
        l(ik5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        psd L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, krd krdVar) {
        l(aVar, 5, i, krdVar);
    }

    public static msd e(int i) {
        return new msd(i, -1, 0.0f, 5);
    }

    public static void f(ksd ksdVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(ksdVar.a));
        int i = ksdVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static msd g(int i, int i2) {
        return new msd(i, -1, i2, 1);
    }

    public static void h(int i, krd krdVar, View view) {
        int P = P(i, -1, 0, 0.0f, krdVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, krdVar, P, null);
    }

    public static void i(View view, msd msdVar, krd krdVar) {
        int i = msdVar.a;
        int i2 = msdVar.b;
        byte b2 = msdVar.c;
        float f = msdVar.d;
        int P = P(i, i2, b2, f, krdVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, krdVar, P, null);
    }

    public static void j(View view, Drawable drawable, msd msdVar, msd msdVar2, krd krdVar) {
        lsd o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (msdVar != null) {
                ksd ksdVar = new ksd();
                o.e = ksdVar;
                ksdVar.c(msdVar.a, msdVar.b, msdVar.c, msdVar.d, krdVar);
                ksdVar.g = t(drawable);
            }
            if (msdVar2 != null) {
                ksd ksdVar2 = new ksd();
                o.f = ksdVar2;
                ksdVar2.c(msdVar2.a, msdVar2.b, msdVar2.c, msdVar2.d, krdVar);
                ksdVar2.g = ksdVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, krd krdVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, krdVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        lsd o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        ksd ksdVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ksd ksdVar2 = (ksd) o.b.get(size);
            Drawable drawable2 = (Drawable) ksdVar2.j.get();
            if (drawable2 == drawable) {
                ksdVar = ksdVar2;
            } else if (drawable2 == null || (!ksdVar2.k && drawable2.getColorFilter() != ksdVar2.i)) {
                o.b.remove(size);
            }
        }
        if (ksdVar == null) {
            ksdVar = new ksd();
            ksdVar.j = new WeakReference(drawable);
            o.b.add(ksdVar);
        }
        ksd ksdVar3 = ksdVar;
        ksdVar3.c(i, i2, i3, f, krdVar);
        ksdVar3.g = P;
        ksdVar3.i = porterDuffColorFilter;
        ksdVar3.h = mode;
        ksdVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, krd krdVar) {
        ksd T = T(view, i, i2, krdVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, krd krdVar) {
        int P = P(i, i2, i3, f, krdVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof i5b) {
            ((i5b) view).setTextColor(P);
        } else {
            ((ip) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, krdVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, krd krdVar) {
        int P = P(i2, i3, i4, f, krdVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, krdVar, P, null);
    }

    public static lsd o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof lsd) {
            return (lsd) tag;
        }
        if (!z) {
            return null;
        }
        lsd lsdVar = new lsd();
        view.setTag(R.id.theme_bind, lsdVar);
        return lsdVar;
    }

    public static msd p(int i, int i2) {
        return new msd(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        psd L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, krd krdVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, krdVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, krdVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, krd krdVar) {
        l(editTextBoldCursor, 30, i, krdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ksd w(int i, View view) {
        lsd o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((ksd) o.c.get(i2)).l == i) {
                return (ksd) o.c.get(i2);
            }
        }
        ksd ksdVar = new ksd();
        ksdVar.l = i;
        o.c.add(ksdVar);
        return ksdVar;
    }

    public static void x(View view, Drawable drawable, int i, krd krdVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, krdVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, krd krdVar) {
        l(editTextBoldCursor, 36, i, krdVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, krd krdVar) {
        l(editTextBoldCursor, 35, i, krdVar);
    }
}
