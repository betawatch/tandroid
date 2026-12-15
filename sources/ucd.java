// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ucd extends xcd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final ub4 f = new ub4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, ycd ycdVar) {
        lcd i = i(view);
        if (i != null) {
            i.b(ycdVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), ycdVar);
            }
        }
    }

    public static void f(View view, ycd ycdVar, ndd nddVar, boolean z) {
        lcd i = i(view);
        if (i != null) {
            i.a = nddVar;
            if (!z) {
                i.c(ycdVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), ycdVar, nddVar, z);
            }
        }
    }

    public static void g(View view, ndd nddVar, List list) {
        lcd i = i(view);
        if (i != null) {
            i.d(nddVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), nddVar, list);
            }
        }
    }

    public static void h(View view, ycd ycdVar, eza ezaVar) {
        lcd i = i(view);
        if (i != null) {
            i.e(ycdVar, ezaVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), ycdVar, ezaVar);
            }
        }
    }

    public static lcd i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof tcd) {
            return ((tcd) tag).a;
        }
        return null;
    }
}
