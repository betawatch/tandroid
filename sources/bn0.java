// default package

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class bn0 {
    public final f25 a;
    public final f25 b;
    public final f25 c;
    public int d;
    public int e;
    public l99 f;
    public l99 g;
    public vrf h;
    public ViewGroup i;
    public n15 j;
    public boolean k;

    public bn0(f25 f25Var, f25 f25Var2, f25 f25Var3) {
        this.a = f25Var;
        this.b = f25Var2;
        this.c = f25Var3;
    }

    public final zm0 a(View view) {
        return c(view, null, false);
    }

    public final zm0 b(View view, rm0 rm0Var) {
        return c(view, rm0Var, false);
    }

    public zm0 c(View view, rm0 rm0Var, boolean z) {
        zm0 zm0Var;
        f25 f25Var = this.c;
        f25 f25Var2 = this.a;
        f25 f25Var3 = this.b;
        if (f25Var2 == f25Var3 && f25Var3 == f25Var) {
            zm0Var = f25Var2 instanceof an0 ? ((an0) f25Var2).b() : new zm0(f25Var2, f25Var2, f25Var2);
        } else {
            zm0 zm0Var2 = new zm0(f25Var2, f25Var3, f25Var);
            if (f25Var2 instanceof an0) {
                ((an0) f25Var2).c(zm0Var2);
            }
            if (f25Var3 != f25Var2 && (f25Var3 instanceof an0)) {
                ((an0) f25Var3).c(zm0Var2);
            }
            if (f25Var != f25Var2 && f25Var != f25Var3 && (f25Var instanceof an0)) {
                ((an0) f25Var).c(zm0Var2);
            }
            zm0Var = zm0Var2;
        }
        if (this.k && !zm0Var.b0) {
            zm0Var.b0 = true;
            zm0Var.e0 = true;
        }
        zm0Var.q(rm0Var);
        int i = this.d;
        int i2 = this.e;
        zm0Var.O = i;
        zm0Var.P = i2;
        l99 l99Var = this.g;
        if (l99Var != null && view != null) {
            l99Var.add(view);
        }
        n15 n15Var = this.j;
        if (n15Var != null && view != null) {
            n15Var.c.add(new m15(view, zm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new n(zm0Var, new WeakReference(view), (byte) 17), z);
        }
        l99 l99Var2 = this.f;
        if (l99Var2 != null) {
            l99Var2.add(zm0Var);
        }
        return zm0Var;
    }

    public final void d() {
        l99 l99Var = this.g;
        if (l99Var != null) {
            Iterator it = l99Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(vrf vrfVar, ViewGroup viewGroup) {
        this.h = vrfVar;
        this.i = viewGroup;
    }
}
