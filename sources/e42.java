// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class e42 extends ai9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public d42 f;
    public int h;
    public final /* synthetic */ i42 n;

    public e42(i42 i42Var, Context context) {
        this.n = i42Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // gi9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // gi9
    public final void f() {
        super.f();
        this.n.f0();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        TLRPC.User user;
        if (cj9Var.f == 0) {
            h42 h42Var = (h42) cj9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof vx2) {
                vx2 vx2Var = (vx2) E;
                user = vx2Var.m;
                if (user == null) {
                    h42Var.setCurrentId(vx2Var.a);
                    h42Var.a(null, (CharSequence) this.e.get(i - 1), new a42(vx2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                h42Var.a(user, (CharSequence) this.e.get(i - 1), new b42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(y32.a(E));
            yi2 yi2Var = h42Var.d;
            if (yi2Var.getVisibility() != 0) {
                yi2Var.setVisibility(0);
            }
            yi2Var.a(containsKey, false);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View h42Var;
        Context context = this.c;
        if (i == 0) {
            h42Var = new h42(context, this.n.c);
        } else if (i != 1) {
            h42Var = new View(context);
            h42Var.setTag(-33024);
        } else {
            h42Var = new View(context);
            h42Var.setLayoutParams(new oi9(-1, bm.M(56.0f)));
            h42Var.setTag(-33024);
        }
        return new lh9(h42Var);
    }
}
