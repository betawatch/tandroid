// default package

import android.net.Uri;
import java.io.IOException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class i38 implements pe6 {
    public final long a;
    public final n93 b;
    public final byte c;
    public final u7b d;
    public final h38 e;
    public volatile Object f;

    public i38(d5d d5dVar) {
        this.d = new u7b((h93) d5dVar.b);
        this.b = (n93) d5dVar.c;
        this.c = (byte) 4;
        this.e = (h38) d5dVar.d;
        this.a = ke6.h.getAndIncrement();
    }

    @Override // pe6
    public final void a() {
        this.d.b = 0L;
        l93 l93Var = new l93(this.d, this.b);
        try {
            l93Var.a.open(l93Var.b);
            l93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.y(uri, l93Var);
            try {
                l93Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = hic.a;
            try {
                l93Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // pe6
    public final void e() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i38(h93 h93Var, n93 n93Var, int i, h38 h38Var) {
        this.d = new u7b(h93Var);
        this.b = n93Var;
        this.c = i;
        this.e = h38Var;
        this.a = ke6.h.getAndIncrement();
    }
}
