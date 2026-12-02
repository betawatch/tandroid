// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class f42 extends lc9 {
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
            i42 i42Var = (i42) pd9Var.a;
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

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View i42Var;
        Context context = this.c;
        if (i == 0) {
            i42Var = new i42(context, this.n.c);
        } else if (i != 1) {
            i42Var = new View(context);
            i42Var.setTag(-33024);
        } else {
            i42Var = new View(context);
            i42Var.setLayoutParams(new bd9(-1, ol.M(56.0f)));
            i42Var.setTag(-33024);
        }
        return new wb9(i42Var);
    }
}
