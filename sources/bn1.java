// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ id[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ bn1(cv1 cv1Var, id[] idVarArr, int i, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = idVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        id[] idVarArr = this.c;
        final cv1 cv1Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                id idVar = idVarArr[0];
                if (idVar != null) {
                    idVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zn1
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
                    cv1Var.showDialog(idVarArr[0]);
                    break;
                }
                break;
            case 1:
                id idVar2 = idVarArr[0];
                if (idVar2 != null) {
                    final byte b3 = 1;
                    idVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zn1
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
                    cv1Var.showDialog(idVarArr[0]);
                    break;
                }
                break;
            default:
                id idVar3 = idVarArr[0];
                if (idVar3 != null) {
                    final byte b4 = 2;
                    idVar3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zn1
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
                    cv1Var.showDialog(idVarArr[0]);
                    break;
                }
                break;
        }
    }
}
