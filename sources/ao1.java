// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ pd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ ao1(bw1 bw1Var, pd[] pdVarArr, int i, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = pdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        pd[] pdVarArr = this.c;
        final bw1 bw1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                pd pdVar = pdVarArr[0];
                if (pdVar != null) {
                    pdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: yo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b3 = b2;
                            int i2 = i;
                            bw1 bw1Var2 = bw1Var;
                            switch (b3) {
                                case 0:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    bw1Var.showDialog(pdVarArr[0]);
                    break;
                }
                break;
            case 1:
                pd pdVar2 = pdVarArr[0];
                if (pdVar2 != null) {
                    final byte b3 = 1;
                    pdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: yo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b32 = b3;
                            int i2 = i;
                            bw1 bw1Var2 = bw1Var;
                            switch (b32) {
                                case 0:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    bw1Var.showDialog(pdVarArr[0]);
                    break;
                }
                break;
            default:
                pd pdVar3 = pdVarArr[0];
                if (pdVar3 != null) {
                    final byte b4 = 2;
                    pdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: yo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b32 = b4;
                            int i2 = i;
                            bw1 bw1Var2 = bw1Var;
                            switch (b32) {
                                case 0:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    bw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    bw1Var.showDialog(pdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
