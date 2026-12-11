// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k42 extends xe9 {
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

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // df9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // df9
    public final void f() {
        super.f();
        this.n.f0();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        TLRPC.User user;
        if (zf9Var.f == 0) {
            n42 n42Var = (n42) zf9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof mx2) {
                mx2 mx2Var = (mx2) E;
                user = mx2Var.m;
                if (user == null) {
                    n42Var.setCurrentId(mx2Var.a);
                    n42Var.a(null, (CharSequence) this.e.get(i - 1), new g42(mx2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                n42Var.a(user, (CharSequence) this.e.get(i - 1), new h42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(e42.a(E));
            mi2 mi2Var = n42Var.d;
            if (mi2Var.getVisibility() != 0) {
                mi2Var.setVisibility(0);
            }
            mi2Var.a(containsKey, false);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View n42Var;
        Context context = this.c;
        if (i == 0) {
            n42Var = new n42(context, this.n.c);
        } else if (i != 1) {
            n42Var = new View(context);
            n42Var.setTag(-33024);
        } else {
            n42Var = new View(context);
            n42Var.setLayoutParams(new lf9(-1, am.M(56.0f)));
            n42Var.setTag(-33024);
        }
        return new ie9(n42Var);
    }
}
