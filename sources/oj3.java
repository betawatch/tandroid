// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oj3 extends n3b implements pwb {
    public final String r;
    public final ywb s;

    public oj3(String str, ywb ywbVar) {
        super(new uwb[2], new vwb[2]);
        this.r = str;
        q(1024);
        this.s = ywbVar;
    }

    @Override // n3b
    public final xd3 f() {
        return new uwb();
    }

    @Override // n3b
    public final zd3 g() {
        return new s3b(this);
    }

    @Override // sd3
    public final String getName() {
        return this.r;
    }

    @Override // n3b
    public final vd3 h(Throwable th) {
        return new qwb("Unexpected decode error", th);
    }

    @Override // n3b
    public final vd3 i(xd3 xd3Var, zd3 zd3Var, boolean z) {
        uwb uwbVar = (uwb) xd3Var;
        vwb vwbVar = (vwb) zd3Var;
        try {
            ByteBuffer byteBuffer = uwbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            ywb ywbVar = this.s;
            if (z) {
                ywbVar.reset();
            }
            owb k = ywbVar.k(0, limit, array);
            long j = uwbVar.e;
            long j2 = uwbVar.r;
            vwbVar.timeUs = j;
            vwbVar.a = k;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            vwbVar.b = j;
            vwbVar.shouldBeSkipped = false;
            return null;
        } catch (qwb e) {
            return e;
        }
    }

    @Override // pwb
    public final void b(long j) {
    }
}
