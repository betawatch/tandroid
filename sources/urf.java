// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class urf {
    public static tcf a;

    public static synchronized crf a(fqf fqfVar) {
        crf crfVar;
        synchronized (urf.class) {
            tcf tcfVar = a;
            if (tcfVar == null) {
                tcfVar = new tcf((byte) 3);
                a = tcfVar;
            }
            crfVar = (crf) tcfVar.c(fqfVar);
        }
        return crfVar;
    }
}
