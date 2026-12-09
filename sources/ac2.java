// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc2 b;
    public final /* synthetic */ de[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ ac2(mc2 mc2Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = mc2Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final mc2 mc2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    final byte b3 = 1;
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: bc2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            mc2 mc2Var2 = mc2Var;
                            switch (b4) {
                                case 0:
                                    mc2Var2.c0(i2);
                                    break;
                                default:
                                    mc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    mc2Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
            default:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: bc2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            mc2 mc2Var2 = mc2Var;
                            switch (b4) {
                                case 0:
                                    mc2Var2.c0(i2);
                                    break;
                                default:
                                    mc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    mc2Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
        }
    }
}
