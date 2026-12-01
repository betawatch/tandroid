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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class cub {
    public static final bub a = new bub();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        l(editTextBoldCursor, 34, i, atbVar);
    }

    public static void B(View view, Drawable drawable, ytb ytbVar, atb atbVar) {
        view.setBackground(drawable);
        j(view, drawable, ytbVar, null, atbVar);
    }

    public static void C(TextView textView, int i, atb atbVar) {
        n(textView, 3, i, -1, 0, 0.0f, atbVar);
    }

    public static void D(TextView textView, int i, atb atbVar) {
        n(textView, 1, i, -1, 0, 0.0f, atbVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, atb atbVar) {
        editTextBoldCursor.u(etb.v0(i, atbVar), etb.v0(i2, atbVar), etb.v0(i3, atbVar));
        T(editTextBoldCursor, 31, i, atbVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, atbVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, atbVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, atb atbVar) {
        n(textView, 2, i, -1, 0, 0.0f, atbVar);
    }

    public static void H(RecyclerView recyclerView, int i, atb atbVar) {
        l(recyclerView, 21, i, atbVar);
    }

    public static void I(int i, rb5 rb5Var) {
        l(rb5Var, 20, i, null);
    }

    public static void J(ub9 ub9Var, int i, atb atbVar) {
        l(ub9Var, 20, i, atbVar);
    }

    public static ytb K(float f, int i) {
        return new ytb(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bub L(boolean z, int i, HashSet hashSet) {
        bub bubVar = a;
        if (bubVar.e) {
            bubVar = new bub();
        }
        bubVar.e = true;
        bubVar.b = z;
        bubVar.c = i;
        bubVar.d = hashSet;
        bubVar.a.clear();
        return bubVar;
    }

    public static ytb M(int i) {
        return new ytb(i, -1, 0.0f, 0);
    }

    public static wtb N(View view, int i, int i2, int i3, int i4, float f, atb atbVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        wtb[] wtbVarArr = o(view, true).a;
        wtb wtbVar = wtbVarArr[i];
        if (wtbVar == null) {
            wtbVar = new wtb();
            wtbVarArr[i] = wtbVar;
        }
        wtb wtbVar2 = wtbVar;
        wtbVar2.c(i2, i3, i4, f, atbVar);
        wtbVar2.g = i5;
        wtbVar2.i = porterDuffColorFilter;
        return wtbVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, atb atbVar) {
        radioButton.b(etb.v0(i, atbVar), etb.v0(i2, atbVar));
        l(radioButton, 23, i, atbVar);
        l(radioButton, 24, i2, atbVar);
    }

    public static int P(int i, int i2, int i3, float f, atb atbVar) {
        int v0 = etb.v0(i, atbVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? v0 : wsb.b(v0) : etb.v(v0, etb.v0(i2, atbVar)) : yn2.f(f, v0, etb.v0(i2, atbVar)) : etb.p1(f, v0) : yn2.o(v0, (int) f);
    }

    public static void Q(View view, rf0 rf0Var, ytb ytbVar, ytb ytbVar2) {
        R(view, rf0Var, ytbVar, ytbVar2, null);
    }

    public static void R(View view, Drawable drawable, ytb ytbVar, ytb ytbVar2, atb atbVar) {
        view.setBackground(drawable);
        j(view, drawable, ytbVar, ytbVar2, atbVar);
    }

    public static void S(View view, wtb wtbVar, int i) {
        byte b2 = wtbVar.l;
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
                        if (view instanceof ub9) {
                            ((ub9) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = wtbVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != wtbVar.g) {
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
                                case or7.S /* 30 */:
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

    public static wtb T(View view, int i, int i2, atb atbVar) {
        wtb w = w(i, view);
        w.c(i2, -1, 0, 0.0f, atbVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(hn hnVar, int i, atb atbVar) {
        m(hnVar, i, -1, 0, 0.0f, atbVar);
    }

    public static void V(era eraVar, int i) {
        W(eraVar, i, null);
    }

    public static void W(era eraVar, int i, atb atbVar) {
        m(eraVar, i, -1, 0, 0.0f, atbVar);
    }

    public static void X(TextView textView, int i, atb atbVar) {
        m(textView, i, -1, 0, 0.0f, atbVar);
    }

    public static void Y(TextView textView, ytb ytbVar, atb atbVar) {
        m(textView, ytbVar.a, ytbVar.b, ytbVar.c, ytbVar.d, atbVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable V0 = etb.V0(context, i, etb.v0(i2, null));
        view.setBackground(V0);
        if (V0 == null) {
            return;
        }
        wtb T = T(view, 22, i2, null);
        T.j = new WeakReference(V0);
        T.g = etb.w0(null, i2, false);
    }

    public static void a(a aVar, int i, atb atbVar, boolean z) {
        l(aVar, z ? 4 : 3, i, atbVar);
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
        xtb o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                wtb wtbVar = o.a[i2];
                if (wtbVar != null && !wtbVar.a()) {
                    int b4 = wtbVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == wtbVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                wtbVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == wtbVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                wtbVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == wtbVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                wtbVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == wtbVar.i) {
                                    if (b4 != wtbVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, wtbVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        wtbVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            wtbVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.M0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != wtbVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        wtbVar.g = b4;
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
                            if (color != wtbVar.g) {
                            }
                            if (color != b4) {
                            }
                            wtbVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == wtbVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            wtbVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof era;
                        if (z2) {
                            textColor = ((era) view).getTextColor();
                        } else if (view instanceof hn) {
                            textColor = ((hn) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (wtbVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((era) view).setTextColor(b4);
                                } else {
                                    ((hn) view).setTextColor(b4);
                                }
                            }
                            wtbVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    wtb wtbVar2 = (wtb) o.b.get(i4);
                    Drawable drawable = (Drawable) wtbVar2.j.get();
                    if (drawable == null || wtbVar2.a() || (!(wtbVar2.k || drawable.getColorFilter() == wtbVar2.i) || (b3 = wtbVar2.b()) == wtbVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, wtbVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        wtbVar2.i = porterDuffColorFilter2;
                        wtbVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                wtb wtbVar3 = o.e;
                if (wtbVar3 != null && !wtbVar3.a()) {
                    int b5 = wtbVar3.b();
                    int t = t(o.d);
                    if (t == wtbVar3.g || t == b5) {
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
                        wtbVar3.g = b5;
                    }
                }
                wtb wtbVar4 = o.f;
                if (wtbVar4 != null && !wtbVar4.a() && (o.d instanceof RippleDrawable) && (b2 = wtbVar4.b()) != wtbVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    wtbVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    wtb wtbVar5 = (wtb) o.c.get(i5);
                    if (!wtbVar5.a()) {
                        int b6 = wtbVar5.b();
                        if (wtbVar5.m) {
                            byte b7 = wtbVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        e = ((a) view).s0;
                                        break;
                                    } else {
                                        i = wtbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        e = ((a) view).t0;
                                        break;
                                    } else {
                                        i = wtbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        e = ((a) view).q0;
                                        break;
                                    } else {
                                        i = wtbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        e = ((a) view).r0;
                                        break;
                                    } else {
                                        i = wtbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        e = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = wtbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        e = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = wtbVar5.g;
                                        e = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof ub9) {
                                                e = ((ub9) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = wtbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                e = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = wtbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = wtbVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = wtbVar5.g;
                                                e = ~i;
                                                break;
                                            } else {
                                                e = wtbVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = wtbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                e = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = wtbVar5.g;
                                                e = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case or7.S /* 30 */:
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
                                            i = wtbVar5.g;
                                            e = ~i;
                                            break;
                                    }
                            }
                            if (e != wtbVar5.g || e == b6) {
                                if (e != b6) {
                                    if (wtbVar5.m) {
                                        S(view, wtbVar5, b6);
                                    } else {
                                        aub aubVar = wtbVar5.o;
                                        if (aubVar != null) {
                                            aubVar.a(b6, view);
                                        }
                                    }
                                }
                                wtbVar5.g = b6;
                            }
                        } else {
                            ztb ztbVar = wtbVar5.n;
                            if (ztbVar != null) {
                                e = ztbVar.e(view);
                                if (e != wtbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                wtbVar5.g = b6;
                            } else {
                                i = wtbVar5.g;
                                e = ~i;
                                if (e != wtbVar5.g) {
                                }
                                if (e != b6) {
                                }
                                wtbVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, atb atbVar, boolean z) {
        l(aVar, z ? 2 : 1, i, atbVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        bub L = L(z, 0, null);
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

    public static void c(cb5 cb5Var, int i) {
        l(cb5Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        bub L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, atb atbVar) {
        l(aVar, 5, i, atbVar);
    }

    public static ytb e(int i) {
        return new ytb(i, -1, 0.0f, 5);
    }

    public static void f(wtb wtbVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtbVar.a));
        int i = wtbVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static ytb g(int i, int i2) {
        return new ytb(i, -1, i2, 1);
    }

    public static void h(int i, atb atbVar, View view) {
        int P = P(i, -1, 0, 0.0f, atbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, atbVar, P, null);
    }

    public static void i(View view, ytb ytbVar, atb atbVar) {
        int i = ytbVar.a;
        int i2 = ytbVar.b;
        byte b2 = ytbVar.c;
        float f = ytbVar.d;
        int P = P(i, i2, b2, f, atbVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, atbVar, P, null);
    }

    public static void j(View view, Drawable drawable, ytb ytbVar, ytb ytbVar2, atb atbVar) {
        xtb o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (ytbVar != null) {
                wtb wtbVar = new wtb();
                o.e = wtbVar;
                wtbVar.c(ytbVar.a, ytbVar.b, ytbVar.c, ytbVar.d, atbVar);
                wtbVar.g = t(drawable);
            }
            if (ytbVar2 != null) {
                wtb wtbVar2 = new wtb();
                o.f = wtbVar2;
                wtbVar2.c(ytbVar2.a, ytbVar2.b, ytbVar2.c, ytbVar2.d, atbVar);
                wtbVar2.g = wtbVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, atb atbVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, atbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        xtb o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        wtb wtbVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            wtb wtbVar2 = (wtb) o.b.get(size);
            Drawable drawable2 = (Drawable) wtbVar2.j.get();
            if (drawable2 == drawable) {
                wtbVar = wtbVar2;
            } else if (drawable2 == null || (!wtbVar2.k && drawable2.getColorFilter() != wtbVar2.i)) {
                o.b.remove(size);
            }
        }
        if (wtbVar == null) {
            wtbVar = new wtb();
            wtbVar.j = new WeakReference(drawable);
            o.b.add(wtbVar);
        }
        wtb wtbVar3 = wtbVar;
        wtbVar3.c(i, i2, i3, f, atbVar);
        wtbVar3.g = P;
        wtbVar3.i = porterDuffColorFilter;
        wtbVar3.h = mode;
        wtbVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, atb atbVar) {
        wtb T = T(view, i, i2, atbVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, atb atbVar) {
        int P = P(i, i2, i3, f, atbVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof era) {
            ((era) view).setTextColor(P);
        } else {
            ((hn) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, atbVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, atb atbVar) {
        int P = P(i2, i3, i4, f, atbVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, atbVar, P, null);
    }

    public static xtb o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof xtb) {
            return (xtb) tag;
        }
        if (!z) {
            return null;
        }
        xtb xtbVar = new xtb();
        view.setTag(R.id.theme_bind, xtbVar);
        return xtbVar;
    }

    public static ytb p(int i, int i2) {
        return new ytb(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        bub L = L(true, 1, hashSet);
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

    public static void s(ImageView imageView, int i, atb atbVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, atbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, atbVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        l(editTextBoldCursor, 30, i, atbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wtb w(int i, View view) {
        xtb o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((wtb) o.c.get(i2)).l == i) {
                return (wtb) o.c.get(i2);
            }
        }
        wtb wtbVar = new wtb();
        wtbVar.l = i;
        o.c.add(wtbVar);
        return wtbVar;
    }

    public static void x(View view, Drawable drawable, int i, atb atbVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, atbVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        l(editTextBoldCursor, 36, i, atbVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, atb atbVar) {
        l(editTextBoldCursor, 35, i, atbVar);
    }
}
