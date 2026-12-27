// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c62 extends no9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public b62 f;
    public int h;
    public final /* synthetic */ g62 n;

    public c62(g62 g62Var, Context context) {
        this.n = g62Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // to9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // to9
    public final void f() {
        super.f();
        this.n.g0();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        TLRPC.User user;
        if (pp9Var.f == 0) {
            f62 f62Var = (f62) pp9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof yz2) {
                yz2 yz2Var = (yz2) E;
                user = yz2Var.m;
                if (user == null) {
                    f62Var.setCurrentId(yz2Var.a);
                    f62Var.a(null, (CharSequence) this.e.get(i - 1), new y52(yz2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                f62Var.a(user, (CharSequence) this.e.get(i - 1), new z52(user, (byte) 1), z);
            }
            boolean containsKey = this.n.Q.containsKey(w52.a(E));
            wk2 wk2Var = f62Var.d;
            if (wk2Var.getVisibility() != 0) {
                wk2Var.setVisibility(0);
            }
            wk2Var.a(containsKey, false);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View f62Var;
        Context context = this.c;
        if (i == 0) {
            f62Var = new f62(context, this.n.c);
        } else if (i != 1) {
            f62Var = new View(context);
            f62Var.setTag(-33024);
        } else {
            f62Var = new View(context);
            f62Var.setLayoutParams(new bp9(-1, an.M(56.0f)));
            f62Var.setTag(-33024);
        }
        return new yn9(f62Var);
    }
}
