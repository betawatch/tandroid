// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ qd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ bo1(cw1 cw1Var, qd[] qdVarArr, int i, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = qdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        qd[] qdVarArr = this.c;
        final cw1 cw1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    final byte b3 = 1;
                    qdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ro1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            cw1 cw1Var2 = cw1Var;
                            switch (b4) {
                                case 0:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    cw1Var.showDialog(qdVarArr[0]);
                    break;
                }
                break;
            case 1:
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    qdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ro1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            cw1 cw1Var2 = cw1Var;
                            switch (b4) {
                                case 0:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    cw1Var.showDialog(qdVarArr[0]);
                    break;
                }
                break;
            default:
                qd qdVar3 = qdVarArr[0];
                if (qdVar3 != null) {
                    final byte b4 = 2;
                    qdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ro1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            cw1 cw1Var2 = cw1Var;
                            switch (b42) {
                                case 0:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    cw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    cw1Var.showDialog(qdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
