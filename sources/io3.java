// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo3 b;

    public /* synthetic */ io3(mo3 mo3Var, byte b) {
        this.a = b;
        this.b = mo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo3 mo3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.N(mo3Var);
                break;
            default:
                DictationAsr.N(mo3Var);
                break;
        }
    }
}
