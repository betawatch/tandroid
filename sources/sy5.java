// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public class sy5 {
    public final View a;
    public View b;
    public final gfc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final rk1 i;
    public final i55 j;
    public int k;
    public int l;

    public sy5(View view, boolean z, gfc gfcVar) {
        rk1 rk1Var = new rk1(this, (byte) 4);
        this.i = rk1Var;
        i55 i55Var = new i55(this, (byte) 1);
        this.j = i55Var;
        this.a = view;
        this.c = gfcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(i55Var);
            view.addOnLayoutChangeListener(rk1Var);
        }
        view.addOnAttachStateChangeListener(new ry5(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < gl.M(20.0f) + gl.n) {
                return;
            } else {
                this.e = false;
            }
        }
        gfc gfcVar = this.c;
        if (gfcVar != null) {
            gfcVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > gl.M(20.0f) + gl.n || this.e;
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
            WeakHashMap weakHashMap = zjc.a;
            i5d a = sjc.a(view);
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
            height = Math.max(0, height - gl.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}
