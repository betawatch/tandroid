// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uk1 extends ijf {
    public final Activity a;
    public final int b;
    public final int c;
    public final ule d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ vk1 f;

    public uk1(vk1 vk1Var, Activity activity, int i, long j, int i2, ule uleVar) {
        this.f = vk1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = uleVar;
        i();
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // ijf
    public final View d(int i) {
        return new tk1(this.f, this.a, i, this.b, this.c, new xe((Object) this, i, (byte) 14), this.d);
    }

    @Override // ijf
    public final int e() {
        return this.e.size();
    }

    @Override // ijf
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : fj6.M0(2131747953, null) : fj6.M0(2131747954, null);
    }

    @Override // ijf
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((v6f) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        vk1 vk1Var = this.f;
        if (!vk1Var.r.isEmpty()) {
            arrayList.add(v6f.F(1));
        }
        if (vk1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(v6f.F(0));
    }
}
