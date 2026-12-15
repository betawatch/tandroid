// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pae implements cz7 {
    public static final pae a = new pae();
    public static final pe4 b = new pe4("logEventKey", o40.o(c4c.q(szd.class, new kyd(1))));
    public static final pe4 c = new pe4("eventCount", o40.o(c4c.q(szd.class, new kyd(2))));
    public static final pe4 d = new pe4("inferenceDurationStats", o40.o(c4c.q(szd.class, new kyd(3))));

    @Override // j64
    public final void a(Object obj, Object obj2) {
        v4e v4eVar = (v4e) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, v4eVar.a);
        dz7Var.a(c, v4eVar.b);
        dz7Var.a(d, v4eVar.c);
    }
}
