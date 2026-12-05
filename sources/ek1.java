// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ek1 extends dqc {
    public final Activity a;
    public final int b;
    public final int c;
    public final hvb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ fk1 f;

    public ek1(fk1 fk1Var, Activity activity, int i, long j, int i2, hvb hvbVar) {
        this.f = fk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = hvbVar;
        i();
    }

    @Override // dqc
    public final void b(View view, int i, int i2) {
        this.f.b.K(view);
    }

    @Override // dqc
    public final View d(int i) {
        return new dk1(this.f, this.a, i, this.b, this.c, new he((Object) this, i, (byte) 13), this.d);
    }

    @Override // dqc
    public final int e() {
        return this.e.size();
    }

    @Override // dqc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : ag6.M0(2131748095, null) : ag6.M0(2131748096, null);
    }

    @Override // dqc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((rfc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        fk1 fk1Var = this.f;
        if (!fk1Var.n.isEmpty()) {
            arrayList.add(rfc.E(1));
        }
        if (fk1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(rfc.E(0));
    }
}
