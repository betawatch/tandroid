// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ de[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ ko1(kw1 kw1Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final kw1 kw1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    final byte b3 = 1;
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: to1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            kw1 kw1Var2 = kw1Var;
                            switch (b4) {
                                case 0:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    kw1Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
            case 1:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: to1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            kw1 kw1Var2 = kw1Var;
                            switch (b4) {
                                case 0:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    kw1Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
            default:
                de deVar3 = deVarArr[0];
                if (deVar3 != null) {
                    final byte b4 = 2;
                    deVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: to1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            kw1 kw1Var2 = kw1Var;
                            switch (b42) {
                                case 0:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    kw1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    kw1Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
        }
    }
}
