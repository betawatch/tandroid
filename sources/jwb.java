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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class jwb {
    public static final iwb a = new iwb();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, hvb hvbVar) {
        l(editTextBoldCursor, 34, i, hvbVar);
    }

    public static void B(View view, Drawable drawable, fwb fwbVar, hvb hvbVar) {
        view.setBackground(drawable);
        j(view, drawable, fwbVar, null, hvbVar);
    }

    public static void C(TextView textView, int i, hvb hvbVar) {
        n(textView, 3, i, -1, 0, 0.0f, hvbVar);
    }

    public static void D(TextView textView, int i, hvb hvbVar) {
        n(textView, 1, i, -1, 0, 0.0f, hvbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, hvb hvbVar) {
        editTextBoldCursor.v(lvb.v0(i, hvbVar), lvb.v0(i2, hvbVar), lvb.v0(i3, hvbVar));
        T(editTextBoldCursor, 31, i, hvbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, hvbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, hvbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, hvb hvbVar) {
        n(textView, 2, i, -1, 0, 0.0f, hvbVar);
    }

    public static void H(RecyclerView recyclerView, int i, hvb hvbVar) {
        l(recyclerView, 21, i, hvbVar);
    }

    public static void I(int i, vc5 vc5Var) {
        l(vc5Var, 20, i, null);
    }

    public static void J(td9 td9Var, int i, hvb hvbVar) {
        l(td9Var, 20, i, hvbVar);
    }

    public static fwb K(float f, int i) {
        return new fwb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static iwb L(boolean z, int i, HashSet hashSet) {
        iwb iwbVar = a;
        if (iwbVar.e) {
            iwbVar = new iwb();
        }
        iwbVar.e = true;
        iwbVar.b = z;
        iwbVar.c = i;
        iwbVar.d = hashSet;
        iwbVar.a.clear();
        return iwbVar;
    }

    public static fwb M(int i) {
        return new fwb(i, -1, 0.0f, 0);
    }

    public static dwb N(View view, int i, int i2, int i3, int i4, float f, hvb hvbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        dwb[] dwbVarArr = o(view, true).a;
        dwb dwbVar = dwbVarArr[i];
        if (dwbVar == null) {
            dwbVar = new dwb();
            dwbVarArr[i] = dwbVar;
        }
        dwb dwbVar2 = dwbVar;
        dwbVar2.c(i2, i3, i4, f, hvbVar);
        dwbVar2.g = i5;
        dwbVar2.i = porterDuffColorFilter;
        return dwbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, hvb hvbVar) {
        radioButton.b(lvb.v0(i, hvbVar), lvb.v0(i2, hvbVar));
        l(radioButton, 23, i, hvbVar);
        l(radioButton, 24, i2, hvbVar);
    }

    public static int P(int i, int i2, int i3, float f, hvb hvbVar) {
        int v0 = lvb.v0(i, hvbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? v0 : dvb.b(v0) : lvb.v(v0, lvb.v0(i2, hvbVar)) : mo2.f(f, v0, lvb.v0(i2, hvbVar)) : lvb.p1(f, v0) : mo2.o(v0, (int) f);
    }

    public static void Q(View view, fg0 fg0Var, fwb fwbVar, fwb fwbVar2) {
        R(view, fg0Var, fwbVar, fwbVar2, null);
    }

    public static void R(View view, Drawable drawable, fwb fwbVar, fwb fwbVar2, hvb hvbVar) {
        view.setBackground(drawable);
        j(view, drawable, fwbVar, fwbVar2, hvbVar);
    }

    public static void S(View view, dwb dwbVar, int i) {
        byte b2 = dwbVar.l;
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
                        if (view instanceof td9) {
                            ((td9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = dwbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != dwbVar.g) {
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
                                case rt7.S /* 30 */:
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

    public static dwb T(View view, int i, int i2, hvb hvbVar) {
        dwb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, hvbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(vn vnVar, int i, hvb hvbVar) {
        m(vnVar, i, -1, 0, 0.0f, hvbVar);
    }

    public static void V(gta gtaVar, int i) {
        W(gtaVar, i, null);
    }

    public static void W(gta gtaVar, int i, hvb hvbVar) {
        m(gtaVar, i, -1, 0, 0.0f, hvbVar);
    }

    public static void X(TextView textView, int i, hvb hvbVar) {
        m(textView, i, -1, 0, 0.0f, hvbVar);
    }

    public static void Y(TextView textView, fwb fwbVar, hvb hvbVar) {
        m(textView, fwbVar.a, fwbVar.b, fwbVar.c, fwbVar.d, hvbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = lvb.V0(context, i, lvb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        dwb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = lvb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, hvb hvbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, hvbVar);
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
        ewb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                dwb dwbVar = o.a[i2];
                if (dwbVar != null && !dwbVar.a()) {
                    int b4 = dwbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == dwbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                dwbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == dwbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                dwbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == dwbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                dwbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == dwbVar.i) {
                                    if (b4 != dwbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, dwbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        dwbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            dwbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != dwbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        dwbVar.g = b4;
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
                            if (color != dwbVar.g) {
                            }
                            if (color != b4) {
                            }
                            dwbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == dwbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            dwbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof gta;
                        if (z2) {
                            textColor = ((gta) view).getTextColor();
                        } else if (view instanceof vn) {
                            textColor = ((vn) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (dwbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((gta) view).setTextColor(b4);
                                } else {
                                    ((vn) view).setTextColor(b4);
                                }
                            }
                            dwbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    dwb dwbVar2 = (dwb) o.b.get(i4);
                    Drawable drawable = (Drawable) dwbVar2.j.get();
                    if (drawable == null || dwbVar2.a() || (!(dwbVar2.k || drawable.getColorFilter() == dwbVar2.i) || (b3 = dwbVar2.b()) == dwbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, dwbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        dwbVar2.i = porterDuffColorFilter2;
                        dwbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                dwb dwbVar3 = o.e;
                if (dwbVar3 != null && !dwbVar3.a()) {
                    int b5 = dwbVar3.b();
                    int t = t(o.d);
                    if (t == dwbVar3.g || t == b5) {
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
                        dwbVar3.g = b5;
                    }
                }
                dwb dwbVar4 = o.f;
                if (dwbVar4 != null && !dwbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = dwbVar4.b()) != dwbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    dwbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    dwb dwbVar5 = (dwb) o.c.get(i5);
                    if (!dwbVar5.a()) {
                        int b6 = dwbVar5.b();
                        if (dwbVar5.m) {
                            byte b7 = dwbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        f = ((a) view).s0;
                                        break;
                                    } else {
                                        i = dwbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        f = ((a) view).t0;
                                        break;
                                    } else {
                                        i = dwbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        f = ((a) view).q0;
                                        break;
                                    } else {
                                        i = dwbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        f = ((a) view).r0;
                                        break;
                                    } else {
                                        i = dwbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        f = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = dwbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        f = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = dwbVar5.g;
                                        f = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof td9) {
                                                f = ((td9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = dwbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                f = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = dwbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = dwbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = dwbVar5.g;
                                                f = ~i;
                                                break;
                                            } else {
                                                f = dwbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = dwbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                f = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = dwbVar5.g;
                                                f = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case rt7.S /* 30 */:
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
                                            i = dwbVar5.g;
                                            f = ~i;
                                            break;
                                    }
                            }
                            if (f != dwbVar5.g || f == b6) {
                                if (f != b6) {
                                    if (dwbVar5.m) {
                                        S(view, dwbVar5, b6);
                                    } else {
                                        hwb hwbVar = dwbVar5.o;
                                        if (hwbVar != null) {
                                            hwbVar.e(b6, view);
                                        }
                                    }
                                }
                                dwbVar5.g = b6;
                            }
                        } else {
                            gwb gwbVar = dwbVar5.n;
                            if (gwbVar != null) {
                                f = gwbVar.f(view);
                                if (f != dwbVar5.g) {
                                }
                                if (f != b6) {
                                }
                                dwbVar5.g = b6;
                            } else {
                                i = dwbVar5.g;
                                f = ~i;
                                if (f != dwbVar5.g) {
                                }
                                if (f != b6) {
                                }
                                dwbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, hvb hvbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, hvbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        iwb L = L(z, 0, null);
        try {
            List j = pl.j();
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

    public static void c(gc5 gc5Var, int i) {
        l(gc5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        iwb L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, hvb hvbVar) {
        l(aVar, 5, i, hvbVar);
    }

    public static fwb e(int i) {
        return new fwb(i, -1, 0.0f, 5);
    }

    public static void f(dwb dwbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(dwbVar.a));
        int i = dwbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static fwb g(int i, int i2) {
        return new fwb(i, -1, i2, 1);
    }

    public static void h(int i, hvb hvbVar, View view) {
        int P = P(i, -1, 0, 0.0f, hvbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, hvbVar, P, null);
    }

    public static void i(View view, fwb fwbVar, hvb hvbVar) {
        int i = fwbVar.a;
        int i2 = fwbVar.b;
        byte b2 = fwbVar.c;
        float f = fwbVar.d;
        int P = P(i, i2, b2, f, hvbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, hvbVar, P, null);
    }

    public static void j(View view, Drawable drawable, fwb fwbVar, fwb fwbVar2, hvb hvbVar) {
        ewb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (fwbVar != null) {
                dwb dwbVar = new dwb();
                o.e = dwbVar;
                dwbVar.c(fwbVar.a, fwbVar.b, fwbVar.c, fwbVar.d, hvbVar);
                dwbVar.g = t(drawable);
            }
            if (fwbVar2 != null) {
                dwb dwbVar2 = new dwb();
                o.f = dwbVar2;
                dwbVar2.c(fwbVar2.a, fwbVar2.b, fwbVar2.c, fwbVar2.d, hvbVar);
                dwbVar2.g = dwbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, hvb hvbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, hvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        ewb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        dwb dwbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            dwb dwbVar2 = (dwb) o.b.get(size);
            Drawable drawable2 = (Drawable) dwbVar2.j.get();
            if (drawable2 == drawable) {
                dwbVar = dwbVar2;
            } else if (drawable2 == null || (!dwbVar2.k && drawable2.getColorFilter() != dwbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (dwbVar == null) {
            dwbVar = new dwb();
            dwbVar.j = new WeakReference(drawable);
            o.b.add(dwbVar);
        }
        dwb dwbVar3 = dwbVar;
        dwbVar3.c(i, i2, i3, f, hvbVar);
        dwbVar3.g = P;
        dwbVar3.i = porterDuffColorFilter;
        dwbVar3.h = mode;
        dwbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, hvb hvbVar) {
        dwb T = T(view, i, i2, hvbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, hvb hvbVar) {
        int P = P(i, i2, i3, f, hvbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof gta) {
            ((gta) view).setTextColor(P);
        } else {
            ((vn) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, hvbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, hvb hvbVar) {
        int P = P(i2, i3, i4, f, hvbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, hvbVar, P, null);
    }

    public static ewb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof ewb) {
            return (ewb) tag;
        }
        if (!z) {
            return null;
        }
        ewb ewbVar = new ewb();
        view.setTag(R.id.theme_bind, ewbVar);
        return ewbVar;
    }

    public static fwb p(int i, int i2) {
        return new fwb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        iwb L = L(true, 1, hashSet);
        try {
            List j = pl.j();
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

    public static void s(ImageView imageView, int i, hvb hvbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, hvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, hvbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, hvb hvbVar) {
        l(editTextBoldCursor, 30, i, hvbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static dwb w(int i, View view) {
        ewb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((dwb) o.c.get(i2)).l == i) {
                return (dwb) o.c.get(i2);
            }
        }
        dwb dwbVar = new dwb();
        dwbVar.l = i;
        o.c.add(dwbVar);
        return dwbVar;
    }

    public static void x(View view, Drawable drawable, int i, hvb hvbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, hvbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, hvb hvbVar) {
        l(editTextBoldCursor, 36, i, hvbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, hvb hvbVar) {
        l(editTextBoldCursor, 35, i, hvbVar);
    }
}
