// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g42 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public f42 f;
    public int h;
    public final /* synthetic */ k42 n;

    public g42(k42 k42Var, Context context) {
        this.n = k42Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // sc9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // sc9
    public final void f() {
        super.f();
        this.n.f0();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        TLRPC.User user;
        if (pd9Var.f == 0) {
            j42 j42Var = (j42) pd9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof gx2) {
                gx2 gx2Var = (gx2) E;
                user = gx2Var.m;
                if (user == null) {
                    j42Var.setCurrentId(gx2Var.a);
                    j42Var.a(null, (CharSequence) this.e.get(i - 1), new c42(gx2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                j42Var.a(user, (CharSequence) this.e.get(i - 1), new d42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(a42.a(E));
            ei2 ei2Var = j42Var.d;
            if (ei2Var.getVisibility() != 0) {
                ei2Var.setVisibility(0);
            }
            ei2Var.a(containsKey, false);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View j42Var;
        Context context = this.c;
        if (i == 0) {
            j42Var = new j42(context, this.n.c);
        } else if (i != 1) {
            j42Var = new View(context);
            j42Var.setTag(-33024);
        } else {
            j42Var = new View(context);
            j42Var.setLayoutParams(new bd9(-1, pl.M(56.0f)));
            j42Var.setTag(-33024);
        }
        return new wb9(j42Var);
    }
}
