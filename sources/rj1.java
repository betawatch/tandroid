// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rj1 extends pnc {
    public final Activity a;
    public final int b;
    public final int c;
    public final ysb d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ sj1 f;

    public rj1(sj1 sj1Var, Activity activity, int i, long j, int i2, ysb ysbVar) {
        this.f = sj1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = ysbVar;
        i();
    }

    @Override // pnc
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // pnc
    public final View d(int i) {
        return new qj1(this.f, this.a, i, this.b, this.c, new yd((Object) this, i, (byte) 13), this.d);
    }

    @Override // pnc
    public final int e() {
        return this.e.size();
    }

    @Override // pnc
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : ve6.M0(2131748098, null) : ve6.M0(2131748099, null);
    }

    @Override // pnc
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((fdc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        sj1 sj1Var = this.f;
        if (!sj1Var.n.isEmpty()) {
            arrayList.add(fdc.E(1));
        }
        if (sj1Var.r.isEmpty()) {
            return;
        }
        arrayList.add(fdc.E(0));
    }
}
