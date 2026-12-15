// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ de[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ go1(gw1 gw1Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final gw1 gw1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    final byte b3 = 1;
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: po1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            gw1 gw1Var2 = gw1Var;
                            switch (b4) {
                                case 0:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    gw1Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
            case 1:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: po1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            gw1 gw1Var2 = gw1Var;
                            switch (b4) {
                                case 0:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    gw1Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
            default:
                de deVar3 = deVarArr[0];
                if (deVar3 != null) {
                    final byte b4 = 2;
                    deVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: po1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            gw1 gw1Var2 = gw1Var;
                            switch (b42) {
                                case 0:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    gw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    gw1Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
        }
    }
}
