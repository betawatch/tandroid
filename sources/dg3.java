// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dg3 extends nra implements ekb {
    public final String r;
    public final nkb s;

    public dg3(String str, nkb nkbVar) {
        super(new jkb[2], new kkb[2]);
        this.r = str;
        q(1024);
        this.s = nkbVar;
    }

    @Override // nra
    public final rb3 f() {
        return new jkb();
    }

    @Override // nra
    public final tb3 g() {
        return new sra(this);
    }

    @Override // mb3
    public final String getName() {
        return this.r;
    }

    @Override // nra
    public final pb3 h(Throwable th) {
        return new fkb("Unexpected decode error", th);
    }

    @Override // nra
    public final pb3 i(rb3 rb3Var, tb3 tb3Var, boolean z) {
        jkb jkbVar = (jkb) rb3Var;
        kkb kkbVar = (kkb) tb3Var;
        try {
            ByteBuffer byteBuffer = jkbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            nkb nkbVar = this.s;
            if (z) {
                nkbVar.reset();
            }
            dkb s = nkbVar.s(0, limit, array);
            long j = jkbVar.e;
            long j2 = jkbVar.r;
            kkbVar.timeUs = j;
            kkbVar.a = s;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            kkbVar.b = j;
            kkbVar.shouldBeSkipped = false;
            return null;
        } catch (fkb e) {
            return e;
        }
    }

    @Override // ekb
    public final void b(long j) {
    }
}
