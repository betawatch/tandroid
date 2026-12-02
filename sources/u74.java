// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class u74 implements zjc, bl8 {
    public zjc a;
    public u74 b;

    public final void a() {
        u74 u74Var = this.b;
        if (u74Var != null) {
            u74Var.a();
        }
    }

    @Override // zjc
    public final void b(long j, long j2, jq4 jq4Var, MediaFormat mediaFormat) {
        zjc zjcVar = this.a;
        if (zjcVar != null) {
            zjcVar.b(j, j2, jq4Var, mediaFormat);
        }
    }

    public final void c() {
        u74 u74Var = this.b;
        if (u74Var != null) {
            u74Var.c();
        }
    }

    @Override // bl8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (zjc) obj;
            return;
        }
        if (i == 8) {
            this.b = (u74) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            nic.d();
        }
    }
}
