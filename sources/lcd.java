// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lcd extends ocd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final sb4 f = new sb4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, pcd pcdVar) {
        ccd i = i(view);
        if (i != null) {
            i.b(pcdVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), pcdVar);
            }
        }
    }

    public static void f(View view, pcd pcdVar, edd eddVar, boolean z) {
        ccd i = i(view);
        if (i != null) {
            i.a = eddVar;
            if (!z) {
                i.c(pcdVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), pcdVar, eddVar, z);
            }
        }
    }

    public static void g(View view, edd eddVar, List list) {
        ccd i = i(view);
        if (i != null) {
            i.d(eddVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), eddVar, list);
            }
        }
    }

    public static void h(View view, pcd pcdVar, jgc jgcVar) {
        ccd i = i(view);
        if (i != null) {
            i.e(pcdVar, jgcVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), pcdVar, jgcVar);
            }
        }
    }

    public static ccd i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof kcd) {
            return ((kcd) tag).a;
        }
        return null;
    }
}
