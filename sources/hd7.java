// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hd7 {
    public final uk a;
    public final long b;

    public hd7(uk ukVar, long j) {
        this.a = ukVar;
        this.b = j;
    }

    public static hd7 a() {
        return new hd7(uk.h(0L, vk.a), 0L);
    }

    public static hd7 b(gsc gscVar) {
        return gscVar == null ? a() : new hd7(uk.m(gscVar.price), gscVar.schedule_date);
    }

    public final gsc c() {
        gsc gscVar = new gsc();
        uk ukVar = this.a;
        if (ukVar != null && !ukVar.l()) {
            gscVar.price = ukVar.q();
        }
        long j = this.b;
        if (j > 0) {
            gscVar.schedule_date = (int) j;
            gscVar.flags |= 1;
        }
        return gscVar;
    }
}
