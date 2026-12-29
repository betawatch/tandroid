// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class np3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl2 b;

    public /* synthetic */ np3(cl2 cl2Var, byte b) {
        this.a = b;
        this.b = cl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cl2 cl2Var = this.b;
        switch (b) {
            case 0:
                yp3[] yp3VarArr = DictationAsr.a;
                yp3 yp3Var = (yp3) cl2Var.b;
                if (DictationAsr.o(yp3Var) != 0) {
                    DictationAsr.s0(yp3Var);
                    break;
                }
                break;
            default:
                DictationAsr.O0((yp3) cl2Var.b, false, new qf6());
                break;
        }
    }
}
