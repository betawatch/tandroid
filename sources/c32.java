// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c32 extends qa9 {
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

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // xa9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // xa9
    public final void f() {
        super.f();
        this.n.R();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        TLRPC.User user;
        if (ub9Var.f == 0) {
            f32 f32Var = (f32) ub9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof tv2) {
                tv2 tv2Var = (tv2) E;
                user = tv2Var.m;
                if (user == null) {
                    f32Var.setCurrentId(tv2Var.a);
                    f32Var.a(null, (CharSequence) this.e.get(i - 1), new y22(tv2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                f32Var.a(user, (CharSequence) this.e.get(i - 1), new z22(user, (byte) 1), z);
            }
            boolean containsKey = this.n.x.containsKey(w22.a(E));
            yg2 yg2Var = f32Var.d;
            if (yg2Var.getVisibility() != 0) {
                yg2Var.setVisibility(0);
            }
            yg2Var.a(containsKey, false);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View f32Var;
        Context context = this.c;
        if (i == 0) {
            f32Var = new f32(context, this.n.a);
        } else if (i != 1) {
            f32Var = new View(context);
            f32Var.setTag(-33024);
        } else {
            f32Var = new View(context);
            f32Var.setLayoutParams(new gb9(-1, hl.M(56.0f)));
            f32Var.setTag(-33024);
        }
        return new ba9(f32Var);
    }
}
