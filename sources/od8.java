// default package

import android.net.Uri;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class od8 implements nm6 {
    public final long a;
    public final ob3 b;
    public final byte c;
    public final sjb d;
    public final nd8 e;
    public volatile Object f;

    public od8(zjd zjdVar) {
        this.d = new sjb((ib3) zjdVar.b);
        this.b = (ob3) zjdVar.c;
        this.c = (byte) 4;
        this.e = (nd8) zjdVar.d;
        this.a = im6.h.getAndIncrement();
    }

    @Override // nm6
    public final void a() {
        this.d.b = 0L;
        mb3 mb3Var = new mb3(this.d, this.b);
        try {
            mb3Var.a.open(mb3Var.b);
            mb3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.b1(uri, mb3Var);
        } finally {
            ovc.h(mb3Var);
        }
    }

    @Override // nm6
    public final void g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public od8(ib3 ib3Var, ob3 ob3Var, int i, nd8 nd8Var) {
        this.d = new sjb(ib3Var);
        this.b = ob3Var;
        this.c = i;
        this.e = nd8Var;
        this.a = im6.h.getAndIncrement();
    }
}
