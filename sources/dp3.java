// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp3 b;

    public /* synthetic */ dp3(hp3 hp3Var, byte b) {
        this.a = b;
        this.b = hp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hp3 hp3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.R(hp3Var);
                break;
            default:
                DictationAsr.R(hp3Var);
                break;
        }
    }
}
