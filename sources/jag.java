// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class jag {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public mbg a;
    public final FrameLayout b;
    public int c;
    public final l99 d = new l99(0, false);

    public jag(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = eqf.a;
        if (Build.VERSION.SDK_INT >= 30) {
            vag.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = sag.e;
        View.OnApplyWindowInsetsListener ragVar = new rag(frameLayout, this);
        frameLayout.setTag(R.id.tag_window_insets_animation_callback, ragVar);
        if (frameLayout.getTag(R.id.tag_compat_insets_dispatch) == null && frameLayout.getTag(R.id.tag_on_apply_window_listener) == null) {
            frameLayout.setOnApplyWindowInsetsListener(ragVar);
        }
    }

    public static mbg a(mbg mbgVar, View view, View view2) {
        if (view == null || view2 == null || mbgVar == null) {
            return null;
        }
        RectF rectF = e;
        if (!vrf.c(view, view2, rectF)) {
            return null;
        }
        Rect rect = f;
        rectF.round(rect);
        int i = rect.left;
        int i2 = rect.top;
        int width = view2.getWidth() - rect.right;
        int height = view2.getHeight() - rect.bottom;
        if (i == 0 && i2 == 0 && width == 0 && height == 0) {
            return mbgVar;
        }
        return mbgVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
    }

    public void b(xag xagVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((iag) it.next()).W();
                }
            }
        }
    }

    public final void d(mbg mbgVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((xag) it.next()).a.c();
        }
        if (h3h.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                iag iagVar = (iag) it2.next();
                mbg a = a(mbgVar, iagVar.Y(), this.b);
                if (a != null) {
                    iagVar.q(a);
                }
            }
        }
    }

    public lq8 e(xag xagVar, lq8 lq8Var) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((iag) it.next()).y();
            }
        }
        this.c++;
        return lq8Var;
    }

    public void c(xag xagVar) {
    }
}
