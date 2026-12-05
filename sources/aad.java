// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class aad extends dad {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final xa4 f = new xa4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, ead eadVar) {
        r9d i = i(view);
        if (i != null) {
            i.b(eadVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), eadVar);
            }
        }
    }

    public static void f(View view, ead eadVar, tad tadVar, boolean z) {
        r9d i = i(view);
        if (i != null) {
            i.a = tadVar;
            if (!z) {
                i.c(eadVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), eadVar, tadVar, z);
            }
        }
    }

    public static void g(View view, tad tadVar, List list) {
        r9d i = i(view);
        if (i != null) {
            i.d(tadVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), tadVar, list);
            }
        }
    }

    public static void h(View view, ead eadVar, wqb wqbVar) {
        r9d i = i(view);
        if (i != null) {
            i.e(eadVar, wqbVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), eadVar, wqbVar);
            }
        }
    }

    public static r9d i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof z9d) {
            return ((z9d) tag).a;
        }
        return null;
    }
}
