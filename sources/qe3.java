// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qe3 extends rpa implements gib {
    public final String r;
    public final pib s;

    public qe3(String str, pib pibVar) {
        super(new lib[2], new mib[2]);
        this.r = str;
        q(1024);
        this.s = pibVar;
    }

    @Override // rpa
    public final ea3 f() {
        return new lib();
    }

    @Override // rpa
    public final ga3 g() {
        return new wpa(this);
    }

    @Override // z93
    public final String getName() {
        return this.r;
    }

    @Override // rpa
    public final ca3 h(Throwable th) {
        return new hib("Unexpected decode error", th);
    }

    @Override // rpa
    public final ca3 i(ea3 ea3Var, ga3 ga3Var, boolean z) {
        lib libVar = (lib) ea3Var;
        mib mibVar = (mib) ga3Var;
        try {
            ByteBuffer byteBuffer = libVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            pib pibVar = this.s;
            if (z) {
                pibVar.reset();
            }
            fib e = pibVar.e(0, limit, array);
            long j = libVar.e;
            long j2 = libVar.r;
            mibVar.timeUs = j;
            mibVar.a = e;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            mibVar.b = j;
            mibVar.shouldBeSkipped = false;
            return null;
        } catch (hib e2) {
            return e2;
        }
    }

    @Override // gib
    public final void b(long j) {
    }
}
