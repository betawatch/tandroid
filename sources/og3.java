// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class og3 extends kua implements wmb {
    public final String r;
    public final fnb s;

    public og3(String str, fnb fnbVar) {
        super(new bnb[2], new cnb[2]);
        this.r = str;
        q(1024);
        this.s = fnbVar;
    }

    @Override // kua
    public final bc3 f() {
        return new bnb();
    }

    @Override // kua
    public final dc3 g() {
        return new pua(this);
    }

    @Override // wb3
    public final String getName() {
        return this.r;
    }

    @Override // kua
    public final zb3 h(Throwable th) {
        return new xmb("Unexpected decode error", th);
    }

    @Override // kua
    public final zb3 i(bc3 bc3Var, dc3 dc3Var, boolean z) {
        bnb bnbVar = (bnb) bc3Var;
        cnb cnbVar = (cnb) dc3Var;
        try {
            ByteBuffer byteBuffer = bnbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            fnb fnbVar = this.s;
            if (z) {
                fnbVar.reset();
            }
            vmb h = fnbVar.h(0, limit, array);
            long j = bnbVar.e;
            long j2 = bnbVar.r;
            cnbVar.timeUs = j;
            cnbVar.a = h;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            cnbVar.b = j;
            cnbVar.shouldBeSkipped = false;
            return null;
        } catch (xmb e) {
            return e;
        }
    }

    @Override // wmb
    public final void b(long j) {
    }
}
