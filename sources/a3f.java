// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class a3f {
    public static s1b a;

    public static final void a() {
        try {
            s1b s1bVar = a;
            if (s1bVar == null) {
                s1bVar = (s1b) ((wa3) ((fs4) fr4.c().b(fs4.class))).o.get();
                s1bVar.getClass();
                a = s1bVar;
            }
            if (s1bVar == null) {
                n46.e("sharedSessionRepository");
                throw null;
            }
            if (s1bVar.i) {
                if (s1bVar != null) {
                    s1bVar.a();
                } else {
                    n46.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
