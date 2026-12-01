// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rj1 extends tnc {
    public final Activity a;
    public final int b;
    public final int c;
    public final atb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ sj1 f;

    public rj1(sj1 sj1Var, Activity activity, int i, long j, int i2, atb atbVar) {
        this.f = sj1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = atbVar;
        i();
    }

    @Override // tnc
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // tnc
    public final View d(int i) {
        return new qj1(this.f, this.a, i, this.b, this.c, new yd((Object) this, i, (byte) 13), this.d);
    }

    @Override // tnc
    public final int e() {
        return this.e.size();
    }

    @Override // tnc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : ue6.M0(2131748098, null) : ue6.M0(2131748099, null);
    }

    @Override // tnc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((hdc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        sj1 sj1Var = this.f;
        if (!sj1Var.n.isEmpty()) {
            arrayList.add(hdc.E(1));
        }
        if (sj1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(hdc.E(0));
    }
}
