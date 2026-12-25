// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class c5g {
    public static bqf a;

    public static synchronized k4g a(n3g n3gVar) {
        k4g k4gVar;
        synchronized (c5g.class) {
            bqf bqfVar = a;
            if (bqfVar == null) {
                bqfVar = new bqf((byte) 3);
                a = bqfVar;
            }
            k4gVar = (k4g) bqfVar.c(n3gVar);
        }
        return k4gVar;
    }
}
