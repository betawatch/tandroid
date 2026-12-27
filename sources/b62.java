// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b62 extends on9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public a62 f;
    public int h;
    public final /* synthetic */ f62 n;

    public b62(f62 f62Var, Context context) {
        this.n = f62Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // un9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // un9
    public final void f() {
        super.f();
        this.n.g0();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLRPC.User user;
        if (qo9Var.f == 0) {
            e62 e62Var = (e62) qo9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof xz2) {
                xz2 xz2Var = (xz2) E;
                user = xz2Var.m;
                if (user == null) {
                    e62Var.setCurrentId(xz2Var.a);
                    e62Var.a(null, (CharSequence) this.e.get(i - 1), new x52(xz2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                e62Var.a(user, (CharSequence) this.e.get(i - 1), new y52(user, (byte) 1), z);
            }
            boolean containsKey = this.n.Q.containsKey(v52.a(E));
            vk2 vk2Var = e62Var.d;
            if (vk2Var.getVisibility() != 0) {
                vk2Var.setVisibility(0);
            }
            vk2Var.a(containsKey, false);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View e62Var;
        Context context = this.c;
        if (i == 0) {
            e62Var = new e62(context, this.n.c);
        } else if (i != 1) {
            e62Var = new View(context);
            e62Var.setTag(-33024);
        } else {
            e62Var = new View(context);
            e62Var.setLayoutParams(new co9(-1, an.M(56.0f)));
            e62Var.setTag(-33024);
        }
        return new zm9(e62Var);
    }
}
