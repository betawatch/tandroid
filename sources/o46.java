// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public class o46 {
    public final View a;
    public View b;
    public final ubf c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final fm1 i;
    public final fc5 j;
    public int k;
    public int l;

    public o46(View view, boolean z, ubf ubfVar) {
        fm1 fm1Var = new fm1(this, (byte) 7);
        this.i = fm1Var;
        fc5 fc5Var = new fc5(this, (byte) 1);
        this.j = fc5Var;
        this.a = view;
        this.c = ubfVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(fc5Var);
            view.addOnLayoutChangeListener(fm1Var);
        }
        view.addOnAttachStateChangeListener(new n46(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < nm.M(20.0f) + nm.n) {
                return;
            } else {
                this.e = false;
            }
        }
        ubf ubfVar = this.c;
        if (ubfVar != null) {
            ubfVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > nm.M(20.0f) + nm.n || this.e;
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
            WeakHashMap weakHashMap = cif.a;
            b4g a = vhf.a(view);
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
            height = Math.max(0, height - nm.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}
