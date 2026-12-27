// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o7f extends r7f {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final eg4 f = new eg4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, s7f s7fVar) {
        f7f i = i(view);
        if (i != null) {
            i.b(s7fVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), s7fVar);
            }
        }
    }

    public static void f(View view, s7f s7fVar, h8f h8fVar, boolean z) {
        f7f i = i(view);
        if (i != null) {
            i.a = h8fVar;
            if (!z) {
                i.c(s7fVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), s7fVar, h8fVar, z);
            }
        }
    }

    public static void g(View view, h8f h8fVar, List list) {
        f7f i = i(view);
        if (i != null) {
            i.d(h8fVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), h8fVar, list);
            }
        }
    }

    public static void h(View view, s7f s7fVar, y4b y4bVar) {
        f7f i = i(view);
        if (i != null) {
            i.e(s7fVar, y4bVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), s7fVar, y4bVar);
            }
        }
    }

    public static f7f i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof n7f) {
            return ((n7f) tag).a;
        }
        return null;
    }
}
