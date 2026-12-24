// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public class r46 {
    public final View a;
    public View b;
    public final cqc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final yl1 i;
    public final ab5 j;
    public int k;
    public int l;

    public r46(View view, boolean z, cqc cqcVar) {
        yl1 yl1Var = new yl1(this, (byte) 7);
        this.i = yl1Var;
        ab5 ab5Var = new ab5(this, (byte) 1);
        this.j = ab5Var;
        this.a = view;
        this.c = cqcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(ab5Var);
            view.addOnLayoutChangeListener(yl1Var);
        }
        view.addOnAttachStateChangeListener(new q46(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < bm.M(20.0f) + bm.n) {
                return;
            } else {
                this.e = false;
            }
        }
        cqc cqcVar = this.c;
        if (cqcVar != null) {
            cqcVar.a(Integer.valueOf(this.l));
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
            WeakHashMap weakHashMap = cvc.a;
            bhd a = vuc.a(view);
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
