// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te2 b;
    public final /* synthetic */ ef[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ he2(te2 te2Var, ef[] efVarArr, int i, byte b) {
        this.a = b;
        this.b = te2Var;
        this.c = efVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ef[] efVarArr = this.c;
        final te2 te2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    final byte b3 = 1;
                    efVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ie2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            te2 te2Var2 = te2Var;
                            switch (b4) {
                                case 0:
                                    te2Var2.j0(i2);
                                    break;
                                default:
                                    te2Var2.h0(i2);
                                    break;
                            }
                        }
                    });
                    te2Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
            default:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ie2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            te2 te2Var2 = te2Var;
                            switch (b4) {
                                case 0:
                                    te2Var2.j0(i2);
                                    break;
                                default:
                                    te2Var2.h0(i2);
                                    break;
                            }
                        }
                    });
                    te2Var.showDialog(efVarArr[0]);
                    break;
                }
                break;
        }
    }
}
