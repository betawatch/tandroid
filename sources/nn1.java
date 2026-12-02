// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ hd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ nn1(ov1 ov1Var, hd[] hdVarArr, int i, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = hdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        hd[] hdVarArr = this.c;
        final ov1 ov1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: lo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b3 = b2;
                            int i2 = i;
                            ov1 ov1Var2 = ov1Var;
                            switch (b3) {
                                case 0:
                                    ov1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    ov1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    ov1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    ov1Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
            case 1:
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    final byte b3 = 1;
                    hdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: lo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b32 = b3;
                            int i2 = i;
                            ov1 ov1Var2 = ov1Var;
                            switch (b32) {
                                case 0:
                                    ov1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    ov1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    ov1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    ov1Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
            default:
                hd hdVar3 = hdVarArr[0];
                if (hdVar3 != null) {
                    final byte b4 = 2;
                    hdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: lo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b32 = b4;
                            int i2 = i;
                            ov1 ov1Var2 = ov1Var;
                            switch (b32) {
                                case 0:
                                    ov1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    ov1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    ov1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    ov1Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
