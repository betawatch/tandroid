// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo3 b;

    public /* synthetic */ qo3(uo3 uo3Var, byte b) {
        this.a = b;
        this.b = uo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uo3 uo3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.Q(uo3Var);
                break;
            default:
                DictationAsr.Q(uo3Var);
                break;
        }
    }
}
