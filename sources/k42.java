// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k42 extends fg9 {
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

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // lg9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // lg9
    public final void f() {
        super.f();
        this.n.g0();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        TLRPC.User user;
        if (hh9Var.f == 0) {
            n42 n42Var = (n42) hh9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof yx2) {
                yx2 yx2Var = (yx2) E;
                user = yx2Var.m;
                if (user == null) {
                    n42Var.setCurrentId(yx2Var.a);
                    n42Var.a(null, (CharSequence) this.e.get(i - 1), new g42(yx2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                n42Var.a(user, (CharSequence) this.e.get(i - 1), new h42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(e42.a(E));
            yi2 yi2Var = n42Var.d;
            if (yi2Var.getVisibility() != 0) {
                yi2Var.setVisibility(0);
            }
            yi2Var.a(containsKey, false);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View n42Var;
        Context context = this.c;
        if (i == 0) {
            n42Var = new n42(context, this.n.c);
        } else if (i != 1) {
            n42Var = new View(context);
            n42Var.setTag(-33024);
        } else {
            n42Var = new View(context);
            n42Var.setLayoutParams(new tg9(-1, bm.M(56.0f)));
            n42Var.setTag(-33024);
        }
        return new qf9(n42Var);
    }
}
