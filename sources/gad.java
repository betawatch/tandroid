// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gad extends jad {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final bb4 f = new bb4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, kad kadVar) {
        x9d i = i(view);
        if (i != null) {
            i.b(kadVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), kadVar);
            }
        }
    }

    public static void f(View view, kad kadVar, zad zadVar, boolean z) {
        x9d i = i(view);
        if (i != null) {
            i.a = zadVar;
            if (!z) {
                i.c(kadVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), kadVar, zadVar, z);
            }
        }
    }

    public static void g(View view, zad zadVar, List list) {
        x9d i = i(view);
        if (i != null) {
            i.d(zadVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), zadVar, list);
            }
        }
    }

    public static void h(View view, kad kadVar, cxa cxaVar) {
        x9d i = i(view);
        if (i != null) {
            i.e(kadVar, cxaVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), kadVar, cxaVar);
            }
        }
    }

    public static x9d i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof fad) {
            return ((fad) tag).a;
        }
        return null;
    }
}
