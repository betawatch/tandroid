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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class cke {
    public static final bke a = new bke();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        l(editTextBoldCursor, 34, i, wieVar);
    }

    public static void B(View view, Drawable drawable, yje yjeVar, wie wieVar) {
        view.setBackground(drawable);
        j(view, drawable, yjeVar, null, wieVar);
    }

    public static void C(TextView textView, int i, wie wieVar) {
        n(textView, 3, i, -1, 0, 0.0f, wieVar);
    }

    public static void D(TextView textView, int i, wie wieVar) {
        n(textView, 1, i, -1, 0, 0.0f, wieVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, wie wieVar) {
        editTextBoldCursor.v(aje.u0(i, wieVar), aje.u0(i2, wieVar), aje.u0(i3, wieVar));
        T(editTextBoldCursor, 31, i, wieVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, wieVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, wieVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, wie wieVar) {
        n(textView, 2, i, -1, 0, 0.0f, wieVar);
    }

    public static void H(RecyclerView recyclerView, int i, wie wieVar) {
        l(recyclerView, 21, i, wieVar);
    }

    public static void I(int i, qx qxVar) {
        l(qxVar, 20, i, null);
    }

    public static void J(kf9 kf9Var, int i, wie wieVar) {
        l(kf9Var, 20, i, wieVar);
    }

    public static yje K(float f, int i) {
        return new yje(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bke L(boolean z, int i, HashSet hashSet) {
        bke bkeVar = a;
        if (bkeVar.e) {
            bkeVar = new bke();
        }
        bkeVar.e = true;
        bkeVar.b = z;
        bkeVar.c = i;
        bkeVar.d = hashSet;
        bkeVar.a.clear();
        return bkeVar;
    }

    public static yje M(int i) {
        return new yje(i, -1, 0.0f, 0);
    }

    public static wje N(View view, int i, int i2, int i3, int i4, float f, wie wieVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        wje[] wjeVarArr = o(view, true).a;
        wje wjeVar = wjeVarArr[i];
        if (wjeVar == null) {
            wjeVar = new wje();
            wjeVarArr[i] = wjeVar;
        }
        wje wjeVar2 = wjeVar;
        wjeVar2.c(i2, i3, i4, f, wieVar);
        wjeVar2.g = i5;
        wjeVar2.i = porterDuffColorFilter;
        return wjeVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, wie wieVar) {
        radioButton.b(aje.u0(i, wieVar), aje.u0(i2, wieVar));
        l(radioButton, 23, i, wieVar);
        l(radioButton, 24, i2, wieVar);
    }

    public static int P(int i, int i2, int i3, float f, wie wieVar) {
        int u0 = aje.u0(i, wieVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : sie.b(u0) : aje.s(u0, aje.u0(i2, wieVar)) : ro2.f(f, u0, aje.u0(i2, wieVar)) : aje.q1(f, u0) : ro2.p(u0, (int) f);
    }

    public static void Q(View view, wu9 wu9Var, yje yjeVar, yje yjeVar2) {
        R(view, wu9Var, yjeVar, yjeVar2, null);
    }

    public static void R(View view, Drawable drawable, yje yjeVar, yje yjeVar2, wie wieVar) {
        view.setBackground(drawable);
        j(view, drawable, yjeVar, yjeVar2, wieVar);
    }

    public static void S(View view, wje wjeVar, int i) {
        byte b2 = wjeVar.l;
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
                        if (view instanceof kf9) {
                            ((kf9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = wjeVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != wjeVar.g) {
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
                                case yv7.S /* 30 */:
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

    public static wje T(View view, int i, int i2, wie wieVar) {
        wje w = w(i, view);
        w.c(i2, -1, 0, 0.0f, wieVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(vo voVar, int i, wie wieVar) {
        m(voVar, i, -1, 0, 0.0f, wieVar);
    }

    public static void V(hua huaVar, int i) {
        W(huaVar, i, null);
    }

    public static void W(hua huaVar, int i, wie wieVar) {
        m(huaVar, i, -1, 0, 0.0f, wieVar);
    }

    public static void X(TextView textView, int i, wie wieVar) {
        m(textView, i, -1, 0, 0.0f, wieVar);
    }

    public static void Y(TextView textView, yje yjeVar, wie wieVar) {
        m(textView, yjeVar.a, yjeVar.b, yjeVar.c, yjeVar.d, wieVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = aje.X0(context, i, aje.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        wje T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = aje.v0(null, i2, false);
    }

    public static void a(a aVar, int i, wie wieVar, boolean z) {
        l(aVar, z ? 4 : 3, i, wieVar);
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
        t5 t5Var;
        xje o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                wje wjeVar = o.a[i2];
                if (wjeVar != null && !wjeVar.a()) {
                    int b4 = wjeVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == wjeVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                wjeVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == wjeVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                wjeVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == wjeVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                wjeVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == wjeVar.i) {
                                    if (b4 != wjeVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, wjeVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        wjeVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            wjeVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.P0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != wjeVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        wjeVar.g = b4;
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
                            if (color != wjeVar.g) {
                            }
                            if (color != b4) {
                            }
                            wjeVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == wjeVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            wjeVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof hua;
                        if (z2) {
                            textColor = ((hua) view).getTextColor();
                        } else if (view instanceof vo) {
                            textColor = ((vo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (wjeVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((hua) view).setTextColor(b4);
                                } else {
                                    ((vo) view).setTextColor(b4);
                                }
                            }
                            wjeVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    wje wjeVar2 = (wje) o.b.get(i4);
                    Drawable drawable = (Drawable) wjeVar2.j.get();
                    if (drawable == null || wjeVar2.a() || (!(wjeVar2.k || drawable.getColorFilter() == wjeVar2.i) || (b3 = wjeVar2.b()) == wjeVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, wjeVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        wjeVar2.i = porterDuffColorFilter2;
                        wjeVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                wje wjeVar3 = o.e;
                if (wjeVar3 != null && !wjeVar3.a()) {
                    int b5 = wjeVar3.b();
                    int t = t(o.d);
                    if (t == wjeVar3.g || t == b5) {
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
                        wjeVar3.g = b5;
                    }
                }
                wje wjeVar4 = o.f;
                if (wjeVar4 != null && !wjeVar4.a() && (o.d instanceof RippleDrawable) && (b2 = wjeVar4.b()) != wjeVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    wjeVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    wje wjeVar5 = (wje) o.c.get(i5);
                    if (!wjeVar5.a()) {
                        int b6 = wjeVar5.b();
                        if (wjeVar5.m) {
                            byte b7 = wjeVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        f = ((a) view).v0;
                                        break;
                                    } else {
                                        i = wjeVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        f = ((a) view).w0;
                                        break;
                                    } else {
                                        i = wjeVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        f = ((a) view).t0;
                                        break;
                                    } else {
                                        i = wjeVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        f = ((a) view).u0;
                                        break;
                                    } else {
                                        i = wjeVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        f = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = wjeVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        f = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = wjeVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof kf9) {
                                                f = ((kf9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = wjeVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                f = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = wjeVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = wjeVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = wjeVar5.g;
                                                f = ~i;
                                                break;
                                            } else {
                                                f = wjeVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = wjeVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = wjeVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case yv7.S /* 30 */:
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
                                            i = wjeVar5.g;
                                            f = ~i;
                                            break;
                                    }
                            }
                            if (f != wjeVar5.g || f == b6) {
                                if (f != b6) {
                                    if (wjeVar5.m) {
                                        S(view, wjeVar5, b6);
                                    } else {
                                        ake akeVar = wjeVar5.o;
                                        if (akeVar != null) {
                                            akeVar.b(b6, view);
                                        }
                                    }
                                }
                                wjeVar5.g = b6;
                            }
                        } else {
                            zje zjeVar = wjeVar5.n;
                            if (zjeVar != null) {
                                f = zjeVar.f(view);
                                if (f != wjeVar5.g) {
                                }
                                if (f != b6) {
                                }
                                wjeVar5.g = b6;
                            } else {
                                i = wjeVar5.g;
                                f = ~i;
                                if (f != wjeVar5.g) {
                                }
                                if (f != b6) {
                                }
                                wjeVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, wie wieVar, boolean z) {
        l(aVar, z ? 2 : 1, i, wieVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        bke L = L(z, 0, null);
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
        bke L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, wie wieVar) {
        l(aVar, 5, i, wieVar);
    }

    public static yje e(int i) {
        return new yje(i, -1, 0.0f, 5);
    }

    public static void f(wje wjeVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(wjeVar.a));
        int i = wjeVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static yje g(int i, int i2) {
        return new yje(i, -1, i2, 1);
    }

    public static void h(int i, wie wieVar, View view) {
        int P = P(i, -1, 0, 0.0f, wieVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, wieVar, P, null);
    }

    public static void i(View view, yje yjeVar, wie wieVar) {
        int i = yjeVar.a;
        int i2 = yjeVar.b;
        byte b2 = yjeVar.c;
        float f = yjeVar.d;
        int P = P(i, i2, b2, f, wieVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, wieVar, P, null);
    }

    public static void j(View view, Drawable drawable, yje yjeVar, yje yjeVar2, wie wieVar) {
        xje o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (yjeVar != null) {
                wje wjeVar = new wje();
                o.e = wjeVar;
                wjeVar.c(yjeVar.a, yjeVar.b, yjeVar.c, yjeVar.d, wieVar);
                wjeVar.g = t(drawable);
            }
            if (yjeVar2 != null) {
                wje wjeVar2 = new wje();
                o.f = wjeVar2;
                wjeVar2.c(yjeVar2.a, yjeVar2.b, yjeVar2.c, yjeVar2.d, wieVar);
                wjeVar2.g = wjeVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, wie wieVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, wieVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        xje o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        wje wjeVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            wje wjeVar2 = (wje) o.b.get(size);
            Drawable drawable2 = (Drawable) wjeVar2.j.get();
            if (drawable2 == drawable) {
                wjeVar = wjeVar2;
            } else if (drawable2 == null || (!wjeVar2.k && drawable2.getColorFilter() != wjeVar2.i)) {
                o.b.remove(size);
            }
        }
        if (wjeVar == null) {
            wjeVar = new wje();
            wjeVar.j = new WeakReference(drawable);
            o.b.add(wjeVar);
        }
        wje wjeVar3 = wjeVar;
        wjeVar3.c(i, i2, i3, f, wieVar);
        wjeVar3.g = P;
        wjeVar3.i = porterDuffColorFilter;
        wjeVar3.h = mode;
        wjeVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, wie wieVar) {
        wje T = T(view, i, i2, wieVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, wie wieVar) {
        int P = P(i, i2, i3, f, wieVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof hua) {
            ((hua) view).setTextColor(P);
        } else {
            ((vo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, wieVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, wie wieVar) {
        int P = P(i2, i3, i4, f, wieVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, wieVar, P, null);
    }

    public static xje o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof xje) {
            return (xje) tag;
        }
        if (!z) {
            return null;
        }
        xje xjeVar = new xje();
        view.setTag(R.id.theme_bind, xjeVar);
        return xjeVar;
    }

    public static yje p(int i, int i2) {
        return new yje(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        bke L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, wie wieVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, wieVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, wieVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        l(editTextBoldCursor, 30, i, wieVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wje w(int i, View view) {
        xje o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((wje) o.c.get(i2)).l == i) {
                return (wje) o.c.get(i2);
            }
        }
        wje wjeVar = new wje();
        wjeVar.l = i;
        o.c.add(wjeVar);
        return wjeVar;
    }

    public static void x(View view, Drawable drawable, int i, wie wieVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, wieVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        l(editTextBoldCursor, 36, i, wieVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, wie wieVar) {
        l(editTextBoldCursor, 35, i, wieVar);
    }
}
