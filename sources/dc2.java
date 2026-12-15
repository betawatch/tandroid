// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc2 b;
    public final /* synthetic */ de[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ dc2(pc2 pc2Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = pc2Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final pc2 pc2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    final byte b3 = 1;
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ec2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            pc2 pc2Var2 = pc2Var;
                            switch (b4) {
                                case 0:
                                    pc2Var2.d0(i2);
                                    break;
                                default:
                                    pc2Var2.b0(i2);
                                    break;
                            }
                        }
                    });
                    pc2Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
            default:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ec2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            pc2 pc2Var2 = pc2Var;
                            switch (b4) {
                                case 0:
                                    pc2Var2.d0(i2);
                                    break;
                                default:
                                    pc2Var2.b0(i2);
                                    break;
                            }
                        }
                    });
                    pc2Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
        }
    }
}
