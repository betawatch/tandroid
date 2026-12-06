// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so3 b;

    public /* synthetic */ oo3(so3 so3Var, byte b) {
        this.a = b;
        this.b = so3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        so3 so3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.Q(so3Var);
                break;
            default:
                DictationAsr.Q(so3Var);
                break;
        }
    }
}
