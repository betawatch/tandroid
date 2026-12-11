// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rad extends uad {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final eb4 f = new eb4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, vad vadVar) {
        iad i = i(view);
        if (i != null) {
            i.b(vadVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), vadVar);
            }
        }
    }

    public static void f(View view, vad vadVar, kbd kbdVar, boolean z) {
        iad i = i(view);
        if (i != null) {
            i.a = kbdVar;
            if (!z) {
                i.c(vadVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), vadVar, kbdVar, z);
            }
        }
    }

    public static void g(View view, kbd kbdVar, List list) {
        iad i = i(view);
        if (i != null) {
            i.d(kbdVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), kbdVar, list);
            }
        }
    }

    public static void h(View view, vad vadVar, sxa sxaVar) {
        iad i = i(view);
        if (i != null) {
            i.e(vadVar, sxaVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), vadVar, sxaVar);
            }
        }
    }

    public static iad i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof qad) {
            return ((qad) tag).a;
        }
        return null;
    }
}
