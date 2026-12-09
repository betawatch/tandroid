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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class lxb {
    public static final kxb a = new kxb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        l(editTextBoldCursor, 34, i, iwbVar);
    }

    public static void B(View view, Drawable drawable, hxb hxbVar, iwb iwbVar) {
        view.setBackground(drawable);
        j(view, drawable, hxbVar, null, iwbVar);
    }

    public static void C(TextView textView, int i, iwb iwbVar) {
        n(textView, 3, i, -1, 0, 0.0f, iwbVar);
    }

    public static void D(TextView textView, int i, iwb iwbVar) {
        n(textView, 1, i, -1, 0, 0.0f, iwbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, iwb iwbVar) {
        editTextBoldCursor.v(nwb.w0(i, iwbVar), nwb.w0(i2, iwbVar), nwb.w0(i3, iwbVar));
        T(editTextBoldCursor, 31, i, iwbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, iwbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, iwbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, iwb iwbVar) {
        n(textView, 2, i, -1, 0, 0.0f, iwbVar);
    }

    public static void H(RecyclerView recyclerView, int i, iwb iwbVar) {
        l(recyclerView, 21, i, iwbVar);
    }

    public static void I(int i, ge5 ge5Var) {
        l(ge5Var, 20, i, null);
    }

    public static void J(hf9 hf9Var, int i, iwb iwbVar) {
        l(hf9Var, 20, i, iwbVar);
    }

    public static hxb K(float f, int i) {
        return new hxb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kxb L(boolean z, int i, HashSet hashSet) {
        kxb kxbVar = a;
        if (kxbVar.e) {
            kxbVar = new kxb();
        }
        kxbVar.e = true;
        kxbVar.b = z;
        kxbVar.c = i;
        kxbVar.d = hashSet;
        kxbVar.a.clear();
        return kxbVar;
    }

    public static hxb M(int i) {
        return new hxb(i, -1, 0.0f, 0);
    }

    public static fxb N(View view, int i, int i2, int i3, int i4, float f, iwb iwbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        fxb[] fxbVarArr = o(view, true).a;
        fxb fxbVar = fxbVarArr[i];
        if (fxbVar == null) {
            fxbVar = new fxb();
            fxbVarArr[i] = fxbVar;
        }
        fxb fxbVar2 = fxbVar;
        fxbVar2.c(i2, i3, i4, f, iwbVar);
        fxbVar2.g = i5;
        fxbVar2.i = porterDuffColorFilter;
        return fxbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, iwb iwbVar) {
        radioButton.b(nwb.w0(i, iwbVar), nwb.w0(i2, iwbVar));
        l(radioButton, 23, i, iwbVar);
        l(radioButton, 24, i2, iwbVar);
    }

    public static int P(int i, int i2, int i3, float f, iwb iwbVar) {
        int w0 = nwb.w0(i, iwbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? w0 : ewb.b(w0) : nwb.v(w0, nwb.w0(i2, iwbVar)) : vo2.f(f, w0, nwb.w0(i2, iwbVar)) : nwb.r1(f, w0) : vo2.o(w0, (int) f);
    }

    public static void Q(View view, pg0 pg0Var, hxb hxbVar, hxb hxbVar2) {
        R(view, pg0Var, hxbVar, hxbVar2, null);
    }

    public static void R(View view, Drawable drawable, hxb hxbVar, hxb hxbVar2, iwb iwbVar) {
        view.setBackground(drawable);
        j(view, drawable, hxbVar, hxbVar2, iwbVar);
    }

    public static void S(View view, fxb fxbVar, int i) {
        byte b2 = fxbVar.l;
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
                        if (view instanceof hf9) {
                            ((hf9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = fxbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != fxbVar.g) {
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
                                case dv7.S /* 30 */:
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

    public static fxb T(View view, int i, int i2, iwb iwbVar) {
        fxb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, iwbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(io ioVar, int i, iwb iwbVar) {
        m(ioVar, i, -1, 0, 0.0f, iwbVar);
    }

    public static void V(qua quaVar, int i) {
        W(quaVar, i, null);
    }

    public static void W(qua quaVar, int i, iwb iwbVar) {
        m(quaVar, i, -1, 0, 0.0f, iwbVar);
    }

    public static void X(TextView textView, int i, iwb iwbVar) {
        m(textView, i, -1, 0, 0.0f, iwbVar);
    }

    public static void Y(TextView textView, hxb hxbVar, iwb iwbVar) {
        m(textView, hxbVar.a, hxbVar.b, hxbVar.c, hxbVar.d, iwbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable W0 = nwb.W0(context, i, nwb.w0(i2, null));
        view.setBackground(W0);
        if (W0 == null) {
            return;
        }
        fxb T = T(view, 22, i2, null);
        T.j = new WeakReference(W0);
        T.g = nwb.x0(null, i2, false);
    }

    public static void a(a aVar, int i, iwb iwbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, iwbVar);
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
        gxb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                fxb fxbVar = o.a[i2];
                if (fxbVar != null && !fxbVar.a()) {
                    int b4 = fxbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == fxbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                fxbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == fxbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                fxbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == fxbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                fxbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == fxbVar.i) {
                                    if (b4 != fxbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, fxbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        fxbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            fxbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != fxbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        fxbVar.g = b4;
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
                            if (color != fxbVar.g) {
                            }
                            if (color != b4) {
                            }
                            fxbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == fxbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            fxbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof qua;
                        if (z2) {
                            textColor = ((qua) view).getTextColor();
                        } else if (view instanceof io) {
                            textColor = ((io) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (fxbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((qua) view).setTextColor(b4);
                                } else {
                                    ((io) view).setTextColor(b4);
                                }
                            }
                            fxbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    fxb fxbVar2 = (fxb) o.b.get(i4);
                    Drawable drawable = (Drawable) fxbVar2.j.get();
                    if (drawable == null || fxbVar2.a() || (!(fxbVar2.k || drawable.getColorFilter() == fxbVar2.i) || (b3 = fxbVar2.b()) == fxbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, fxbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        fxbVar2.i = porterDuffColorFilter2;
                        fxbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                fxb fxbVar3 = o.e;
                if (fxbVar3 != null && !fxbVar3.a()) {
                    int b5 = fxbVar3.b();
                    int t = t(o.d);
                    if (t == fxbVar3.g || t == b5) {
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
                        fxbVar3.g = b5;
                    }
                }
                fxb fxbVar4 = o.f;
                if (fxbVar4 != null && !fxbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = fxbVar4.b()) != fxbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    fxbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    fxb fxbVar5 = (fxb) o.c.get(i5);
                    if (!fxbVar5.a()) {
                        int b6 = fxbVar5.b();
                        if (fxbVar5.m) {
                            byte b7 = fxbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        e = ((a) view).s0;
                                        break;
                                    } else {
                                        i = fxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        e = ((a) view).t0;
                                        break;
                                    } else {
                                        i = fxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        e = ((a) view).q0;
                                        break;
                                    } else {
                                        i = fxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        e = ((a) view).r0;
                                        break;
                                    } else {
                                        i = fxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        e = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = fxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        e = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = fxbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof hf9) {
                                                e = ((hf9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = fxbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                e = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = fxbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = fxbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = fxbVar5.g;
                                                e = ~i;
                                                break;
                                            } else {
                                                e = fxbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = fxbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = fxbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case dv7.S /* 30 */:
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
                                            i = fxbVar5.g;
                                            e = ~i;
                                            break;
                                    }
                            }
                            if (e != fxbVar5.g || e == b6) {
                                if (e != b6) {
                                    if (fxbVar5.m) {
                                        S(view, fxbVar5, b6);
                                    } else {
                                        jxb jxbVar = fxbVar5.o;
                                        if (jxbVar != null) {
                                            jxbVar.c(b6, view);
                                        }
                                    }
                                }
                                fxbVar5.g = b6;
                            }
                        } else {
                            ixb ixbVar = fxbVar5.n;
                            if (ixbVar != null) {
                                e = ixbVar.e(view);
                                if (e != fxbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                fxbVar5.g = b6;
                            } else {
                                i = fxbVar5.g;
                                e = ~i;
                                if (e != fxbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                fxbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, iwb iwbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, iwbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        kxb L = L(z, 0, null);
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

    public static void c(rd5 rd5Var, int i) {
        l(rd5Var, 5, i, null);
    }

    public static void c0(ViewGroup viewGroup, boolean z) {
        kxb L = L(z, 0, null);
        try {
            L.b(viewGroup);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, iwb iwbVar) {
        l(aVar, 5, i, iwbVar);
    }

    public static hxb e(int i) {
        return new hxb(i, -1, 0.0f, 5);
    }

    public static void f(fxb fxbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(fxbVar.a));
        int i = fxbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static hxb g(int i, int i2) {
        return new hxb(i, -1, i2, 1);
    }

    public static void h(int i, iwb iwbVar, View view) {
        int P = P(i, -1, 0, 0.0f, iwbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, iwbVar, P, null);
    }

    public static void i(View view, hxb hxbVar, iwb iwbVar) {
        int i = hxbVar.a;
        int i2 = hxbVar.b;
        byte b2 = hxbVar.c;
        float f = hxbVar.d;
        int P = P(i, i2, b2, f, iwbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, iwbVar, P, null);
    }

    public static void j(View view, Drawable drawable, hxb hxbVar, hxb hxbVar2, iwb iwbVar) {
        gxb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (hxbVar != null) {
                fxb fxbVar = new fxb();
                o.e = fxbVar;
                fxbVar.c(hxbVar.a, hxbVar.b, hxbVar.c, hxbVar.d, iwbVar);
                fxbVar.g = t(drawable);
            }
            if (hxbVar2 != null) {
                fxb fxbVar2 = new fxb();
                o.f = fxbVar2;
                fxbVar2.c(hxbVar2.a, hxbVar2.b, hxbVar2.c, hxbVar2.d, iwbVar);
                fxbVar2.g = fxbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, iwb iwbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, iwbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        gxb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        fxb fxbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            fxb fxbVar2 = (fxb) o.b.get(size);
            Drawable drawable2 = (Drawable) fxbVar2.j.get();
            if (drawable2 == drawable) {
                fxbVar = fxbVar2;
            } else if (drawable2 == null || (!fxbVar2.k && drawable2.getColorFilter() != fxbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (fxbVar == null) {
            fxbVar = new fxb();
            fxbVar.j = new WeakReference(drawable);
            o.b.add(fxbVar);
        }
        fxb fxbVar3 = fxbVar;
        fxbVar3.c(i, i2, i3, f, iwbVar);
        fxbVar3.g = P;
        fxbVar3.i = porterDuffColorFilter;
        fxbVar3.h = mode;
        fxbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, iwb iwbVar) {
        fxb T = T(view, i, i2, iwbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, iwb iwbVar) {
        int P = P(i, i2, i3, f, iwbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof qua) {
            ((qua) view).setTextColor(P);
        } else {
            ((io) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, iwbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, iwb iwbVar) {
        int P = P(i2, i3, i4, f, iwbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, iwbVar, P, null);
    }

    public static gxb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof gxb) {
            return (gxb) tag;
        }
        if (!z) {
            return null;
        }
        gxb gxbVar = new gxb();
        view.setTag(R.id.theme_bind, gxbVar);
        return gxbVar;
    }

    public static hxb p(int i, int i2) {
        return new hxb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        kxb L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, iwb iwbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, iwbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, iwbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        l(editTextBoldCursor, 30, i, iwbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static fxb w(int i, View view) {
        gxb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((fxb) o.c.get(i2)).l == i) {
                return (fxb) o.c.get(i2);
            }
        }
        fxb fxbVar = new fxb();
        fxbVar.l = i;
        o.c.add(fxbVar);
        return fxbVar;
    }

    public static void x(View view, Drawable drawable, int i, iwb iwbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, iwbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        l(editTextBoldCursor, 36, i, iwbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, iwb iwbVar) {
        l(editTextBoldCursor, 35, i, iwbVar);
    }
}
