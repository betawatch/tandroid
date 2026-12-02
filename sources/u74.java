// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
