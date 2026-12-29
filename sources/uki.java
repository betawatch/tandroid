// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class uki {
    public static s4i a;

    public static synchronized mki a(aki akiVar) {
        mki mkiVar;
        synchronized (uki.class) {
            s4i s4iVar = a;
            if (s4iVar == null) {
                s4iVar = new s4i((byte) 4);
                a = s4iVar;
            }
            mkiVar = (mki) s4iVar.c(akiVar);
        }
        return mkiVar;
    }

    public static synchronized mki b() {
        mki a2;
        synchronized (uki.class) {
            a2 = a(new aki());
        }
        return a2;
    }
}
