// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ttf {
    public static ref a;

    public static synchronized btf a(esf esfVar) {
        btf btfVar;
        synchronized (ttf.class) {
            ref refVar = a;
            if (refVar == null) {
                refVar = new ref((byte) 3);
                a = refVar;
            }
            btfVar = (btf) refVar.c(esfVar);
        }
        return btfVar;
    }
}
