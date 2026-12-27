// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kk3 extends c5b implements kyb {
    public final String r;
    public final uyb s;

    public kk3(String str, uyb uybVar) {
        super(new pyb[2], new qyb[2]);
        this.r = str;
        q(1024);
        this.s = uybVar;
    }

    @Override // c5b
    public final te3 f() {
        return new pyb();
    }

    @Override // c5b
    public final ve3 g() {
        return new h5b(this);
    }

    @Override // oe3
    public final String getName() {
        return this.r;
    }

    @Override // c5b
    public final re3 h(Throwable th) {
        return new lyb("Unexpected decode error", th);
    }

    @Override // c5b
    public final re3 i(te3 te3Var, ve3 ve3Var, boolean z) {
        pyb pybVar = (pyb) te3Var;
        qyb qybVar = (qyb) ve3Var;
        try {
            ByteBuffer byteBuffer = pybVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            uyb uybVar = this.s;
            if (z) {
                uybVar.reset();
            }
            jyb p = uybVar.p(0, limit, array);
            long j = pybVar.e;
            long j2 = pybVar.r;
            qybVar.timeUs = j;
            qybVar.a = p;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            qybVar.b = j;
            qybVar.shouldBeSkipped = false;
            return null;
        } catch (lyb e) {
            return e;
        }
    }

    @Override // kyb
    public final void b(long j) {
    }
}
