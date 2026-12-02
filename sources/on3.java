// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sn3 b;

    public /* synthetic */ on3(sn3 sn3Var, byte b) {
        this.a = b;
        this.b = sn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sn3 sn3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(sn3Var);
                break;
            default:
                DictationAsr.J(sn3Var);
                break;
        }
    }
}
