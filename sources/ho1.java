// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ ce[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ ho1(hw1 hw1Var, ce[] ceVarArr, int i, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = ceVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ce[] ceVarArr = this.c;
        final hw1 hw1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ce ceVar = ceVarArr[0];
                if (ceVar != null) {
                    final byte b3 = 1;
                    ceVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: qo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            hw1 hw1Var2 = hw1Var;
                            switch (b4) {
                                case 0:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    hw1Var.showDialog(ceVarArr[0]);
                    break;
                }
                break;
            case 1:
                ce ceVar2 = ceVarArr[0];
                if (ceVar2 != null) {
                    ceVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: qo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            hw1 hw1Var2 = hw1Var;
                            switch (b4) {
                                case 0:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    hw1Var.showDialog(ceVarArr[0]);
                    break;
                }
                break;
            default:
                ce ceVar3 = ceVarArr[0];
                if (ceVar3 != null) {
                    final byte b4 = 2;
                    ceVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: qo1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            hw1 hw1Var2 = hw1Var;
                            switch (b42) {
                                case 0:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    hw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    hw1Var.showDialog(ceVarArr[0]);
                    break;
                }
                break;
        }
    }
}
