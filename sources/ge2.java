// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ se2 b;
    public final /* synthetic */ ef[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ ge2(se2 se2Var, ef[] efVarArr, int i, byte b) {
        this.a = b;
        this.b = se2Var;
        this.c = efVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ef[] efVarArr = this.c;
        final se2 se2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    final byte b3 = 1;
                    efVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: he2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            se2 se2Var2 = se2Var;
                            switch (b4) {
                                case 0:
                                    se2Var2.j0(i2);
                                    break;
                                default:
                                    se2Var2.h0(i2);
                                    break;
                            }
                        }
                    });
                    se2Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
            default:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: he2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            se2 se2Var2 = se2Var;
                            switch (b4) {
                                case 0:
                                    se2Var2.j0(i2);
                                    break;
                                default:
                                    se2Var2.h0(i2);
                                    break;
                            }
                        }
                    });
                    se2Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
        }
    }
}
