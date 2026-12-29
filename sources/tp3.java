// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ tp3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(yp3Var);
                break;
            default:
                DictationAsr.e0(yp3Var);
                break;
        }
    }
}
