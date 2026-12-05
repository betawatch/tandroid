// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc2 b;
    public final /* synthetic */ qd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ qb2(cc2 cc2Var, qd[] qdVarArr, int i, byte b) {
        this.a = b;
        this.b = cc2Var;
        this.c = qdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        qd[] qdVarArr = this.c;
        final cc2 cc2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    final byte b3 = 1;
                    qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: rb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            cc2 cc2Var2 = cc2Var;
                            switch (b4) {
                                case 0:
                                    cc2Var2.c0(i2);
                                    break;
                                default:
                                    cc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    cc2Var.showDialog(qdVarArr[0]);
                    break;
                }
                break;
            default:
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    qdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: rb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            cc2 cc2Var2 = cc2Var;
                            switch (b4) {
                                case 0:
                                    cc2Var2.c0(i2);
                                    break;
                                default:
                                    cc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    cc2Var.showDialog(qdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
