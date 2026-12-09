// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class und implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qod b;

    public /* synthetic */ und(qod qodVar, byte b) {
        this.a = b;
        this.b = qodVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qod qodVar = this.b;
        switch (b) {
            case 0:
                yxa yxaVar = qodVar.e;
                d27 d27Var = (d27) yxaVar.c;
                if (d27Var == null) {
                    d27Var = d27.d((Context) yxaVar.b);
                    yxaVar.c = d27Var;
                }
                d27Var.h(qodVar);
                break;
            default:
                qodVar.n();
                break;
        }
    }
}
