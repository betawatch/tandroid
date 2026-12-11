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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class hxb {
    public static final gxb a = new gxb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, ewb ewbVar) {
        l(editTextBoldCursor, 34, i, ewbVar);
    }

    public static void B(View view, Drawable drawable, dxb dxbVar, ewb ewbVar) {
        view.setBackground(drawable);
        j(view, drawable, dxbVar, null, ewbVar);
    }

    public static void C(TextView textView, int i, ewb ewbVar) {
        n(textView, 3, i, -1, 0, 0.0f, ewbVar);
    }

    public static void D(TextView textView, int i, ewb ewbVar) {
        n(textView, 1, i, -1, 0, 0.0f, ewbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, ewb ewbVar) {
        editTextBoldCursor.v(jwb.w0(i, ewbVar), jwb.w0(i2, ewbVar), jwb.w0(i3, ewbVar));
        T(editTextBoldCursor, 31, i, ewbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, ewbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, ewbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, ewb ewbVar) {
        n(textView, 2, i, -1, 0, 0.0f, ewbVar);
    }

    public static void H(RecyclerView recyclerView, int i, ewb ewbVar) {
        l(recyclerView, 21, i, ewbVar);
    }

    public static void I(int i, ge5 ge5Var) {
        l(ge5Var, 20, i, null);
    }

    public static void J(ye9 ye9Var, int i, ewb ewbVar) {
        l(ye9Var, 20, i, ewbVar);
    }

    public static dxb K(float f, int i) {
        return new dxb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static gxb L(boolean z, int i, HashSet hashSet) {
        gxb gxbVar = a;
        if (gxbVar.e) {
            gxbVar = new gxb();
        }
        gxbVar.e = true;
        gxbVar.b = z;
        gxbVar.c = i;
        gxbVar.d = hashSet;
        gxbVar.a.clear();
        return gxbVar;
    }

    public static dxb M(int i) {
        return new dxb(i, -1, 0.0f, 0);
    }

    public static bxb N(View view, int i, int i2, int i3, int i4, float f, ewb ewbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        bxb[] bxbVarArr = o(view, true).a;
        bxb bxbVar = bxbVarArr[i];
        if (bxbVar == null) {
            bxbVar = new bxb();
            bxbVarArr[i] = bxbVar;
        }
        bxb bxbVar2 = bxbVar;
        bxbVar2.c(i2, i3, i4, f, ewbVar);
        bxbVar2.g = i5;
        bxbVar2.i = porterDuffColorFilter;
        return bxbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, ewb ewbVar) {
        radioButton.b(jwb.w0(i, ewbVar), jwb.w0(i2, ewbVar));
        l(radioButton, 23, i, ewbVar);
        l(radioButton, 24, i2, ewbVar);
    }

    public static int P(int i, int i2, int i3, float f, ewb ewbVar) {
        int w0 = jwb.w0(i, ewbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? w0 : awb.b(w0) : jwb.v(w0, jwb.w0(i2, ewbVar)) : vo2.f(f, w0, jwb.w0(i2, ewbVar)) : jwb.r1(f, w0) : vo2.o(w0, (int) f);
    }

    public static void Q(View view, pg0 pg0Var, dxb dxbVar, dxb dxbVar2) {
        R(view, pg0Var, dxbVar, dxbVar2, null);
    }

    public static void R(View view, Drawable drawable, dxb dxbVar, dxb dxbVar2, ewb ewbVar) {
        view.setBackground(drawable);
        j(view, drawable, dxbVar, dxbVar2, ewbVar);
    }

    public static void S(View view, bxb bxbVar, int i) {
        byte b2 = bxbVar.l;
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
                        if (view instanceof ye9) {
                            ((ye9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = bxbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != bxbVar.g) {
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
                                case ru7.S /* 30 */:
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

    public static bxb T(View view, int i, int i2, ewb ewbVar) {
        bxb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, ewbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(io ioVar, int i, ewb ewbVar) {
        m(ioVar, i, -1, 0, 0.0f, ewbVar);
    }

    public static void V(kua kuaVar, int i) {
        W(kuaVar, i, null);
    }

    public static void W(kua kuaVar, int i, ewb ewbVar) {
        m(kuaVar, i, -1, 0, 0.0f, ewbVar);
    }

    public static void X(TextView textView, int i, ewb ewbVar) {
        m(textView, i, -1, 0, 0.0f, ewbVar);
    }

    public static void Y(TextView textView, dxb dxbVar, ewb ewbVar) {
        m(textView, dxbVar.a, dxbVar.b, dxbVar.c, dxbVar.d, ewbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable W0 = jwb.W0(context, i, jwb.w0(i2, null));
        view.setBackground(W0);
        if (W0 == null) {
            return;
        }
        bxb T = T(view, 22, i2, null);
        T.j = new WeakReference(W0);
        T.g = jwb.x0(null, i2, false);
    }

    public static void a(a aVar, int i, ewb ewbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, ewbVar);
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
        cxb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                bxb bxbVar = o.a[i2];
                if (bxbVar != null && !bxbVar.a()) {
                    int b4 = bxbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == bxbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                bxbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == bxbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                bxbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == bxbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                bxbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == bxbVar.i) {
                                    if (b4 != bxbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, bxbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        bxbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            bxbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != bxbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        bxbVar.g = b4;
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
                            if (color != bxbVar.g) {
                            }
                            if (color != b4) {
                            }
                            bxbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == bxbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            bxbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof kua;
                        if (z2) {
                            textColor = ((kua) view).getTextColor();
                        } else if (view instanceof io) {
                            textColor = ((io) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (bxbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((kua) view).setTextColor(b4);
                                } else {
                                    ((io) view).setTextColor(b4);
                                }
                            }
                            bxbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    bxb bxbVar2 = (bxb) o.b.get(i4);
                    Drawable drawable = (Drawable) bxbVar2.j.get();
                    if (drawable == null || bxbVar2.a() || (!(bxbVar2.k || drawable.getColorFilter() == bxbVar2.i) || (b3 = bxbVar2.b()) == bxbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, bxbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        bxbVar2.i = porterDuffColorFilter2;
                        bxbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                bxb bxbVar3 = o.e;
                if (bxbVar3 != null && !bxbVar3.a()) {
                    int b5 = bxbVar3.b();
                    int t = t(o.d);
                    if (t == bxbVar3.g || t == b5) {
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
                        bxbVar3.g = b5;
                    }
                }
                bxb bxbVar4 = o.f;
                if (bxbVar4 != null && !bxbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = bxbVar4.b()) != bxbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    bxbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    bxb bxbVar5 = (bxb) o.c.get(i5);
                    if (!bxbVar5.a()) {
                        int b6 = bxbVar5.b();
                        if (bxbVar5.m) {
                            byte b7 = bxbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        e = ((a) view).s0;
                                        break;
                                    } else {
                                        i = bxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        e = ((a) view).t0;
                                        break;
                                    } else {
                                        i = bxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        e = ((a) view).q0;
                                        break;
                                    } else {
                                        i = bxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        e = ((a) view).r0;
                                        break;
                                    } else {
                                        i = bxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        e = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = bxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        e = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = bxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof ye9) {
                                                e = ((ye9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = bxbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                e = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = bxbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = bxbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = bxbVar5.g;
                                                e = ~i;
                                                break;
                                            } else {
                                                e = bxbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = bxbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = bxbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case ru7.S /* 30 */:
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
                                            i = bxbVar5.g;
                                            e = ~i;
                                            break;
                                    }
                            }
                            if (e != bxbVar5.g || e == b6) {
                                if (e != b6) {
                                    if (bxbVar5.m) {
                                        S(view, bxbVar5, b6);
                                    } else {
                                        fxb fxbVar = bxbVar5.o;
                                        if (fxbVar != null) {
                                            fxbVar.c(b6, view);
                                        }
                                    }
                                }
                                bxbVar5.g = b6;
                            }
                        } else {
                            exb exbVar = bxbVar5.n;
                            if (exbVar != null) {
                                e = exbVar.e(view);
                                if (e != bxbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                bxbVar5.g = b6;
                            } else {
                                i = bxbVar5.g;
                                e = ~i;
                                if (e != bxbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                bxbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, ewb ewbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, ewbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        gxb L = L(z, 0, null);
        try {
            List j = am.j();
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

    public static void c(rd5 rd5Var, int i) {
        l(rd5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        gxb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, ewb ewbVar) {
        l(aVar, 5, i, ewbVar);
    }

    public static dxb e(int i) {
        return new dxb(i, -1, 0.0f, 5);
    }

    public static void f(bxb bxbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(bxbVar.a));
        int i = bxbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static dxb g(int i, int i2) {
        return new dxb(i, -1, i2, 1);
    }

    public static void h(int i, ewb ewbVar, View view) {
        int P = P(i, -1, 0, 0.0f, ewbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, ewbVar, P, null);
    }

    public static void i(View view, dxb dxbVar, ewb ewbVar) {
        int i = dxbVar.a;
        int i2 = dxbVar.b;
        byte b2 = dxbVar.c;
        float f = dxbVar.d;
        int P = P(i, i2, b2, f, ewbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, ewbVar, P, null);
    }

    public static void j(View view, Drawable drawable, dxb dxbVar, dxb dxbVar2, ewb ewbVar) {
        cxb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (dxbVar != null) {
                bxb bxbVar = new bxb();
                o.e = bxbVar;
                bxbVar.c(dxbVar.a, dxbVar.b, dxbVar.c, dxbVar.d, ewbVar);
                bxbVar.g = t(drawable);
            }
            if (dxbVar2 != null) {
                bxb bxbVar2 = new bxb();
                o.f = bxbVar2;
                bxbVar2.c(dxbVar2.a, dxbVar2.b, dxbVar2.c, dxbVar2.d, ewbVar);
                bxbVar2.g = bxbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, ewb ewbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, ewbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        cxb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        bxb bxbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            bxb bxbVar2 = (bxb) o.b.get(size);
            Drawable drawable2 = (Drawable) bxbVar2.j.get();
            if (drawable2 == drawable) {
                bxbVar = bxbVar2;
            } else if (drawable2 == null || (!bxbVar2.k && drawable2.getColorFilter() != bxbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (bxbVar == null) {
            bxbVar = new bxb();
            bxbVar.j = new WeakReference(drawable);
            o.b.add(bxbVar);
        }
        bxb bxbVar3 = bxbVar;
        bxbVar3.c(i, i2, i3, f, ewbVar);
        bxbVar3.g = P;
        bxbVar3.i = porterDuffColorFilter;
        bxbVar3.h = mode;
        bxbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, ewb ewbVar) {
        bxb T = T(view, i, i2, ewbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, ewb ewbVar) {
        int P = P(i, i2, i3, f, ewbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof kua) {
            ((kua) view).setTextColor(P);
        } else {
            ((io) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, ewbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, ewb ewbVar) {
        int P = P(i2, i3, i4, f, ewbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, ewbVar, P, null);
    }

    public static cxb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof cxb) {
            return (cxb) tag;
        }
        if (!z) {
            return null;
        }
        cxb cxbVar = new cxb();
        view.setTag(R.id.theme_bind, cxbVar);
        return cxbVar;
    }

    public static dxb p(int i, int i2) {
        return new dxb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        gxb L = L(true, 1, hashSet);
        try {
            List j = am.j();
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

    public static void s(ImageView imageView, int i, ewb ewbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, ewbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, ewbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, ewb ewbVar) {
        l(editTextBoldCursor, 30, i, ewbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bxb w(int i, View view) {
        cxb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((bxb) o.c.get(i2)).l == i) {
                return (bxb) o.c.get(i2);
            }
        }
        bxb bxbVar = new bxb();
        bxbVar.l = i;
        o.c.add(bxbVar);
        return bxbVar;
    }

    public static void x(View view, Drawable drawable, int i, ewb ewbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, ewbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, ewb ewbVar) {
        l(editTextBoldCursor, 36, i, ewbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, ewb ewbVar) {
        l(editTextBoldCursor, 35, i, ewbVar);
    }
}
