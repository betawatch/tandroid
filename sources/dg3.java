// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class dg3 extends ora implements fkb {
    public final String r;
    public final okb s;

    public dg3(String str, okb okbVar) {
        super(new kkb[2], new lkb[2]);
        this.r = str;
        q(1024);
        this.s = okbVar;
    }

    @Override // ora
    public final rb3 f() {
        return new kkb();
    }

    @Override // ora
    public final tb3 g() {
        return new tra(this);
    }

    @Override // mb3
    public final String getName() {
        return this.r;
    }

    @Override // ora
    public final pb3 h(Throwable th) {
        return new gkb("Unexpected decode error", th);
    }

    @Override // ora
    public final pb3 i(rb3 rb3Var, tb3 tb3Var, boolean z) {
        kkb kkbVar = (kkb) rb3Var;
        lkb lkbVar = (lkb) tb3Var;
        try {
            ByteBuffer byteBuffer = kkbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            okb okbVar = this.s;
            if (z) {
                okbVar.reset();
            }
            ekb s = okbVar.s(0, limit, array);
            long j = kkbVar.e;
            long j2 = kkbVar.r;
            lkbVar.timeUs = j;
            lkbVar.a = s;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            lkbVar.b = j;
            lkbVar.shouldBeSkipped = false;
            return null;
        } catch (gkb e) {
            return e;
        }
    }

    @Override // fkb
    public final void b(long j) {
    }
}
