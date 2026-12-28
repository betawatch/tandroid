// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ ze[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ io1(yv1 yv1Var, ze[] zeVarArr, int i, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = zeVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ze[] zeVarArr = this.c;
        final yv1 yv1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    final byte b3 = 1;
                    zeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ro1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            yv1 yv1Var2 = yv1Var;
                            switch (b4) {
                                case 0:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    yv1Var.showDialog(zeVarArr[0]);
                    break;
                }
                break;
            case 1:
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ro1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            yv1 yv1Var2 = yv1Var;
                            switch (b4) {
                                case 0:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    yv1Var.showDialog(zeVarArr[0]);
                    break;
                }
                break;
            default:
                ze zeVar3 = zeVarArr[0];
                if (zeVar3 != null) {
                    final byte b4 = 2;
                    zeVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ro1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            yv1 yv1Var2 = yv1Var;
                            switch (b42) {
                                case 0:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    yv1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    yv1Var.showDialog(zeVarArr[0]);
                    break;
                }
                break;
        }
    }
}
