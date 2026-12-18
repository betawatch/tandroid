// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bw8 extends uac {
    public static final Object j = new Object();
    public final g57 e;
    public final boolean f;
    public final boolean g;
    public final a57 h;
    public final long i;

    public bw8(cw8 cw8Var) {
        this.e = cw8Var.u();
        this.f = cw8Var.c0();
        this.g = cw8Var.u0();
        this.h = cw8Var.P0() ? a57.f : null;
        this.i = ovc.X(cw8Var.z());
    }

    @Override // uac
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // uac
    public final rac f(int i, rac racVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        racVar.h(obj, obj, 0, this.i, 0L, false);
        return racVar;
    }

    @Override // uac
    public final int h() {
        return 1;
    }

    @Override // uac
    public final Object l(int i) {
        return j;
    }

    @Override // uac
    public final tac m(int i, tac tacVar, long j2) {
        tacVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        tacVar.j = false;
        return tacVar;
    }

    @Override // uac
    public final int o() {
        return 1;
    }
}
