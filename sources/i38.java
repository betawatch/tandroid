// default package

import android.net.Uri;
import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class i38 implements oe6 {
    public final long a;
    public final m93 b;
    public final byte c;
    public final u7b d;
    public final h38 e;
    public volatile Object f;

    public i38(d5d d5dVar) {
        this.d = new u7b((g93) d5dVar.b);
        this.b = (m93) d5dVar.c;
        this.c = (byte) 4;
        this.e = (h38) d5dVar.d;
        this.a = je6.h.getAndIncrement();
    }

    @Override // oe6
    public final void a() {
        this.d.b = 0L;
        k93 k93Var = new k93(this.d, this.b);
        try {
            k93Var.a.open(k93Var.b);
            k93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.y(uri, k93Var);
            try {
                k93Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = hic.a;
            try {
                k93Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // oe6
    public final void e() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i38(g93 g93Var, m93 m93Var, int i, h38 h38Var) {
        this.d = new u7b(g93Var);
        this.b = m93Var;
        this.c = i;
        this.e = h38Var;
        this.a = je6.h.getAndIncrement();
    }
}
