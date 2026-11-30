// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ va2 b;
    public final /* synthetic */ id[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ ja2(va2 va2Var, id[] idVarArr, int i, byte b) {
        this.a = b;
        this.b = va2Var;
        this.c = idVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        id[] idVarArr = this.c;
        final va2 va2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                id idVar = idVarArr[0];
                if (idVar != null) {
                    final byte b3 = 1;
                    idVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ka2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            va2 va2Var2 = va2Var;
                            switch (b4) {
                                case 0:
                                    va2Var2.b0(i2);
                                    break;
                                default:
                                    va2Var2.Z(i2);
                                    break;
                            }
                        }
                    });
                    va2Var.showDialog(idVarArr[0]);
                    break;
                }
                break;
            default:
                id idVar2 = idVarArr[0];
                if (idVar2 != null) {
                    idVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ka2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            va2 va2Var2 = va2Var;
                            switch (b4) {
                                case 0:
                                    va2Var2.b0(i2);
                                    break;
                                default:
                                    va2Var2.Z(i2);
                                    break;
                            }
                        }
                    });
                    va2Var.showDialog(idVarArr[0]);
                    break;
                }
                break;
        }
    }
}
