// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ne7 {
    public final uk a;
    public final long b;

    public ne7(uk ukVar, long j) {
        this.a = ukVar;
        this.b = j;
    }

    public static ne7 a() {
        return new ne7(uk.h(0L, vk.a), 0L);
    }

    public static ne7 b(zuc zucVar) {
        return zucVar == null ? a() : new ne7(uk.m(zucVar.price), zucVar.schedule_date);
    }

    public final zuc c() {
        zuc zucVar = new zuc();
        uk ukVar = this.a;
        if (ukVar != null && !ukVar.l()) {
            zucVar.price = ukVar.q();
        }
        long j = this.b;
        if (j > 0) {
            zucVar.schedule_date = (int) j;
            zucVar.flags |= 1;
        }
        return zucVar;
    }
}
