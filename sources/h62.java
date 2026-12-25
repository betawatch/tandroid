// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h62 extends tn9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public g62 f;
    public int h;
    public final /* synthetic */ l62 n;

    public h62(l62 l62Var, Context context) {
        this.n = l62Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 0;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 < 0 || i2 >= this.d.size()) {
            return null;
        }
        return this.d.get(i2);
    }

    @Override // zn9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // zn9
    public final void f() {
        super.f();
        this.n.f0();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        TLRPC.User user;
        if (vo9Var.f == 0) {
            k62 k62Var = (k62) vo9Var.a;
            boolean z = i != b() + (-2);
            Object E = E(i);
            if (E instanceof e03) {
                e03 e03Var = (e03) E;
                user = e03Var.m;
                if (user == null) {
                    k62Var.setCurrentId(e03Var.a);
                    k62Var.a(null, (CharSequence) this.e.get(i - 1), new d62(e03Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                k62Var.a(user, (CharSequence) this.e.get(i - 1), new e62(user, (byte) 1), z);
            }
            boolean containsKey = this.n.Q.containsKey(b62.a(E));
            dl2 dl2Var = k62Var.d;
            if (dl2Var.getVisibility() != 0) {
                dl2Var.setVisibility(0);
            }
            dl2Var.a(containsKey, false);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View k62Var;
        Context context = this.c;
        if (i == 0) {
            k62Var = new k62(context, this.n.c);
        } else if (i != 1) {
            k62Var = new View(context);
            k62Var.setTag(-33024);
        } else {
            k62Var = new View(context);
            k62Var.setLayoutParams(new ho9(-1, cn.M(56.0f)));
            k62Var.setTag(-33024);
        }
        return new en9(k62Var);
    }
}
