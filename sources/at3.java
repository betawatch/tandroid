// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft3 b;

    public /* synthetic */ at3(ft3 ft3Var, byte b) {
        this.a = b;
        this.b = ft3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ft3 ft3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(ft3Var);
                break;
            default:
                DictationAsr.e0(ft3Var);
                break;
        }
    }
}
