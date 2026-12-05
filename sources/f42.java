// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f42 extends sd9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public e42 f;
    public int h;
    public final /* synthetic */ j42 n;

    public f42(j42 j42Var, Context context) {
        this.n = j42Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // yd9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // yd9
    public final void f() {
        super.f();
        this.n.f0();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        TLRPC.User user;
        if (ue9Var.f == 0) {
            i42 i42Var = (i42) ue9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof fx2) {
                fx2 fx2Var = (fx2) E;
                user = fx2Var.m;
                if (user == null) {
                    i42Var.setCurrentId(fx2Var.a);
                    i42Var.a(null, (CharSequence) this.e.get(i - 1), new b42(fx2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                i42Var.a(user, (CharSequence) this.e.get(i - 1), new c42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(z32.a(E));
            di2 di2Var = i42Var.d;
            if (di2Var.getVisibility() != 0) {
                di2Var.setVisibility(0);
            }
            di2Var.a(containsKey, false);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View i42Var;
        Context context = this.c;
        if (i == 0) {
            i42Var = new i42(context, this.n.c);
        } else if (i != 1) {
            i42Var = new View(context);
            i42Var.setTag(-33024);
        } else {
            i42Var = new View(context);
            i42Var.setLayoutParams(new ge9(-1, pl.M(56.0f)));
            i42Var.setTag(-33024);
        }
        return new dd9(i42Var);
    }
}
