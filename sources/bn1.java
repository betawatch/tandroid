// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ hd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ bn1(cv1 cv1Var, hd[] hdVarArr, int i, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = hdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        hd[] hdVarArr = this.c;
        final cv1 cv1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zn1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b3 = b2;
                            int i2 = i;
                            cv1 cv1Var2 = cv1Var;
                            switch (b3) {
                                case 0:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    cv1Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
            case 1:
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    final byte b3 = 1;
                    hdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zn1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b32 = b3;
                            int i2 = i;
                            cv1 cv1Var2 = cv1Var;
                            switch (b32) {
                                case 0:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    cv1Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
            default:
                hd hdVar3 = hdVarArr[0];
                if (hdVar3 != null) {
                    final byte b4 = 2;
                    hdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zn1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b32 = b4;
                            int i2 = i;
                            cv1 cv1Var2 = cv1Var;
                            switch (b32) {
                                case 0:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    cv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    cv1Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
