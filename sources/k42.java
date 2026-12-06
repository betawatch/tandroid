// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k42 extends be9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public j42 f;
    public int h;
    public final /* synthetic */ o42 n;

    public k42(o42 o42Var, Context context) {
        this.n = o42Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // ie9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // ie9
    public final void f() {
        super.f();
        this.n.f0();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        TLRPC.User user;
        if (ef9Var.f == 0) {
            n42 n42Var = (n42) ef9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof kx2) {
                kx2 kx2Var = (kx2) E;
                user = kx2Var.m;
                if (user == null) {
                    n42Var.setCurrentId(kx2Var.a);
                    n42Var.a(null, (CharSequence) this.e.get(i - 1), new g42(kx2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                n42Var.a(user, (CharSequence) this.e.get(i - 1), new h42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(e42.a(E));
            ii2 ii2Var = n42Var.d;
            if (ii2Var.getVisibility() != 0) {
                ii2Var.setVisibility(0);
            }
            ii2Var.a(containsKey, false);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View n42Var;
        Context context = this.c;
        if (i == 0) {
            n42Var = new n42(context, this.n.c);
        } else if (i != 1) {
            n42Var = new View(context);
            n42Var.setTag(-33024);
        } else {
            n42Var = new View(context);
            n42Var.setLayoutParams(new qe9(-1, ul.M(56.0f)));
            n42Var.setTag(-33024);
        }
        return new md9(n42Var);
    }
}
