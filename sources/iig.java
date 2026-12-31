// default package

import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class iig {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ bi0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ bi0 f;

    public iig(bi0 bi0Var, int i, Bundle bundle) {
        this.f = bi0Var;
        Boolean bool = Boolean.TRUE;
        this.c = bi0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(gt2 gt2Var);

    public final void c() {
        d();
        bi0 bi0Var = this.c;
        synchronized (bi0Var.q) {
            bi0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
