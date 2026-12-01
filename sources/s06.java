// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public class s06 {
    public final View a;
    public View b;
    public final vhc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final dl1 i;
    public final i75 j;
    public int k;
    public int l;

    public s06(View view, boolean z, vhc vhcVar) {
        dl1 dl1Var = new dl1(this, (byte) 5);
        this.i = dl1Var;
        i75 i75Var = new i75(this, (byte) 1);
        this.j = i75Var;
        this.a = view;
        this.c = vhcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(i75Var);
            view.addOnLayoutChangeListener(dl1Var);
        }
        view.addOnAttachStateChangeListener(new r06(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < gl.M(20.0f) + gl.n) {
                return;
            } else {
                this.e = false;
            }
        }
        vhc vhcVar = this.c;
        if (vhcVar != null) {
            vhcVar.a(Integer.valueOf(this.l));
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
            WeakHashMap weakHashMap = pmc.a;
            f8d a = imc.a(view);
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
