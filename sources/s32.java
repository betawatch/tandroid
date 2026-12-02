// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class s32 extends tb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public r32 f;
    public int h;
    public final /* synthetic */ w32 n;

    public s32(w32 w32Var, Context context) {
        this.n = w32Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // cc9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // cc9
    public final void f() {
        super.f();
        this.n.f0();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        TLRPC.User user;
        if (zc9Var.f == 0) {
            v32 v32Var = (v32) zc9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof mw2) {
                mw2 mw2Var = (mw2) E;
                user = mw2Var.m;
                if (user == null) {
                    v32Var.setCurrentId(mw2Var.a);
                    v32Var.a(null, (CharSequence) this.e.get(i - 1), new o32(mw2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                v32Var.a(user, (CharSequence) this.e.get(i - 1), new p32(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(m32.a(E));
            qh2 qh2Var = v32Var.d;
            if (qh2Var.getVisibility() != 0) {
                qh2Var.setVisibility(0);
            }
            qh2Var.a(containsKey, false);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View v32Var;
        Context context = this.c;
        if (i == 0) {
            v32Var = new v32(context, this.n.c);
        } else if (i != 1) {
            v32Var = new View(context);
            v32Var.setTag(-33024);
        } else {
            v32Var = new View(context);
            v32Var.setLayoutParams(new lc9(-1, gl.M(56.0f)));
            v32Var.setTag(-33024);
        }
        return new eb9(v32Var);
    }
}
