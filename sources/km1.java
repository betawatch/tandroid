// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class km1 extends r5d {
    public final Activity a;
    public final int b;
    public final int c;
    public final h8c d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ lm1 f;

    public km1(lm1 lm1Var, Activity activity, int i, long j, int i2, h8c h8cVar) {
        this.f = lm1Var;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = h8cVar;
        i();
    }

    @Override // r5d
    public final void b(View view, int i, int i2) {
        this.f.b.L(view);
    }

    @Override // r5d
    public final View d(int i) {
        return new jm1(this.f, this.a, i, this.b, this.c, new cf((Object) this, i, (byte) 14), this.d);
    }

    @Override // r5d
    public final int e() {
        return this.e.size();
    }

    @Override // r5d
    public final CharSequence g(int i) {
        int h = h(i);
        return h != 0 ? h != 1 ? "" : xo6.M0(2131747983, null) : xo6.M0(2131747984, null);
    }

    @Override // r5d
    public final int h(int i) {
        if (i < 0) {
            return 1;
        }
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            return ((htc) arrayList.get(i)).A;
        }
        return 1;
    }

    public final void i() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        lm1 lm1Var = this.f;
        if (!lm1Var.r.isEmpty()) {
            arrayList.add(htc.F(1));
        }
        if (lm1Var.s.isEmpty()) {
            return;
        }
        arrayList.add(htc.F(0));
    }
}
