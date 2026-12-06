// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class hne {
    public static hra a;

    public static final void a() {
        try {
            hra hraVar = a;
            if (hraVar == null) {
                hraVar = (hra) ((w73) ((om4) ol4.c().b(om4.class))).o.get();
                hraVar.getClass();
                a = hraVar;
            }
            if (hraVar == null) {
                dw5.e("sharedSessionRepository");
                throw null;
            }
            if (hraVar.i) {
                if (hraVar != null) {
                    hraVar.a();
                } else {
                    dw5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
