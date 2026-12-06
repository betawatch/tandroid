// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class brf {
    public static acf a;

    public static synchronized jqf a(mpf mpfVar) {
        jqf jqfVar;
        synchronized (brf.class) {
            acf acfVar = a;
            if (acfVar == null) {
                acfVar = new acf((byte) 3);
                a = acfVar;
            }
            jqfVar = (jqf) acfVar.c(mpfVar);
        }
        return jqfVar;
    }
}
