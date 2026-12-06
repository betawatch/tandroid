// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jg3 extends nta implements amb {
    public final String r;
    public final jmb s;

    public jg3(String str, jmb jmbVar) {
        super(new fmb[2], new gmb[2]);
        this.r = str;
        q(1024);
        this.s = jmbVar;
    }

    @Override // nta
    public final wb3 f() {
        return new fmb();
    }

    @Override // nta
    public final yb3 g() {
        return new sta(this);
    }

    @Override // rb3
    public final String getName() {
        return this.r;
    }

    @Override // nta
    public final ub3 h(Throwable th) {
        return new bmb("Unexpected decode error", th);
    }

    @Override // nta
    public final ub3 i(wb3 wb3Var, yb3 yb3Var, boolean z) {
        fmb fmbVar = (fmb) wb3Var;
        gmb gmbVar = (gmb) yb3Var;
        try {
            ByteBuffer byteBuffer = fmbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            jmb jmbVar = this.s;
            if (z) {
                jmbVar.reset();
            }
            zlb o = jmbVar.o(0, limit, array);
            long j = fmbVar.e;
            long j2 = fmbVar.r;
            gmbVar.timeUs = j;
            gmbVar.a = o;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            gmbVar.b = j;
            gmbVar.shouldBeSkipped = false;
            return null;
        } catch (bmb e) {
            return e;
        }
    }

    @Override // amb
    public final void b(long j) {
    }
}
