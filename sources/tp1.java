// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ df[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ tp1(rx1 rx1Var, df[] dfVarArr, int i, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = dfVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        df[] dfVarArr = this.c;
        final rx1 rx1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                df dfVar = dfVarArr[0];
                if (dfVar != null) {
                    final byte b3 = 1;
                    dfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: cq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            rx1 rx1Var2 = rx1Var;
                            switch (b4) {
                                case 0:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    rx1Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
            case 1:
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: cq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            rx1 rx1Var2 = rx1Var;
                            switch (b4) {
                                case 0:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    rx1Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
            default:
                df dfVar3 = dfVarArr[0];
                if (dfVar3 != null) {
                    final byte b4 = 2;
                    dfVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: cq1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            rx1 rx1Var2 = rx1Var;
                            switch (b42) {
                                case 0:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    rx1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    rx1Var.showDialog(dfVarArr[0]);
                    break;
                }
                break;
        }
    }
}
