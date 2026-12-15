// default package

import android.net.Uri;
import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a78 implements jh6 {
    public final long a;
    public final ia3 b;
    public final byte c;
    public final acb d;
    public final z68 e;
    public volatile Object f;

    public a78(cia ciaVar) {
        this.d = new acb((ca3) ciaVar.c);
        this.b = (ia3) ciaVar.d;
        this.c = (byte) 4;
        this.e = (z68) ciaVar.e;
        this.a = eh6.h.getAndIncrement();
    }

    @Override // jh6
    public final void a() {
        this.d.b = 0L;
        ga3 ga3Var = new ga3(this.d, this.b);
        try {
            ga3Var.a.open(ga3Var.b);
            ga3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.s(uri, ga3Var);
            try {
                ga3Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = smc.a;
            try {
                ga3Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // jh6
    public final void c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a78(ca3 ca3Var, ia3 ia3Var, int i, z68 z68Var) {
        this.d = new acb(ca3Var);
        this.b = ia3Var;
        this.c = i;
        this.e = z68Var;
        this.a = eh6.h.getAndIncrement();
    }
}
