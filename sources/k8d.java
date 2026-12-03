// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class k8d extends n8d {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final xa4 f = new xa4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, o8d o8dVar) {
        b8d i = i(view);
        if (i != null) {
            i.b(o8dVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), o8dVar);
            }
        }
    }

    public static void f(View view, o8d o8dVar, d9d d9dVar, boolean z) {
        b8d i = i(view);
        if (i != null) {
            i.a = d9dVar;
            if (!z) {
                i.c(o8dVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), o8dVar, d9dVar, z);
            }
        }
    }

    public static void g(View view, d9d d9dVar, List list) {
        b8d i = i(view);
        if (i != null) {
            i.d(d9dVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), d9dVar, list);
            }
        }
    }

    public static void h(View view, o8d o8dVar, ipb ipbVar) {
        b8d i = i(view);
        if (i != null) {
            i.e(o8dVar, ipbVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), o8dVar, ipbVar);
            }
        }
    }

    public static b8d i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof j8d) {
            return ((j8d) tag).a;
        }
        return null;
    }
}
