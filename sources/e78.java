// default package

import android.net.Uri;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e78 implements jh6 {
    public final long a;
    public final n93 b;
    public final byte c;
    public final cab d;
    public final d78 e;
    public volatile Object f;

    public e78(ewf ewfVar) {
        this.d = new cab((h93) ewfVar.b);
        this.b = (n93) ewfVar.c;
        this.c = (byte) 4;
        this.e = (d78) ewfVar.d;
        this.a = eh6.h.getAndIncrement();
    }

    @Override // jh6
    public final void a() {
        this.d.b = 0L;
        l93 l93Var = new l93(this.d, this.b);
        try {
            l93Var.a.open(l93Var.b);
            l93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.q(uri, l93Var);
        } finally {
            t7f.h(l93Var);
        }
    }

    @Override // jh6
    public final void e() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e78(h93 h93Var, n93 n93Var, int i, d78 d78Var) {
        this.d = new cab(h93Var);
        this.b = n93Var;
        this.c = i;
        this.e = d78Var;
        this.a = eh6.h.getAndIncrement();
    }
}
