// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm3 b;

    public /* synthetic */ um3(xm3 xm3Var, byte b) {
        this.a = b;
        this.b = xm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm3 xm3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(xm3Var);
                break;
            default:
                DictationAsr.J(xm3Var);
                break;
        }
    }
}
