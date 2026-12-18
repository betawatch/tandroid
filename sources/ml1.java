// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ml1 extends h3d {
    public final Activity a;
    public final int b;
    public final int c;
    public final f6c d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ nl1 f;

    public ml1(nl1 nl1Var, Activity activity, int i, long j, int i2, f6c f6cVar) {
        this.f = nl1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = f6cVar;
        i();
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // h3d
    public final View d(int i) {
        return new ll1(this.f, this.a, i, this.b, this.c, new ce((Object) this, i, (byte) 14), this.d);
    }

    @Override // h3d
    public final int e() {
        return this.e.size();
    }

    @Override // h3d
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : on6.M0(2131748027, null) : on6.M0(2131748028, null);
    }

    @Override // h3d
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((zqc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        nl1 nl1Var = this.f;
        if (!nl1Var.r.isEmpty()) {
            arrayList.add(zqc.F(1));
        }
        if (nl1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(zqc.F(0));
    }
}
