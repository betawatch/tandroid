// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class k94 implements uoc, cp8 {
    public uoc a;
    public k94 b;

    public final void a() {
        k94 k94Var = this.b;
        if (k94Var != null) {
            k94Var.a();
        }
    }

    @Override // uoc
    public final void b(long j, long j2, fs4 fs4Var, MediaFormat mediaFormat) {
        uoc uocVar = this.a;
        if (uocVar != null) {
            uocVar.b(j, j2, fs4Var, mediaFormat);
        }
    }

    public final void c() {
        k94 k94Var = this.b;
        if (k94Var != null) {
            k94Var.c();
        }
    }

    @Override // cp8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (uoc) obj;
            return;
        }
        if (i == 8) {
            this.b = (k94) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            gfc.e();
        }
    }
}
