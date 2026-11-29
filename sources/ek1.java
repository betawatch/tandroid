// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ek1 extends plc {
    public final Activity a;
    public final int b;
    public final int c;
    public final wqb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ fk1 f;

    public ek1(fk1 fk1Var, Activity activity, int i, long j, int i2, wqb wqbVar) {
        this.f = fk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = wqbVar;
        i();
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        this.f.b.M(view);
    }

    @Override // plc
    public final View d(int i) {
        return new dk1(this.f, this.a, i, this.b, this.c, new ze((Object) this, i, (byte) 13), this.d);
    }

    @Override // plc
    public final int e() {
        return this.e.size();
    }

    @Override // plc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : nd6.M0(2131748074, null) : nd6.M0(2131748075, null);
    }

    @Override // plc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((ebc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        fk1 fk1Var = this.f;
        if (!fk1Var.n.isEmpty()) {
            arrayList.add(ebc.D(1));
        }
        if (fk1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(ebc.D(0));
    }
}
