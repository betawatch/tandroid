// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cv9 {
    public static cv9 i;
    public WeakHashMap a;
    public x4b b;
    public o7b c;
    public final WeakHashMap d = new WeakHashMap(0);
    public TypedValue e;
    public boolean f;
    public dr g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final av9 j = new av9(6);

    public static synchronized cv9 d() {
        cv9 cv9Var;
        synchronized (cv9.class) {
            if (i == null) {
                cv9 cv9Var2 = new cv9();
                i = cv9Var2;
                j(cv9Var2);
            }
            cv9Var = i;
        }
        return cv9Var;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (cv9.class) {
            av9 av9Var = j;
            av9Var.getClass();
            int i3 = (31 + i2) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) av9Var.a(Integer.valueOf(mode.hashCode() + i3));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(cv9 cv9Var) {
        if (Build.VERSION.SDK_INT < 24) {
            cv9Var.a("vector", new bv9((byte) 3));
            cv9Var.a("animated-vector", new bv9((byte) 2));
            cv9Var.a("animated-selector", new bv9((byte) 1));
            cv9Var.a("drawable", new bv9((byte) 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(Drawable drawable, x94 x94Var, int[] iArr) {
        ColorStateList colorStateList;
        int[] state = drawable.getState();
        int[] iArr2 = tx3.a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (x94Var.c) {
            colorStateList = (ColorStateList) x94Var.d;
        } else {
            if (!x94Var.b) {
                drawable.clearColorFilter();
                if (Build.VERSION.SDK_INT > 23) {
                    drawable.invalidateSelf();
                    return;
                }
                return;
            }
            colorStateList = null;
        }
        PorterDuff.Mode mode = x94Var.b ? (PorterDuff.Mode) x94Var.e : h;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilter = h(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilter);
        if (Build.VERSION.SDK_INT > 23) {
        }
    }

    public final void a(String str, bv9 bv9Var) {
        x4b x4bVar = this.b;
        if (x4bVar == null) {
            x4bVar = new x4b(0);
            this.b = x4bVar;
        }
        x4bVar.put(str, bv9Var);
    }

    public final synchronized void b(Context context, long j2, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            fv6 fv6Var = (fv6) this.d.get(context);
            if (fv6Var == null) {
                fv6Var = new fv6();
                this.d.put(context, fv6Var);
            }
            fv6Var.k(j2, new WeakReference(constantState));
        }
    }

    public final Drawable c(Context context, int i2) {
        TypedValue typedValue = this.e;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.e = typedValue;
        }
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable e = e(context, j2);
        if (e != null) {
            return e;
        }
        LayerDrawable layerDrawable = null;
        if (this.g != null) {
            if (i2 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{g(context, R.drawable.abc_cab_background_internal_bg), g(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i2 == R.drawable.abc_ratingbar_material) {
                layerDrawable = dr.g(this, context, R.dimen.abc_star_big);
            } else if (i2 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = dr.g(this, context, R.dimen.abc_star_medium);
            } else if (i2 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = dr.g(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable e(Context context, long j2) {
        fv6 fv6Var = (fv6) this.d.get(context);
        if (fv6Var == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) fv6Var.f(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            fv6Var.l(j2);
        }
        return null;
    }

    public final synchronized Drawable f(int i2, Context context, boolean z) {
        Drawable k;
        if (!this.f) {
            this.f = true;
            Drawable g = g(context, R.drawable.abc_vector_test);
            if (g == null || (!(g instanceof sie) && !"android.graphics.drawable.VectorDrawable".equals(g.getClass().getName()))) {
                this.f = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        k = k(context, i2);
        if (k == null) {
            k = c(context, i2);
        }
        if (k == null) {
            k = context.getDrawable(i2);
        }
        if (k != null) {
            k = m(context, i2, z, k);
        }
        if (k != null) {
            tx3.a(k);
        }
        return k;
    }

    public final synchronized Drawable g(Context context, int i2) {
        return f(i2, context, false);
    }

    public final synchronized ColorStateList i(Context context, int i2) {
        ColorStateList colorStateList;
        o7b o7bVar;
        WeakHashMap weakHashMap = this.a;
        colorStateList = (weakHashMap == null || (o7bVar = (o7b) weakHashMap.get(context)) == null) ? null : (ColorStateList) kpf.a(o7bVar, i2);
        if (colorStateList == null) {
            dr drVar = this.g;
            ColorStateList h2 = drVar != null ? drVar.h(context, i2) : null;
            if (h2 != null) {
                WeakHashMap weakHashMap2 = this.a;
                if (weakHashMap2 == null) {
                    weakHashMap2 = new WeakHashMap();
                    this.a = weakHashMap2;
                }
                o7b o7bVar2 = (o7b) weakHashMap2.get(context);
                if (o7bVar2 == null) {
                    o7bVar2 = new o7b();
                    this.a.put(context, o7bVar2);
                }
                o7bVar2.a(i2, h2);
            }
            colorStateList = h2;
        }
        return colorStateList;
    }

    public final Drawable k(Context context, int i2) {
        int next;
        x4b x4bVar = this.b;
        if (x4bVar == null || x4bVar.isEmpty()) {
            return null;
        }
        o7b o7bVar = this.c;
        if (o7bVar != null) {
            String str = (String) kpf.a(o7bVar, i2);
            if ("appcompat_skip_skip".equals(str)) {
                return null;
            }
            if (str != null && this.b.get(str) == null) {
                return null;
            }
        } else {
            this.c = new o7b();
        }
        TypedValue typedValue = this.e;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.e = typedValue;
        }
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long j2 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable e = e(context, j2);
        if (e != null) {
            return e;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        String name = xml.getName();
                        this.c.a(i2, name);
                        bv9 bv9Var = (bv9) this.b.get(name);
                        if (bv9Var != null) {
                            e = bv9Var.a(context, xml, asAttributeSet, context.getTheme());
                        }
                        if (e != null) {
                            e.setChangingConfigurations(typedValue.changingConfigurations);
                            b(context, j2, e);
                        }
                    }
                } while (next != 1);
                throw new XmlPullParserException("No start tag found");
            } catch (Exception e2) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e2);
            }
        }
        if (e == null) {
            this.c.a(i2, "appcompat_skip_skip");
        }
        return e;
    }

    public final synchronized void l(dr drVar) {
        this.g = drVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable m(Context context, int i2, boolean z, Drawable drawable) {
        boolean z2;
        int i3;
        PorterDuffColorFilter h2;
        ColorStateList i4 = i(context, i2);
        PorterDuff.Mode mode = null;
        if (i4 != null) {
            int[] iArr = tx3.a;
            Drawable mutate = drawable.mutate();
            mutate.setTintList(i4);
            if (this.g != null && i2 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                mutate.setTintMode(mode);
            }
            return mutate;
        }
        dr drVar = this.g;
        int i5 = R.attr.colorControlNormal;
        if (drVar != null) {
            if (i2 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int c = yud.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = er.b;
                dr.m(findDrawableByLayerId, c, mode2);
                dr.m(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), yud.c(context, R.attr.colorControlNormal), mode2);
                dr.m(layerDrawable.findDrawableByLayerId(android.R.id.progress), yud.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i2 == R.drawable.abc_ratingbar_material || i2 == R.drawable.abc_ratingbar_indicator_material || i2 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int b = yud.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = er.b;
                dr.m(findDrawableByLayerId2, b, mode3);
                dr.m(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), yud.c(context, R.attr.colorControlActivated), mode3);
                dr.m(layerDrawable2.findDrawableByLayerId(android.R.id.progress), yud.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        dr drVar2 = this.g;
        boolean z3 = false;
        if (drVar2 != null) {
            PorterDuff.Mode mode4 = er.b;
            if (!dr.b((int[]) drVar2.a, i2)) {
                if (dr.b((int[]) drVar2.c, i2)) {
                    i5 = R.attr.colorControlActivated;
                } else {
                    boolean b2 = dr.b((int[]) drVar2.d, i2);
                    i5 = android.R.attr.colorBackground;
                    if (b2) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i2 == R.drawable.abc_list_divider_mtrl_alpha) {
                        i5 = android.R.attr.colorForeground;
                        i3 = 41;
                        z2 = true;
                        if (z2) {
                            int[] iArr2 = tx3.a;
                            Drawable mutate2 = drawable.mutate();
                            int c2 = yud.c(context, i5);
                            synchronized (er.class) {
                                h2 = h(c2, mode4);
                            }
                            mutate2.setColorFilter(h2);
                            if (i3 != -1) {
                                mutate2.setAlpha(i3);
                            }
                            z3 = true;
                        }
                    } else if (i2 != R.drawable.abc_dialog_material_background) {
                        z2 = false;
                        i5 = 0;
                        i3 = -1;
                        if (z2) {
                        }
                    }
                }
            }
            z2 = true;
            i3 = -1;
            if (z2) {
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
