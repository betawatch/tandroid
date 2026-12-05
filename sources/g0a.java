// default package

import java.io.Closeable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g0a implements m76, Closeable {
    public final String a;
    public final f0a b;
    public boolean c;

    public g0a(String str, f0a f0aVar) {
        this.a = str;
        this.b = f0aVar;
    }

    public final void a(bp bpVar, h76 h76Var) {
        bpVar.getClass();
        h76Var.getClass();
        if (this.c) {
            xob.c("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        h76Var.a(this);
        bpVar.f(this.a, this.b.e);
    }

    @Override // m76
    public final void b(p76 p76Var, f76 f76Var) {
        if (f76Var == f76.ON_DESTROY) {
            this.c = false;
            p76Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
