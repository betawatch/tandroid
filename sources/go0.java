// default package

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class go0 {
    public final va5 a;
    public final va5 b;
    public final va5 c;
    public int d;
    public int e;
    public cp9 f;
    public cp9 g;
    public tne h;
    public ViewGroup i;
    public da5 j;
    public boolean k;

    public go0(va5 va5Var, va5 va5Var2, va5 va5Var3) {
        this.a = va5Var;
        this.b = va5Var2;
        this.c = va5Var3;
    }

    public final eo0 a(View view) {
        return c(view, null, false);
    }

    public final eo0 b(View view, wn0 wn0Var) {
        return c(view, wn0Var, false);
    }

    public eo0 c(View view, wn0 wn0Var, boolean z) {
        eo0 eo0Var;
        va5 va5Var = this.c;
        va5 va5Var2 = this.a;
        va5 va5Var3 = this.b;
        if (va5Var2 == va5Var3 && va5Var3 == va5Var) {
            eo0Var = va5Var2 instanceof fo0 ? ((fo0) va5Var2).b() : new eo0(va5Var2, va5Var2, va5Var2);
        } else {
            eo0 eo0Var2 = new eo0(va5Var2, va5Var3, va5Var);
            if (va5Var2 instanceof fo0) {
                ((fo0) va5Var2).c(eo0Var2);
            }
            if (va5Var3 != va5Var2 && (va5Var3 instanceof fo0)) {
                ((fo0) va5Var3).c(eo0Var2);
            }
            if (va5Var != va5Var2 && va5Var != va5Var3 && (va5Var instanceof fo0)) {
                ((fo0) va5Var).c(eo0Var2);
            }
            eo0Var = eo0Var2;
        }
        if (this.k && !eo0Var.b0) {
            eo0Var.b0 = true;
            eo0Var.e0 = true;
        }
        eo0Var.q(wn0Var);
        int i = this.d;
        int i2 = this.e;
        eo0Var.O = i;
        eo0Var.P = i2;
        cp9 cp9Var = this.g;
        if (cp9Var != null && view != null) {
            cp9Var.add(view);
        }
        da5 da5Var = this.j;
        if (da5Var != null && view != null) {
            da5Var.c.add(new ca5(view, eo0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new n(eo0Var, new WeakReference(view), (byte) 17), z);
        }
        cp9 cp9Var2 = this.f;
        if (cp9Var2 != null) {
            cp9Var2.add(eo0Var);
        }
        return eo0Var;
    }

    public final void d() {
        cp9 cp9Var = this.g;
        if (cp9Var != null) {
            Iterator it = cp9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(tne tneVar, ViewGroup viewGroup) {
        this.h = tneVar;
        this.i = viewGroup;
    }
}
