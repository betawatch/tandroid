// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ng3 extends eua implements smb {
    public final String r;
    public final bnb s;

    public ng3(String str, bnb bnbVar) {
        super(new xmb[2], new ymb[2]);
        this.r = str;
        q(1024);
        this.s = bnbVar;
    }

    @Override // eua
    public final zb3 f() {
        return new xmb();
    }

    @Override // eua
    public final bc3 g() {
        return new jua(this);
    }

    @Override // ub3
    public final String getName() {
        return this.r;
    }

    @Override // eua
    public final xb3 h(Throwable th) {
        return new tmb("Unexpected decode error", th);
    }

    @Override // eua
    public final xb3 i(zb3 zb3Var, bc3 bc3Var, boolean z) {
        xmb xmbVar = (xmb) zb3Var;
        ymb ymbVar = (ymb) bc3Var;
        try {
            ByteBuffer byteBuffer = xmbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            bnb bnbVar = this.s;
            if (z) {
                bnbVar.reset();
            }
            rmb i = bnbVar.i(0, limit, array);
            long j = xmbVar.e;
            long j2 = xmbVar.r;
            ymbVar.timeUs = j;
            ymbVar.a = i;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            ymbVar.b = j;
            ymbVar.shouldBeSkipped = false;
            return null;
        } catch (tmb e) {
            return e;
        }
    }

    @Override // smb
    public final void b(long j) {
    }
}
