// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k42 extends zf9 {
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

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // fg9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // fg9
    public final void f() {
        super.f();
        this.n.g0();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        TLRPC.User user;
        if (bh9Var.f == 0) {
            n42 n42Var = (n42) bh9Var.a;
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

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View n42Var;
        Context context = this.c;
        if (i == 0) {
            n42Var = new n42(context, this.n.c);
        } else if (i != 1) {
            n42Var = new View(context);
            n42Var.setTag(-33024);
        } else {
            n42Var = new View(context);
            n42Var.setLayoutParams(new ng9(-1, bm.M(56.0f)));
            n42Var.setTag(-33024);
        }
        return new kf9(n42Var);
    }
}
