// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ ee[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ bp1(zw1 zw1Var, ee[] eeVarArr, int i, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = eeVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ee[] eeVarArr = this.c;
        final zw1 zw1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    final byte b3 = 1;
                    eeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: kp1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            zw1 zw1Var2 = zw1Var;
                            switch (b4) {
                                case 0:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    zw1Var.showDialog(eeVarArr[0]);
                    break;
                }
                break;
            case 1:
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    eeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: kp1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            zw1 zw1Var2 = zw1Var;
                            switch (b4) {
                                case 0:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    zw1Var.showDialog(eeVarArr[0]);
                    break;
                }
                break;
            default:
                ee eeVar3 = eeVarArr[0];
                if (eeVar3 != null) {
                    final byte b4 = 2;
                    eeVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: kp1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            zw1 zw1Var2 = zw1Var;
                            switch (b42) {
                                case 0:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    zw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    zw1Var.showDialog(eeVarArr[0]);
                    break;
                }
                break;
        }
    }
}
