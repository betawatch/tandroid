// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class dig {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ ai0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ ai0 f;

    public dig(ai0 ai0Var, int i, Bundle bundle) {
        this.f = ai0Var;
        Boolean bool = Boolean.TRUE;
        this.c = ai0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(ks2 ks2Var);

    public final void c() {
        d();
        ai0 ai0Var = this.c;
        synchronized (ai0Var.q) {
            ai0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
