// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c32 extends k99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public b32 f;
    public int h;
    public final /* synthetic */ g32 n;

    public c32(g32 g32Var, Context context) {
        this.n = g32Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // r99
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // r99
    public final void f() {
        super.f();
        this.n.R();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        TLRPC.User user;
        if (na9Var.f == 0) {
            f32 f32Var = (f32) na9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof rv2) {
                rv2 rv2Var = (rv2) E;
                user = rv2Var.m;
                if (user == null) {
                    f32Var.setCurrentId(rv2Var.a);
                    f32Var.a(null, (CharSequence) this.e.get(i - 1), new y22(rv2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                f32Var.a(user, (CharSequence) this.e.get(i - 1), new z22(user, (byte) 1), z);
            }
            boolean containsKey = this.n.x.containsKey(w22.a(E));
            xg2 xg2Var = f32Var.d;
            if (xg2Var.getVisibility() != 0) {
                xg2Var.setVisibility(0);
            }
            xg2Var.a(containsKey, false);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View f32Var;
        Context context = this.c;
        if (i == 0) {
            f32Var = new f32(context, this.n.a);
        } else if (i != 1) {
            f32Var = new View(context);
            f32Var.setTag(-33024);
        } else {
            f32Var = new View(context);
            f32Var.setLayoutParams(new z99(-1, gl.M(56.0f)));
            f32Var.setTag(-33024);
        }
        return new v89(f32Var);
    }
}
