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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class lcd {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public ndd a;
    public final FrameLayout b;
    public int c;
    public final qh9 d = new qh9(0, false);

    public lcd(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = rrc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            wcd.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = ucd.e;
        View.OnApplyWindowInsetsListener tcdVar = new tcd(frameLayout, this);
        frameLayout.setTag(R.id.tag_window_insets_animation_callback, tcdVar);
        if (frameLayout.getTag(R.id.tag_compat_insets_dispatch) == null && frameLayout.getTag(R.id.tag_on_apply_window_listener) == null) {
            frameLayout.setOnApplyWindowInsetsListener(tcdVar);
        }
    }

    public static ndd a(ndd nddVar, View view, View view2) {
        if (view == null || view2 == null || nddVar == null) {
            return null;
        }
        RectF rectF = e;
        if (!gtc.c(view, view2, rectF)) {
            return null;
        }
        Rect rect = f;
        rectF.round(rect);
        int i = rect.left;
        int i2 = rect.top;
        int width = view2.getWidth() - rect.right;
        int height = view2.getHeight() - rect.bottom;
        if (i == 0 && i2 == 0 && width == 0 && height == 0) {
            return nddVar;
        }
        return nddVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
    }

    public void b(ycd ycdVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((kcd) it.next()).Q();
                }
            }
        }
    }

    public final void d(ndd nddVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((ycd) it.next()).a.c();
        }
        if (j4e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                kcd kcdVar = (kcd) it2.next();
                ndd a = a(nddVar, kcdVar.S(), this.b);
                if (a != null) {
                    kcdVar.p(a);
                }
            }
        }
    }

    public eza e(ycd ycdVar, eza ezaVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((kcd) it.next()).x();
            }
        }
        this.c++;
        return ezaVar;
    }

    public void c(ycd ycdVar) {
    }
}
