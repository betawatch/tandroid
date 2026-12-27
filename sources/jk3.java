// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jk3 extends d4b implements exb {
    public final String r;
    public final nxb s;

    public jk3(String str, nxb nxbVar) {
        super(new jxb[2], new kxb[2]);
        this.r = str;
        q(1024);
        this.s = nxbVar;
    }

    @Override // d4b
    public final se3 f() {
        return new jxb();
    }

    @Override // d4b
    public final ue3 g() {
        return new i4b(this);
    }

    @Override // ne3
    public final String getName() {
        return this.r;
    }

    @Override // d4b
    public final qe3 h(Throwable th) {
        return new fxb("Unexpected decode error", th);
    }

    @Override // d4b
    public final qe3 i(se3 se3Var, ue3 ue3Var, boolean z) {
        jxb jxbVar = (jxb) se3Var;
        kxb kxbVar = (kxb) ue3Var;
        try {
            ByteBuffer byteBuffer = jxbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            nxb nxbVar = this.s;
            if (z) {
                nxbVar.reset();
            }
            dxb p = nxbVar.p(0, limit, array);
            long j = jxbVar.e;
            long j2 = jxbVar.r;
            kxbVar.timeUs = j;
            kxbVar.a = p;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            kxbVar.b = j;
            kxbVar.shouldBeSkipped = false;
            return null;
        } catch (fxb e) {
            return e;
        }
    }

    @Override // exb
    public final void b(long j) {
    }
}
