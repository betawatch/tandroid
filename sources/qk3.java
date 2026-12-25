// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qk3 extends k4b implements lxb {
    public final String r;
    public final uxb s;

    public qk3(String str, uxb uxbVar) {
        super(new qxb[2], new rxb[2]);
        this.r = str;
        q(1024);
        this.s = uxbVar;
    }

    @Override // k4b
    public final ze3 f() {
        return new qxb();
    }

    @Override // k4b
    public final bf3 g() {
        return new p4b(this);
    }

    @Override // ue3
    public final String getName() {
        return this.r;
    }

    @Override // k4b
    public final xe3 h(Throwable th) {
        return new mxb("Unexpected decode error", th);
    }

    @Override // k4b
    public final xe3 i(ze3 ze3Var, bf3 bf3Var, boolean z) {
        qxb qxbVar = (qxb) ze3Var;
        rxb rxbVar = (rxb) bf3Var;
        try {
            ByteBuffer byteBuffer = qxbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            uxb uxbVar = this.s;
            if (z) {
                uxbVar.reset();
            }
            kxb j = uxbVar.j(0, limit, array);
            long j2 = qxbVar.e;
            long j3 = qxbVar.r;
            rxbVar.timeUs = j2;
            rxbVar.a = j;
            if (j3 != Long.MAX_VALUE) {
                j2 = j3;
            }
            rxbVar.b = j2;
            rxbVar.shouldBeSkipped = false;
            return null;
        } catch (mxb e) {
            return e;
        }
    }

    @Override // lxb
    public final void b(long j) {
    }
}
