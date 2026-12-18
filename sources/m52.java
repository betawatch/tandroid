// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m52 extends an9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public l52 f;
    public int h;
    public final /* synthetic */ q52 n;

    public m52(q52 q52Var, Context context) {
        this.n = q52Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // gn9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // gn9
    public final void f() {
        super.f();
        this.n.f0();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        TLRPC.User user;
        if (co9Var.f == 0) {
            p52 p52Var = (p52) co9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof dz2) {
                dz2 dz2Var = (dz2) E;
                user = dz2Var.m;
                if (user == null) {
                    p52Var.setCurrentId(dz2Var.a);
                    p52Var.a(null, (CharSequence) this.e.get(i - 1), new i52(dz2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                p52Var.a(user, (CharSequence) this.e.get(i - 1), new j52(user, (byte) 1), z);
            }
            boolean containsKey = this.n.Q.containsKey(g52.a(E));
            ck2 ck2Var = p52Var.d;
            if (ck2Var.getVisibility() != 0) {
                ck2Var.setVisibility(0);
            }
            ck2Var.a(containsKey, false);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View p52Var;
        Context context = this.c;
        if (i == 0) {
            p52Var = new p52(context, this.n.c);
        } else if (i != 1) {
            p52Var = new View(context);
            p52Var.setTag(-33024);
        } else {
            p52Var = new View(context);
            p52Var.setLayoutParams(new on9(-1, cm.M(56.0f)));
            p52Var.setTag(-33024);
        }
        return new lm9(p52Var);
    }
}
