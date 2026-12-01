// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kf3 extends xqa implements ljb {
    public final String r;
    public final ujb s;

    public kf3(String str, ujb ujbVar) {
        super(new qjb[2], new rjb[2]);
        this.r = str;
        q(1024);
        this.s = ujbVar;
    }

    @Override // xqa
    public final ya3 f() {
        return new qjb();
    }

    @Override // xqa
    public final ab3 g() {
        return new cra(this);
    }

    @Override // ta3
    public final String getName() {
        return this.r;
    }

    @Override // xqa
    public final wa3 h(Throwable th) {
        return new mjb("Unexpected decode error", th);
    }

    @Override // xqa
    public final wa3 i(ya3 ya3Var, ab3 ab3Var, boolean z) {
        qjb qjbVar = (qjb) ya3Var;
        rjb rjbVar = (rjb) ab3Var;
        try {
            ByteBuffer byteBuffer = qjbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            ujb ujbVar = this.s;
            if (z) {
                ujbVar.reset();
            }
            kjb s = ujbVar.s(0, limit, array);
            long j = qjbVar.e;
            long j2 = qjbVar.r;
            rjbVar.timeUs = j;
            rjbVar.a = s;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            rjbVar.b = j;
            rjbVar.shouldBeSkipped = false;
            return null;
        } catch (mjb e) {
            return e;
        }
    }

    @Override // ljb
    public final void b(long j) {
    }
}
