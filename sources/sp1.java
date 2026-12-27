// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ df[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ sp1(qx1 qx1Var, df[] dfVarArr, int i, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = dfVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        df[] dfVarArr = this.c;
        final qx1 qx1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    final byte b3 = 1;
                    dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: bq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            qx1 qx1Var2 = qx1Var;
                            switch (b4) {
                                case 0:
                                    qx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    qx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    qx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    qx1Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
            case 1:
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: bq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            qx1 qx1Var2 = qx1Var;
                            switch (b4) {
                                case 0:
                                    qx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    qx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    qx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    qx1Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
            default:
                df dfVar3 = dfVarArr[0];
                if (dfVar3 != null) {
                    final byte b4 = 2;
                    dfVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: bq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            qx1 qx1Var2 = qx1Var;
                            switch (b42) {
                                case 0:
                                    qx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    qx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    qx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    qx1Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
        }
    }
}
