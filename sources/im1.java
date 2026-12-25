// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class im1 extends g4d {
    public final Activity a;
    public final int b;
    public final int c;
    public final z6c d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ jm1 f;

    public im1(jm1 jm1Var, Activity activity, int i, long j, int i2, z6c z6cVar) {
        this.f = jm1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = z6cVar;
        i();
    }

    @Override // g4d
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // g4d
    public final View d(int i) {
        return new hm1(this.f, this.a, i, this.b, this.c, new cf((Object) this, i, (byte) 14), this.d);
    }

    @Override // g4d
    public final int e() {
        return this.e.size();
    }

    @Override // g4d
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : uo6.M0(2131747986, null) : uo6.M0(2131747987, null);
    }

    @Override // g4d
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((yrc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        jm1 jm1Var = this.f;
        if (!jm1Var.r.isEmpty()) {
            arrayList.add(yrc.F(1));
        }
        if (jm1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(yrc.F(0));
    }
}
