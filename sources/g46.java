// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public class g46 {
    public final View a;
    public View b;
    public final cnc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final bm1 i;
    public final ta5 j;
    public int k;
    public int l;

    public g46(View view, boolean z, cnc cncVar) {
        bm1 bm1Var = new bm1(this, (byte) 7);
        this.i = bm1Var;
        ta5 ta5Var = new ta5(this, (byte) 1);
        this.j = ta5Var;
        this.a = view;
        this.c = cncVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(ta5Var);
            view.addOnLayoutChangeListener(bm1Var);
        }
        view.addOnAttachStateChangeListener(new f46(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < bm.M(20.0f) + bm.n) {
                return;
            } else {
                this.e = false;
            }
        }
        cnc cncVar = this.c;
        if (cncVar != null) {
            cncVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > bm.M(20.0f) + bm.n || this.e;
    }

    public final void d() {
        int height;
        if (this.d) {
            return;
        }
        boolean z = this.f;
        View view = this.a;
        if (z) {
            View view2 = this.b;
            if (view2 != null) {
                view = view2;
            }
            WeakHashMap weakHashMap = vrc.a;
            rdd a = orc.a(view);
            height = a != null ? a.a.f(8).d : 0;
            this.l = height;
        } else {
            Rect rect = this.h;
            view.getWindowVisibleDisplayFrame(rect);
            View view3 = this.b;
            if (view3 != null) {
                view = view3;
            }
            height = view.getHeight() - rect.bottom;
            this.l = height;
        }
        if (this.g) {
            height = Math.max(0, height - bm.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}
