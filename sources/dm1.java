// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dm1 extends ine {
    public final Activity a;
    public final int b;
    public final int c;
    public final bqd d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ em1 f;

    public dm1(em1 em1Var, Activity activity, int i, long j, int i2, bqd bqdVar) {
        this.f = em1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = bqdVar;
        i();
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // ine
    public final View d(int i) {
        return new cm1(this.f, this.a, i, this.b, this.c, new bf((Object) this, i, (byte) 14), this.d);
    }

    @Override // ine
    public final int e() {
        return this.e.size();
    }

    @Override // ine
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : oo6.M0(2131747986, null) : oo6.M0(2131747987, null);
    }

    @Override // ine
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((zae) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        em1 em1Var = this.f;
        if (!em1Var.r.isEmpty()) {
            arrayList.add(zae.F(1));
        }
        if (em1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(zae.F(0));
    }
}
