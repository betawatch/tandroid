// default package

import android.net.Uri;
import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class s28 implements td6 {
    public final long a;
    public final t83 b;
    public final byte c;
    public final b7b d;
    public final r28 e;
    public volatile Object f;

    public s28(e4d e4dVar) {
        this.d = new b7b((n83) e4dVar.b);
        this.b = (t83) e4dVar.c;
        this.c = (byte) 4;
        this.e = (r28) e4dVar.d;
        this.a = od6.h.getAndIncrement();
    }

    @Override // td6
    public final void a() {
        this.d.b = 0L;
        r83 r83Var = new r83(this.d, this.b);
        try {
            r83Var.a.open(r83Var.b);
            r83Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.y(uri, r83Var);
            try {
                r83Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = mhc.a;
            try {
                r83Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // td6
    public final void e() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s28(n83 n83Var, t83 t83Var, int i, r28 r28Var) {
        this.d = new b7b(n83Var);
        this.b = t83Var;
        this.c = i;
        this.e = r28Var;
        this.a = od6.h.getAndIncrement();
    }
}
