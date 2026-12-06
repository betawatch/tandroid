// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ wd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ fo1(gw1 gw1Var, wd[] wdVarArr, int i, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = wdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        wd[] wdVarArr = this.c;
        final gw1 gw1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    final byte b3 = 1;
                    wdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: oo1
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
                    gw1Var.showDialog(wdVarArr[0]);
                    break;
                }
                break;
            case 1:
                wd wdVar2 = wdVarArr[0];
                if (wdVar2 != null) {
                    wdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: oo1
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
                    gw1Var.showDialog(wdVarArr[0]);
                    break;
                }
                break;
            default:
                wd wdVar3 = wdVarArr[0];
                if (wdVar3 != null) {
                    final byte b4 = 2;
                    wdVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: oo1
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
                    gw1Var.showDialog(wdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
