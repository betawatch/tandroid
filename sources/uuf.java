// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class uuf {
    public static ref a;

    public static synchronized muf a(auf aufVar) {
        muf mufVar;
        synchronized (uuf.class) {
            ref refVar = a;
            if (refVar == null) {
                refVar = new ref((byte) 4);
                a = refVar;
            }
            mufVar = (muf) refVar.c(aufVar);
        }
        return mufVar;
    }

    public static synchronized muf b() {
        muf a2;
        synchronized (uuf.class) {
            a2 = a(new auf());
        }
        return a2;
    }
}
