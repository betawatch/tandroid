// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class on1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ bf[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ on1(wu1 wu1Var, bf[] bfVarArr, int i, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = bfVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        bf[] bfVarArr = this.c;
        final wu1 wu1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    final byte b3 = 1;
                    bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ao1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            wu1 wu1Var2 = wu1Var;
                            switch (b4) {
                                case 0:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    wu1Var.showDialog(bfVarArr[0]);
                    break;
                }
                break;
            case 1:
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    bfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ao1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            wu1 wu1Var2 = wu1Var;
                            switch (b4) {
                                case 0:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    wu1Var.showDialog(bfVarArr[0]);
                    break;
                }
                break;
            default:
                bf bfVar3 = bfVarArr[0];
                if (bfVar3 != null) {
                    final byte b4 = 2;
                    bfVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ao1
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b42 = b4;
                            int i2 = i;
                            wu1 wu1Var2 = wu1Var;
                            switch (b42) {
                                case 0:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                case 1:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                                default:
                                    wu1Var2.getConnectionsManager().cancelRequest(i2, true);
                                    break;
                            }
                        }
                    });
                    wu1Var.showDialog(bfVarArr[0]);
                    break;
                }
                break;
        }
    }
}
