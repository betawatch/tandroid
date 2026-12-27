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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class f7f {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public h8f a;
    public final FrameLayout b;
    public int c;
    public final cp9 d = new cp9(0, false);

    public f7f(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = dme.a;
        if (Build.VERSION.SDK_INT >= 30) {
            q7f.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = o7f.e;
        View.OnApplyWindowInsetsListener n7fVar = new n7f(frameLayout, this);
        frameLayout.setTag(R.id.tag_window_insets_animation_callback, n7fVar);
        if (frameLayout.getTag(R.id.tag_compat_insets_dispatch) == null && frameLayout.getTag(R.id.tag_on_apply_window_listener) == null) {
            frameLayout.setOnApplyWindowInsetsListener(n7fVar);
        }
    }

    public static h8f a(h8f h8fVar, View view, View view2) {
        if (view == null || view2 == null || h8fVar == null) {
            return null;
        }
        RectF rectF = e;
        if (!tne.c(view, view2, rectF)) {
            return null;
        }
        Rect rect = f;
        rectF.round(rect);
        int i = rect.left;
        int i2 = rect.top;
        int width = view2.getWidth() - rect.right;
        int height = view2.getHeight() - rect.bottom;
        if (i == 0 && i2 == 0 && width == 0 && height == 0) {
            return h8fVar;
        }
        return h8fVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
    }

    public void b(s7f s7fVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((e7f) it.next()).V();
                }
            }
        }
    }

    public final void d(h8f h8fVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((s7f) it.next()).a.c();
        }
        if (wzf.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                e7f e7fVar = (e7f) it2.next();
                h8f a = a(h8fVar, e7fVar.X(), this.b);
                if (a != null) {
                    e7fVar.q(a);
                }
            }
        }
    }

    public y4b e(s7f s7fVar, y4b y4bVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((e7f) it.next()).y();
            }
        }
        this.c++;
        return y4bVar;
    }

    public void c(s7f s7fVar) {
    }
}
