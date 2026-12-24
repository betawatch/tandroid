// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class k94 implements ksc, yq8 {
    public ksc a;
    public k94 b;

    public final void a() {
        k94 k94Var = this.b;
        if (k94Var != null) {
            k94Var.a();
        }
    }

    @Override // ksc
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        ksc kscVar = this.a;
        if (kscVar != null) {
            kscVar.b(j, j2, is4Var, mediaFormat);
        }
    }

    public final void c() {
        k94 k94Var = this.b;
        if (k94Var != null) {
            k94Var.c();
        }
    }

    @Override // yq8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (ksc) obj;
            return;
        }
        if (i == 8) {
            this.b = (k94) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            gic.e();
        }
    }
}
