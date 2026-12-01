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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class aub {
    public static final ztb a = new ztb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, ysb ysbVar) {
        l(editTextBoldCursor, 34, i, ysbVar);
    }

    public static void B(View view, Drawable drawable, wtb wtbVar, ysb ysbVar) {
        view.setBackground(drawable);
        j(view, drawable, wtbVar, null, ysbVar);
    }

    public static void C(TextView textView, int i, ysb ysbVar) {
        n(textView, 3, i, -1, 0, 0.0f, ysbVar);
    }

    public static void D(TextView textView, int i, ysb ysbVar) {
        n(textView, 1, i, -1, 0, 0.0f, ysbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, ysb ysbVar) {
        editTextBoldCursor.u(ctb.v0(i, ysbVar), ctb.v0(i2, ysbVar), ctb.v0(i3, ysbVar));
        T(editTextBoldCursor, 31, i, ysbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, ysbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, ysbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, ysb ysbVar) {
        n(textView, 2, i, -1, 0, 0.0f, ysbVar);
    }

    public static void H(RecyclerView recyclerView, int i, ysb ysbVar) {
        l(recyclerView, 21, i, ysbVar);
    }

    public static void I(int i, sb5 sb5Var) {
        l(sb5Var, 20, i, null);
    }

    public static void J(tb9 tb9Var, int i, ysb ysbVar) {
        l(tb9Var, 20, i, ysbVar);
    }

    public static wtb K(float f, int i) {
        return new wtb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ztb L(boolean z, int i, HashSet hashSet) {
        ztb ztbVar = a;
        if (ztbVar.e) {
            ztbVar = new ztb();
        }
        ztbVar.e = true;
        ztbVar.b = z;
        ztbVar.c = i;
        ztbVar.d = hashSet;
        ztbVar.a.clear();
        return ztbVar;
    }

    public static wtb M(int i) {
        return new wtb(i, -1, 0.0f, 0);
    }

    public static utb N(View view, int i, int i2, int i3, int i4, float f, ysb ysbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        utb[] utbVarArr = o(view, true).a;
        utb utbVar = utbVarArr[i];
        if (utbVar == null) {
            utbVar = new utb();
            utbVarArr[i] = utbVar;
        }
        utb utbVar2 = utbVar;
        utbVar2.c(i2, i3, i4, f, ysbVar);
        utbVar2.g = i5;
        utbVar2.i = porterDuffColorFilter;
        return utbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, ysb ysbVar) {
        radioButton.b(ctb.v0(i, ysbVar), ctb.v0(i2, ysbVar));
        l(radioButton, 23, i, ysbVar);
        l(radioButton, 24, i2, ysbVar);
    }

    public static int P(int i, int i2, int i3, float f, ysb ysbVar) {
        int v0 = ctb.v0(i, ysbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? v0 : usb.b(v0) : ctb.v(v0, ctb.v0(i2, ysbVar)) : yn2.f(f, v0, ctb.v0(i2, ysbVar)) : ctb.p1(f, v0) : yn2.o(v0, (int) f);
    }

    public static void Q(View view, rf0 rf0Var, wtb wtbVar, wtb wtbVar2) {
        R(view, rf0Var, wtbVar, wtbVar2, null);
    }

    public static void R(View view, Drawable drawable, wtb wtbVar, wtb wtbVar2, ysb ysbVar) {
        view.setBackground(drawable);
        j(view, drawable, wtbVar, wtbVar2, ysbVar);
    }

    public static void S(View view, utb utbVar, int i) {
        byte b2 = utbVar.l;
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
                        if (view instanceof tb9) {
                            ((tb9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = utbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != utbVar.g) {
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
                                case nr7.S /* 30 */:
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

    public static utb T(View view, int i, int i2, ysb ysbVar) {
        utb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, ysbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(hn hnVar, int i, ysb ysbVar) {
        m(hnVar, i, -1, 0, 0.0f, ysbVar);
    }

    public static void V(dra draVar, int i) {
        W(draVar, i, null);
    }

    public static void W(dra draVar, int i, ysb ysbVar) {
        m(draVar, i, -1, 0, 0.0f, ysbVar);
    }

    public static void X(TextView textView, int i, ysb ysbVar) {
        m(textView, i, -1, 0, 0.0f, ysbVar);
    }

    public static void Y(TextView textView, wtb wtbVar, ysb ysbVar) {
        m(textView, wtbVar.a, wtbVar.b, wtbVar.c, wtbVar.d, ysbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = ctb.V0(context, i, ctb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        utb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = ctb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, ysb ysbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, ysbVar);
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
        vtb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                utb utbVar = o.a[i2];
                if (utbVar != null && !utbVar.a()) {
                    int b4 = utbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == utbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                utbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == utbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                utbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == utbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                utbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == utbVar.i) {
                                    if (b4 != utbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, utbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        utbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            utbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != utbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        utbVar.g = b4;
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
                            if (color != utbVar.g) {
                            }
                            if (color != b4) {
                            }
                            utbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == utbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            utbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof dra;
                        if (z2) {
                            textColor = ((dra) view).getTextColor();
                        } else if (view instanceof hn) {
                            textColor = ((hn) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (utbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((dra) view).setTextColor(b4);
                                } else {
                                    ((hn) view).setTextColor(b4);
                                }
                            }
                            utbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    utb utbVar2 = (utb) o.b.get(i4);
                    Drawable drawable = (Drawable) utbVar2.j.get();
                    if (drawable == null || utbVar2.a() || (!(utbVar2.k || drawable.getColorFilter() == utbVar2.i) || (b3 = utbVar2.b()) == utbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, utbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        utbVar2.i = porterDuffColorFilter2;
                        utbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                utb utbVar3 = o.e;
                if (utbVar3 != null && !utbVar3.a()) {
                    int b5 = utbVar3.b();
                    int t = t(o.d);
                    if (t == utbVar3.g || t == b5) {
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
                        utbVar3.g = b5;
                    }
                }
                utb utbVar4 = o.f;
                if (utbVar4 != null && !utbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = utbVar4.b()) != utbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    utbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    utb utbVar5 = (utb) o.c.get(i5);
                    if (!utbVar5.a()) {
                        int b6 = utbVar5.b();
                        if (utbVar5.m) {
                            byte b7 = utbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        e = ((a) view).s0;
                                        break;
                                    } else {
                                        i = utbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        e = ((a) view).t0;
                                        break;
                                    } else {
                                        i = utbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        e = ((a) view).q0;
                                        break;
                                    } else {
                                        i = utbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        e = ((a) view).r0;
                                        break;
                                    } else {
                                        i = utbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        e = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = utbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        e = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = utbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof tb9) {
                                                e = ((tb9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = utbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                e = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = utbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = utbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = utbVar5.g;
                                                e = ~i;
                                                break;
                                            } else {
                                                e = utbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = utbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = utbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case nr7.S /* 30 */:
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
                                            i = utbVar5.g;
                                            e = ~i;
                                            break;
                                    }
                            }
                            if (e != utbVar5.g || e == b6) {
                                if (e != b6) {
                                    if (utbVar5.m) {
                                        S(view, utbVar5, b6);
                                    } else {
                                        ytb ytbVar = utbVar5.o;
                                        if (ytbVar != null) {
                                            ytbVar.a(b6, view);
                                        }
                                    }
                                }
                                utbVar5.g = b6;
                            }
                        } else {
                            xtb xtbVar = utbVar5.n;
                            if (xtbVar != null) {
                                e = xtbVar.e(view);
                                if (e != utbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                utbVar5.g = b6;
                            } else {
                                i = utbVar5.g;
                                e = ~i;
                                if (e != utbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                utbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, ysb ysbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, ysbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        ztb L = L(z, 0, null);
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

    public static void c(db5 db5Var, int i) {
        l(db5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        ztb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, ysb ysbVar) {
        l(aVar, 5, i, ysbVar);
    }

    public static wtb e(int i) {
        return new wtb(i, -1, 0.0f, 5);
    }

    public static void f(utb utbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(utbVar.a));
        int i = utbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static wtb g(int i, int i2) {
        return new wtb(i, -1, i2, 1);
    }

    public static void h(int i, ysb ysbVar, View view) {
        int P = P(i, -1, 0, 0.0f, ysbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, ysbVar, P, null);
    }

    public static void i(View view, wtb wtbVar, ysb ysbVar) {
        int i = wtbVar.a;
        int i2 = wtbVar.b;
        byte b2 = wtbVar.c;
        float f = wtbVar.d;
        int P = P(i, i2, b2, f, ysbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, ysbVar, P, null);
    }

    public static void j(View view, Drawable drawable, wtb wtbVar, wtb wtbVar2, ysb ysbVar) {
        vtb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (wtbVar != null) {
                utb utbVar = new utb();
                o.e = utbVar;
                utbVar.c(wtbVar.a, wtbVar.b, wtbVar.c, wtbVar.d, ysbVar);
                utbVar.g = t(drawable);
            }
            if (wtbVar2 != null) {
                utb utbVar2 = new utb();
                o.f = utbVar2;
                utbVar2.c(wtbVar2.a, wtbVar2.b, wtbVar2.c, wtbVar2.d, ysbVar);
                utbVar2.g = utbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, ysb ysbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, ysbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        vtb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        utb utbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            utb utbVar2 = (utb) o.b.get(size);
            Drawable drawable2 = (Drawable) utbVar2.j.get();
            if (drawable2 == drawable) {
                utbVar = utbVar2;
            } else if (drawable2 == null || (!utbVar2.k && drawable2.getColorFilter() != utbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (utbVar == null) {
            utbVar = new utb();
            utbVar.j = new WeakReference(drawable);
            o.b.add(utbVar);
        }
        utb utbVar3 = utbVar;
        utbVar3.c(i, i2, i3, f, ysbVar);
        utbVar3.g = P;
        utbVar3.i = porterDuffColorFilter;
        utbVar3.h = mode;
        utbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, ysb ysbVar) {
        utb T = T(view, i, i2, ysbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, ysb ysbVar) {
        int P = P(i, i2, i3, f, ysbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof dra) {
            ((dra) view).setTextColor(P);
        } else {
            ((hn) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, ysbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, ysb ysbVar) {
        int P = P(i2, i3, i4, f, ysbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, ysbVar, P, null);
    }

    public static vtb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof vtb) {
            return (vtb) tag;
        }
        if (!z) {
            return null;
        }
        vtb vtbVar = new vtb();
        view.setTag(R.id.theme_bind, vtbVar);
        return vtbVar;
    }

    public static wtb p(int i, int i2) {
        return new wtb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        ztb L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, ysb ysbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, ysbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, ysbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, ysb ysbVar) {
        l(editTextBoldCursor, 30, i, ysbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static utb w(int i, View view) {
        vtb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((utb) o.c.get(i2)).l == i) {
                return (utb) o.c.get(i2);
            }
        }
        utb utbVar = new utb();
        utbVar.l = i;
        o.c.add(utbVar);
        return utbVar;
    }

    public static void x(View view, Drawable drawable, int i, ysb ysbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, ysbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, ysb ysbVar) {
        l(editTextBoldCursor, 36, i, ysbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, ysb ysbVar) {
        l(editTextBoldCursor, 35, i, ysbVar);
    }
}
