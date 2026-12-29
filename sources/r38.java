// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class r38 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ex7 b;
    public final /* synthetic */ ax7[] c;

    public /* synthetic */ r38(ex7 ex7Var, ax7[] ax7VarArr) {
        this.b = ex7Var;
        this.c = ax7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax7[] ax7VarArr = this.c;
        ex7 ex7Var = this.b;
        switch (b) {
            case 0:
                ax7 ax7Var = ax7VarArr[0];
                if (ax7Var != null) {
                    ex7Var.n(ax7Var, 1);
                    ax7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(ex7Var, ax7VarArr);
                break;
        }
    }

    public /* synthetic */ r38(ax7[] ax7VarArr, ex7 ex7Var) {
        this.c = ax7VarArr;
        this.b = ex7Var;
    }
}
