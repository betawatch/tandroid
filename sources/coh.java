// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class coh {
    public static c9h a;

    public static synchronized knh a(nmh nmhVar) {
        knh knhVar;
        synchronized (coh.class) {
            c9h c9hVar = a;
            if (c9hVar == null) {
                c9hVar = new c9h((byte) 3);
                a = c9hVar;
            }
            knhVar = (knh) c9hVar.c(nmhVar);
        }
        return knhVar;
    }
}
