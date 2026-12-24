// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sk3 extends j5b implements qyb {
    public final String r;
    public final azb s;

    public sk3(String str, azb azbVar) {
        super(new vyb[2], new wyb[2]);
        this.r = str;
        q(1024);
        this.s = azbVar;
    }

    @Override // j5b
    public final bf3 f() {
        return new vyb();
    }

    @Override // j5b
    public final df3 g() {
        return new o5b(this);
    }

    @Override // we3
    public final String getName() {
        return this.r;
    }

    @Override // j5b
    public final ze3 h(Throwable th) {
        return new ryb("Unexpected decode error", th);
    }

    @Override // j5b
    public final ze3 i(bf3 bf3Var, df3 df3Var, boolean z) {
        vyb vybVar = (vyb) bf3Var;
        wyb wybVar = (wyb) df3Var;
        try {
            ByteBuffer byteBuffer = vybVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            azb azbVar = this.s;
            if (z) {
                azbVar.reset();
            }
            pyb j = azbVar.j(0, limit, array);
            long j2 = vybVar.e;
            long j3 = vybVar.r;
            wybVar.timeUs = j2;
            wybVar.a = j;
            if (j3 != Long.MAX_VALUE) {
                j2 = j3;
            }
            wybVar.b = j2;
            wybVar.shouldBeSkipped = false;
            return null;
        } catch (ryb e) {
            return e;
        }
    }

    @Override // qyb
    public final void b(long j) {
    }
}
