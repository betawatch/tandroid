// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class nsf {
    public static lcf a;

    public static synchronized fsf a(trf trfVar) {
        fsf fsfVar;
        synchronized (nsf.class) {
            lcf lcfVar = a;
            if (lcfVar == null) {
                lcfVar = new lcf((byte) 4);
                a = lcfVar;
            }
            fsfVar = (fsf) lcfVar.c(trfVar);
        }
        return fsfVar;
    }

    public static synchronized fsf b() {
        fsf a2;
        synchronized (nsf.class) {
            a2 = a(new trf());
        }
        return a2;
    }
}
