// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class m7d extends p7d {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final da4 f = new da4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, q7d q7dVar) {
        d7d i = i(view);
        if (i != null) {
            i.b(q7dVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), q7dVar);
            }
        }
    }

    public static void f(View view, q7d q7dVar, f8d f8dVar, boolean z) {
        d7d i = i(view);
        if (i != null) {
            i.a = f8dVar;
            if (!z) {
                i.c(q7dVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), q7dVar, f8dVar, z);
            }
        }
    }

    public static void g(View view, f8d f8dVar, List list) {
        d7d i = i(view);
        if (i != null) {
            i.d(f8dVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), f8dVar, list);
            }
        }
    }

    public static void h(View view, q7d q7dVar, xhb xhbVar) {
        d7d i = i(view);
        if (i != null) {
            i.e(q7dVar, xhbVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), q7dVar, xhbVar);
            }
        }
    }

    public static d7d i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof l7d) {
            return ((l7d) tag).a;
        }
        return null;
    }
}
