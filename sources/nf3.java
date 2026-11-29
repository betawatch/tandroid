// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nf3 extends soa implements jhb {
    public final String r;
    public final shb s;

    public nf3(String str, shb shbVar) {
        super(new ohb[2], new phb[2]);
        this.r = str;
        q(1024);
        this.s = shbVar;
    }

    @Override // soa
    public final ab3 f() {
        return new ohb();
    }

    @Override // soa
    public final cb3 g() {
        return new xoa(this);
    }

    @Override // va3
    public final String getName() {
        return this.r;
    }

    @Override // soa
    public final ya3 h(Throwable th) {
        return new khb("Unexpected decode error", th);
    }

    @Override // soa
    public final ya3 i(ab3 ab3Var, cb3 cb3Var, boolean z) {
        ohb ohbVar = (ohb) ab3Var;
        phb phbVar = (phb) cb3Var;
        try {
            ByteBuffer byteBuffer = ohbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            shb shbVar = this.s;
            if (z) {
                shbVar.reset();
            }
            ihb l = shbVar.l(0, limit, array);
            long j = ohbVar.e;
            long j2 = ohbVar.r;
            phbVar.timeUs = j;
            phbVar.a = l;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            phbVar.b = j;
            phbVar.shouldBeSkipped = false;
            return null;
        } catch (khb e) {
            return e;
        }
    }

    @Override // jhb
    public final void b(long j) {
    }
}
