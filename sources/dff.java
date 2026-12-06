// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class dff {
    public static acf a;

    public static synchronized ief a(ndf ndfVar) {
        ief iefVar;
        synchronized (dff.class) {
            acf acfVar = a;
            if (acfVar == null) {
                acfVar = new acf((byte) 1);
                a = acfVar;
            }
            iefVar = (ief) acfVar.c(ndfVar);
        }
        return iefVar;
    }

    public abstract void b(Exception exc);
}
