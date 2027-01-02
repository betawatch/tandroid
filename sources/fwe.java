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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class fwe {
    public static final ewe a = new ewe();
    public static int b = 1;
    public static long c = -1;
    public static float d;

    public static void A(EditTextBoldCursor editTextBoldCursor, int i, ave aveVar) {
        l(editTextBoldCursor, 34, i, aveVar);
    }

    public static void B(View view, Drawable drawable, bwe bweVar, ave aveVar) {
        view.setBackground(drawable);
        j(view, drawable, bweVar, null, aveVar);
    }

    public static void C(TextView textView, int i, ave aveVar) {
        n(textView, 3, i, -1, 0, 0.0f, aveVar);
    }

    public static void D(TextView textView, int i, ave aveVar) {
        n(textView, 1, i, -1, 0, 0.0f, aveVar);
    }

    public static void E(EditTextBoldCursor editTextBoldCursor, int i) {
        D(editTextBoldCursor, i, null);
    }

    public static void F(EditTextBoldCursor editTextBoldCursor, int i, int i2, int i3, ave aveVar) {
        editTextBoldCursor.v(eve.u0(i, aveVar), eve.u0(i2, aveVar), eve.u0(i3, aveVar));
        T(editTextBoldCursor, 31, i, aveVar).g = editTextBoldCursor.getLineColor();
        T(editTextBoldCursor, 32, i2, aveVar).g = editTextBoldCursor.getActiveLineColor();
        T(editTextBoldCursor, 33, i3, aveVar).g = editTextBoldCursor.getErrorLineColor();
    }

    public static void G(TextView textView, int i, ave aveVar) {
        n(textView, 2, i, -1, 0, 0.0f, aveVar);
    }

    public static void H(RecyclerView recyclerView, int i, ave aveVar) {
        l(recyclerView, 21, i, aveVar);
    }

    public static void I(int i, mx mxVar) {
        l(mxVar, 20, i, null);
    }

    public static void J(a89 a89Var, int i, ave aveVar) {
        l(a89Var, 20, i, aveVar);
    }

    public static bwe K(float f, int i) {
        return new bwe(i, -1, f, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ewe L(boolean z, int i, HashSet hashSet) {
        ewe eweVar = a;
        if (eweVar.e) {
            eweVar = new ewe();
        }
        eweVar.e = true;
        eweVar.b = z;
        eweVar.c = i;
        eweVar.d = hashSet;
        eweVar.a.clear();
        return eweVar;
    }

    public static bwe M(int i) {
        return new bwe(i, -1, 0.0f, 0);
    }

    public static zve N(View view, int i, int i2, int i3, int i4, float f, ave aveVar, int i5, PorterDuffColorFilter porterDuffColorFilter) {
        zve[] zveVarArr = o(view, true).a;
        zve zveVar = zveVarArr[i];
        if (zveVar == null) {
            zveVar = new zve();
            zveVarArr[i] = zveVar;
        }
        zve zveVar2 = zveVar;
        zveVar2.c(i2, i3, i4, f, aveVar);
        zveVar2.g = i5;
        zveVar2.i = porterDuffColorFilter;
        return zveVar2;
    }

    public static void O(RadioButton radioButton, int i, int i2, ave aveVar) {
        radioButton.b(eve.u0(i, aveVar), eve.u0(i2, aveVar));
        l(radioButton, 23, i, aveVar);
        l(radioButton, 24, i2, aveVar);
    }

    public static int P(int i, int i2, int i3, float f, ave aveVar) {
        int u0 = eve.u0(i, aveVar);
        return i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? u0 : wue.b(u0) : eve.s(u0, eve.u0(i2, aveVar)) : im2.f(f, u0, eve.u0(i2, aveVar)) : eve.q1(f, u0) : im2.p(u0, (int) f);
    }

    public static void Q(View view, km9 km9Var, bwe bweVar, bwe bweVar2) {
        R(view, km9Var, bweVar, bweVar2, null);
    }

    public static void R(View view, Drawable drawable, bwe bweVar, bwe bweVar2, ave aveVar) {
        view.setBackground(drawable);
        j(view, drawable, bweVar, bweVar2, aveVar);
    }

    public static void S(View view, zve zveVar, int i) {
        byte b2 = zveVar.l;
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
                        if (view instanceof a89) {
                            ((a89) view).setSelectorDrawableColor(i);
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
                        WeakReference weakReference = zveVar.j;
                        Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
                        if (drawable != null && i != zveVar.g) {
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
                                case jq7.S /* 30 */:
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

    public static zve T(View view, int i, int i2, ave aveVar) {
        zve w = w(i, view);
        w.c(i2, -1, 0, 0.0f, aveVar);
        w.n = null;
        w.o = null;
        w.m = true;
        return w;
    }

    public static void U(xo xoVar, int i, ave aveVar) {
        m(xoVar, i, -1, 0, 0.0f, aveVar);
    }

    public static void V(nka nkaVar, int i) {
        W(nkaVar, i, null);
    }

    public static void W(nka nkaVar, int i, ave aveVar) {
        m(nkaVar, i, -1, 0, 0.0f, aveVar);
    }

    public static void X(TextView textView, int i, ave aveVar) {
        m(textView, i, -1, 0, 0.0f, aveVar);
    }

    public static void Y(TextView textView, bwe bweVar, ave aveVar) {
        m(textView, bweVar.a, bweVar.b, bweVar.c, bweVar.d, aveVar);
    }

    public static void Z(View view, Context context, int i, int i2) {
        Drawable X0 = eve.X0(context, i, eve.u0(i2, null));
        view.setBackground(X0);
        if (X0 == null) {
            return;
        }
        zve T = T(view, 22, i2, null);
        T.j = new WeakReference(X0);
        T.g = eve.v0(null, i2, false);
    }

    public static void a(a aVar, int i, ave aveVar, boolean z) {
        l(aVar, z ? 4 : 3, i, aveVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(View view) {
        int i;
        int c2;
        int b2;
        boolean z;
        int b3;
        int textColor;
        int currentTextColor;
        int currentHintTextColor;
        int defaultColor;
        int color;
        a aVar;
        v5 v5Var;
        awe o = o(view, false);
        if (o != null) {
            for (int i2 = 0; i2 < 6; i2++) {
                zve zveVar = o.a[i2];
                if (zveVar != null && !zveVar.a()) {
                    int b4 = zveVar.b();
                    if (i2 != 0) {
                        if (i2 == 1) {
                            TextView textView = (TextView) view;
                            if (textView.getHintTextColors() != null && !textView.getHintTextColors().isStateful() && ((currentHintTextColor = textView.getCurrentHintTextColor()) == zveVar.g || currentHintTextColor == b4)) {
                                if (currentHintTextColor != b4) {
                                    textView.setHintTextColor(b4);
                                }
                                zveVar.g = b4;
                            }
                        } else if (i2 == 2) {
                            TextView textView2 = (TextView) view;
                            if (textView2.getLinkTextColors() != null && !textView2.getLinkTextColors().isStateful() && ((defaultColor = textView2.getLinkTextColors().getDefaultColor()) == zveVar.g || defaultColor == b4)) {
                                if (defaultColor != b4) {
                                    textView2.setLinkTextColor(b4);
                                }
                                zveVar.g = b4;
                            }
                        } else if (i2 == 3) {
                            TextView textView3 = (TextView) view;
                            int highlightColor = textView3.getHighlightColor();
                            if (highlightColor == zveVar.g || highlightColor == b4) {
                                if (highlightColor != b4) {
                                    textView3.setHighlightColor(b4);
                                }
                                zveVar.g = b4;
                            }
                        } else if (i2 != 4) {
                            if (i2 == 5) {
                                ImageView imageView = (ImageView) view;
                                if (imageView.getColorFilter() == zveVar.i) {
                                    if (b4 != zveVar.g) {
                                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(b4, zveVar.h);
                                        imageView.setColorFilter(porterDuffColorFilter);
                                        zveVar.i = porterDuffColorFilter;
                                    }
                                }
                            }
                            zveVar.g = b4;
                        } else {
                            if (view instanceof a) {
                                a aVar2 = (a) view;
                                if (aVar2.P0) {
                                    color = aVar2.getBackgroundColor();
                                    if (color != zveVar.g || color == b4) {
                                        if (color != b4) {
                                            view.setBackgroundColor(b4);
                                        }
                                        zveVar.g = b4;
                                    }
                                }
                            }
                            if ((view instanceof t6) && (aVar = ((t6) view).b) != null && aVar.P0 && (v5Var = aVar.J) != null && v5Var == view) {
                                color = v5Var == view ? aVar.x : 0;
                            } else {
                                Drawable background = view.getBackground();
                                if (background instanceof ColorDrawable) {
                                    color = ((ColorDrawable) background).getColor();
                                }
                            }
                            if (color != zveVar.g) {
                            }
                            if (color != b4) {
                            }
                            zveVar.g = b4;
                        }
                    } else if (view instanceof TextView) {
                        TextView textView4 = (TextView) view;
                        if (!textView4.getTextColors().isStateful() && ((currentTextColor = textView4.getCurrentTextColor()) == zveVar.g || currentTextColor == b4)) {
                            if (currentTextColor != b4) {
                                textView4.setTextColor(b4);
                            }
                            zveVar.g = b4;
                        }
                    } else {
                        boolean z2 = view instanceof nka;
                        if (z2) {
                            textColor = ((nka) view).getTextColor();
                        } else if (view instanceof xo) {
                            textColor = ((xo) view).getTextColor();
                        }
                        int i3 = textColor & 16777215;
                        if (i3 == (zveVar.g & 16777215) || i3 == (16777215 & b4)) {
                            if (textColor != b4) {
                                if (z2) {
                                    ((nka) view).setTextColor(b4);
                                } else {
                                    ((xo) view).setTextColor(b4);
                                }
                            }
                            zveVar.g = b4;
                        }
                    }
                }
            }
            if (o.b != null) {
                boolean z3 = false;
                for (int i4 = 0; i4 < o.b.size(); i4++) {
                    zve zveVar2 = (zve) o.b.get(i4);
                    Drawable drawable = (Drawable) zveVar2.j.get();
                    if (drawable == null || zveVar2.a() || (!(zveVar2.k || drawable.getColorFilter() == zveVar2.i) || (b3 = zveVar2.b()) == zveVar2.g)) {
                        z = false;
                    } else {
                        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(b3, zveVar2.h);
                        drawable.setColorFilter(porterDuffColorFilter2);
                        zveVar2.i = porterDuffColorFilter2;
                        zveVar2.g = b3;
                        z = true;
                    }
                    z3 |= z;
                }
                if (z3) {
                    view.invalidate();
                }
            }
            if (o.d != null && view.getBackground() == o.d) {
                zve zveVar3 = o.e;
                if (zveVar3 != null && !zveVar3.a()) {
                    int b5 = zveVar3.b();
                    int t = t(o.d);
                    if (t == zveVar3.g || t == b5) {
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
                        zveVar3.g = b5;
                    }
                }
                zve zveVar4 = o.f;
                if (zveVar4 != null && !zveVar4.a() && (o.d instanceof RippleDrawable) && (b2 = zveVar4.b()) != zveVar4.g) {
                    ((RippleDrawable) o.d).setColor(ColorStateList.valueOf(b2));
                    zveVar4.g = b2;
                }
            }
            if (o.c != null) {
                for (int i5 = 0; i5 < o.c.size(); i5++) {
                    zve zveVar5 = (zve) o.c.get(i5);
                    if (!zveVar5.a()) {
                        int b6 = zveVar5.b();
                        if (zveVar5.m) {
                            byte b7 = zveVar5.l;
                            switch (b7) {
                                case 1:
                                    if (view instanceof a) {
                                        c2 = ((a) view).v0;
                                        break;
                                    } else {
                                        i = zveVar5.g;
                                        c2 = ~i;
                                        break;
                                    }
                                case 2:
                                    if (view instanceof a) {
                                        c2 = ((a) view).w0;
                                        break;
                                    } else {
                                        i = zveVar5.g;
                                        c2 = ~i;
                                        break;
                                    }
                                case 3:
                                    if (view instanceof a) {
                                        c2 = ((a) view).t0;
                                        break;
                                    } else {
                                        i = zveVar5.g;
                                        c2 = ~i;
                                        break;
                                    }
                                case 4:
                                    if (view instanceof a) {
                                        c2 = ((a) view).u0;
                                        break;
                                    } else {
                                        i = zveVar5.g;
                                        c2 = ~i;
                                        break;
                                    }
                                case 5:
                                    if (view instanceof a) {
                                        c2 = ((a) view).getTitleColorToSet();
                                        break;
                                    } else {
                                        i = zveVar5.g;
                                        c2 = ~i;
                                        break;
                                    }
                                case 6:
                                    if (view instanceof a) {
                                        c2 = ((a) view).getSubtitleColorInternal();
                                        break;
                                    } else {
                                        i = zveVar5.g;
                                        c2 = ~i;
                                        break;
                                    }
                                default:
                                    switch (b7) {
                                        case 20:
                                            if (view instanceof a89) {
                                                c2 = ((a89) view).getSelectorDrawableColor();
                                                break;
                                            } else {
                                                i = zveVar5.g;
                                                c2 = ~i;
                                                break;
                                            }
                                        case 21:
                                            if (view instanceof RecyclerView) {
                                                c2 = ((RecyclerView) view).getGlowColor();
                                                break;
                                            } else {
                                                i = zveVar5.g;
                                                c2 = ~i;
                                                break;
                                            }
                                        case 22:
                                            WeakReference weakReference = zveVar5.j;
                                            Drawable drawable4 = weakReference != null ? (Drawable) weakReference.get() : null;
                                            if (drawable4 == null || view.getBackground() != drawable4) {
                                                i = zveVar5.g;
                                                c2 = ~i;
                                                break;
                                            } else {
                                                c2 = zveVar5.g;
                                                break;
                                            }
                                            break;
                                        case 23:
                                            if (view instanceof RadioButton) {
                                                c2 = ((RadioButton) view).getColor();
                                                break;
                                            } else {
                                                i = zveVar5.g;
                                                c2 = ~i;
                                                break;
                                            }
                                        case 24:
                                            if (view instanceof RadioButton) {
                                                c2 = ((RadioButton) view).getCheckedColor();
                                                break;
                                            } else {
                                                i = zveVar5.g;
                                                c2 = ~i;
                                                break;
                                            }
                                        default:
                                            if (view instanceof EditTextBoldCursor) {
                                                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                                                switch (b7) {
                                                    case jq7.S /* 30 */:
                                                        c2 = editTextBoldCursor.getCursorColor();
                                                        break;
                                                    case 31:
                                                        c2 = editTextBoldCursor.getLineColor();
                                                        break;
                                                    case 32:
                                                        c2 = editTextBoldCursor.getActiveLineColor();
                                                        break;
                                                    case 33:
                                                        c2 = editTextBoldCursor.getErrorLineColor();
                                                        break;
                                                    case 34:
                                                        c2 = editTextBoldCursor.getHintColor();
                                                        break;
                                                    case 35:
                                                        c2 = editTextBoldCursor.getHeaderHintColor();
                                                        break;
                                                    case 36:
                                                        c2 = editTextBoldCursor.getHandlesColor();
                                                        break;
                                                }
                                            }
                                            i = zveVar5.g;
                                            c2 = ~i;
                                            break;
                                    }
                            }
                            if (c2 != zveVar5.g || c2 == b6) {
                                if (c2 != b6) {
                                    if (zveVar5.m) {
                                        S(view, zveVar5, b6);
                                    } else {
                                        dwe dweVar = zveVar5.o;
                                        if (dweVar != null) {
                                            dweVar.a(b6, view);
                                        }
                                    }
                                }
                                zveVar5.g = b6;
                            }
                        } else {
                            cwe cweVar = zveVar5.n;
                            if (cweVar != null) {
                                c2 = cweVar.c(view);
                                if (c2 != zveVar5.g) {
                                }
                                if (c2 != b6) {
                                }
                                zveVar5.g = b6;
                            } else {
                                i = zveVar5.g;
                                c2 = ~i;
                                if (c2 != zveVar5.g) {
                                }
                                if (c2 != b6) {
                                }
                                zveVar5.g = b6;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(a aVar, int i, ave aveVar, boolean z) {
        l(aVar, z ? 2 : 1, i, aveVar);
    }

    public static void b0(ActionBarLayout actionBarLayout, boolean z) {
        b++;
        ewe L = L(z, 0, null);
        try {
            List j = pm.j();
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

    public static void c(kz0 kz0Var, int i) {
        l(kz0Var, 5, i, null);
    }

    public static void c0(FrameLayout frameLayout, boolean z) {
        ewe L = L(z, 0, null);
        try {
            L.b(frameLayout);
        } finally {
            L.a();
        }
    }

    public static void d(a aVar, int i, ave aveVar) {
        l(aVar, 5, i, aveVar);
    }

    public static bwe e(int i) {
        return new bwe(i, -1, 0.0f, 5);
    }

    public static void f(zve zveVar, HashSet hashSet) {
        hashSet.add(Integer.valueOf(zveVar.a));
        int i = zveVar.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public static bwe g(int i, int i2) {
        return new bwe(i, -1, i2, 1);
    }

    public static void h(int i, ave aveVar, View view) {
        int P = P(i, -1, 0, 0.0f, aveVar);
        view.setBackgroundColor(P);
        N(view, 4, i, -1, 0, 0.0f, aveVar, P, null);
    }

    public static void i(View view, bwe bweVar, ave aveVar) {
        int i = bweVar.a;
        int i2 = bweVar.b;
        byte b2 = bweVar.c;
        float f = bweVar.d;
        int P = P(i, i2, b2, f, aveVar);
        view.setBackgroundColor(P);
        N(view, 4, i, i2, b2, f, aveVar, P, null);
    }

    public static void j(View view, Drawable drawable, bwe bweVar, bwe bweVar2, ave aveVar) {
        awe o = o(view, true);
        o.d = drawable;
        o.e = null;
        o.f = null;
        if (drawable != null) {
            if (bweVar != null) {
                zve zveVar = new zve();
                o.e = zveVar;
                zveVar.c(bweVar.a, bweVar.b, bweVar.c, bweVar.d, aveVar);
                zveVar.g = t(drawable);
            }
            if (bweVar2 != null) {
                zve zveVar2 = new zve();
                o.f = zveVar2;
                zveVar2.c(bweVar2.a, bweVar2.b, bweVar2.c, bweVar2.d, aveVar);
                zveVar2.g = zveVar2.b();
            }
        }
    }

    public static void k(View view, Drawable drawable, int i, int i2, int i3, float f, ave aveVar, PorterDuff.Mode mode) {
        int P = P(i, i2, i3, f, aveVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        drawable.setColorFilter(porterDuffColorFilter);
        if (view == null) {
            return;
        }
        awe o = o(view, true);
        ArrayList arrayList = o.b;
        if (arrayList == null) {
            arrayList = new ArrayList(2);
            o.b = arrayList;
        }
        zve zveVar = null;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            zve zveVar2 = (zve) o.b.get(size);
            Drawable drawable2 = (Drawable) zveVar2.j.get();
            if (drawable2 == drawable) {
                zveVar = zveVar2;
            } else if (drawable2 == null || (!zveVar2.k && drawable2.getColorFilter() != zveVar2.i)) {
                o.b.remove(size);
            }
        }
        if (zveVar == null) {
            zveVar = new zve();
            zveVar.j = new WeakReference(drawable);
            o.b.add(zveVar);
        }
        zve zveVar3 = zveVar;
        zveVar3.c(i, i2, i3, f, aveVar);
        zveVar3.g = P;
        zveVar3.i = porterDuffColorFilter;
        zveVar3.h = mode;
        zveVar3.k = drawable.getColorFilter() != porterDuffColorFilter;
    }

    public static void l(View view, int i, int i2, ave aveVar) {
        zve T = T(view, i, i2, aveVar);
        int b2 = T.b();
        S(view, T, b2);
        T.g = b2;
    }

    public static void m(View view, int i, int i2, int i3, float f, ave aveVar) {
        int P = P(i, i2, i3, f, aveVar);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(P);
        } else if (view instanceof nka) {
            ((nka) view).setTextColor(P);
        } else {
            ((xo) view).setTextColor(P);
        }
        N(view, 0, i, i2, i3, f, aveVar, P, null);
    }

    public static void n(TextView textView, int i, int i2, int i3, int i4, float f, ave aveVar) {
        int P = P(i2, i3, i4, f, aveVar);
        if (i == 1) {
            textView.setHintTextColor(P);
        } else if (i == 2) {
            textView.setLinkTextColor(P);
        } else if (i == 3) {
            textView.setHighlightColor(P);
        }
        N(textView, i, i2, i3, i4, f, aveVar, P, null);
    }

    public static awe o(View view, boolean z) {
        Object tag = view.getTag(R.id.theme_bind);
        if (tag instanceof awe) {
            return (awe) tag;
        }
        if (!z) {
            return null;
        }
        awe aweVar = new awe();
        view.setTag(R.id.theme_bind, aweVar);
        return aweVar;
    }

    public static bwe p(int i, int i2) {
        return new bwe(i, i2, 0.0f, 4);
    }

    public static void q(View view) {
        if (view != null) {
            view.setTag(R.id.theme_bind, null);
        }
    }

    public static HashSet r() {
        HashSet hashSet = new HashSet();
        ewe L = L(true, 1, hashSet);
        try {
            List j = pm.j();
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

    public static void s(ImageView imageView, int i, ave aveVar, PorterDuff.Mode mode) {
        int P = P(i, -1, 0, 0.0f, aveVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView.setColorFilter(porterDuffColorFilter);
        N(imageView, 5, i, -1, 0, 0.0f, aveVar, P, porterDuffColorFilter).h = mode;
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

    public static void v(EditTextBoldCursor editTextBoldCursor, int i, ave aveVar) {
        l(editTextBoldCursor, 30, i, aveVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zve w(int i, View view) {
        awe o = o(view, true);
        if (o.c == null) {
            o.c = new ArrayList(2);
        }
        for (int i2 = 0; i2 < o.c.size(); i2++) {
            if (((zve) o.c.get(i2)).l == i) {
                return (zve) o.c.get(i2);
            }
        }
        zve zveVar = new zve();
        zveVar.l = i;
        o.c.add(zveVar);
        return zveVar;
    }

    public static void x(View view, Drawable drawable, int i, ave aveVar, PorterDuff.Mode mode) {
        k(view, drawable, i, -1, 0, 0.0f, aveVar, mode);
    }

    public static void y(EditTextBoldCursor editTextBoldCursor, int i, ave aveVar) {
        l(editTextBoldCursor, 36, i, aveVar);
    }

    public static void z(EditTextBoldCursor editTextBoldCursor, int i, ave aveVar) {
        l(editTextBoldCursor, 35, i, aveVar);
    }
}
