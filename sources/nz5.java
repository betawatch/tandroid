// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public class nz5 {
    public final View a;
    public View b;
    public final rfc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final pl1 i;
    public final d65 j;
    public int k;
    public int l;

    public nz5(View view, boolean z, rfc rfcVar) {
        pl1 pl1Var = new pl1(this, (byte) 4);
        this.i = pl1Var;
        d65 d65Var = new d65(this, (byte) 1);
        this.j = d65Var;
        this.a = view;
        this.c = rfcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(d65Var);
            view.addOnLayoutChangeListener(pl1Var);
        }
        view.addOnAttachStateChangeListener(new mz5(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < hm.L(20.0f) + hm.n) {
                return;
            } else {
                this.e = false;
            }
        }
        rfc rfcVar = this.c;
        if (rfcVar != null) {
            rfcVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > hm.L(20.0f) + hm.n || this.e;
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
            WeakHashMap weakHashMap = lkc.a;
            t5d a = ekc.a(view);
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
            height = Math.max(0, height - hm.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}
