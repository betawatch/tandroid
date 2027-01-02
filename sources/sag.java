// default package

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sag extends wag {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final x84 f = new x84((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, xag xagVar) {
        jag i = i(view);
        if (i != null) {
            i.b(xagVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), xagVar);
            }
        }
    }

    public static void f(View view, xag xagVar, mbg mbgVar, boolean z) {
        jag i = i(view);
        if (i != null) {
            i.a = mbgVar;
            if (!z) {
                i.c(xagVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), xagVar, mbgVar, z);
            }
        }
    }

    public static void g(View view, mbg mbgVar, List list) {
        jag i = i(view);
        if (i != null) {
            i.d(mbgVar, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), mbgVar, list);
            }
        }
    }

    public static void h(View view, xag xagVar, lq8 lq8Var) {
        jag i = i(view);
        if (i != null) {
            i.e(xagVar, lq8Var);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), xagVar, lq8Var);
            }
        }
    }

    public static jag i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof rag) {
            return ((rag) tag).a;
        }
        return null;
    }
}
