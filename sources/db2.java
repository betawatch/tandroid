// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb2 b;
    public final /* synthetic */ hd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ db2(pb2 pb2Var, hd[] hdVarArr, int i, byte b) {
        this.a = b;
        this.b = pb2Var;
        this.c = hdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        hd[] hdVarArr = this.c;
        final pb2 pb2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    final byte b3 = 1;
                    hdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: eb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            pb2 pb2Var2 = pb2Var;
                            switch (b4) {
                                case 0:
                                    pb2Var2.c0(i2);
                                    break;
                                default:
                                    pb2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    pb2Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
            default:
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    hdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: eb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            pb2 pb2Var2 = pb2Var;
                            switch (b4) {
                                case 0:
                                    pb2Var2.c0(i2);
                                    break;
                                default:
                                    pb2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    pb2Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
