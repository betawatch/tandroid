// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dg3 extends ata implements slb {
    public final String r;
    public final bmb s;

    public dg3(String str, bmb bmbVar) {
        super(new xlb[2], new ylb[2]);
        this.r = str;
        q(1024);
        this.s = bmbVar;
    }

    @Override // ata
    public final rb3 f() {
        return new xlb();
    }

    @Override // ata
    public final tb3 g() {
        return new fta(this);
    }

    @Override // mb3
    public final String getName() {
        return this.r;
    }

    @Override // ata
    public final pb3 h(Throwable th) {
        return new tlb("Unexpected decode error", th);
    }

    @Override // ata
    public final pb3 i(rb3 rb3Var, tb3 tb3Var, boolean z) {
        xlb xlbVar = (xlb) rb3Var;
        ylb ylbVar = (ylb) tb3Var;
        try {
            ByteBuffer byteBuffer = xlbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            bmb bmbVar = this.s;
            if (z) {
                bmbVar.reset();
            }
            rlb l = bmbVar.l(0, limit, array);
            long j = xlbVar.e;
            long j2 = xlbVar.r;
            ylbVar.timeUs = j;
            ylbVar.a = l;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            ylbVar.b = j;
            ylbVar.shouldBeSkipped = false;
            return null;
        } catch (tlb e) {
            return e;
        }
    }

    @Override // slb
    public final void b(long j) {
    }
}
