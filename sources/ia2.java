// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua2 b;
    public final /* synthetic */ hd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ ia2(ua2 ua2Var, hd[] hdVarArr, int i, byte b) {
        this.a = b;
        this.b = ua2Var;
        this.c = hdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        hd[] hdVarArr = this.c;
        final ua2 ua2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    final byte b3 = 1;
                    hdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ja2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            ua2 ua2Var2 = ua2Var;
                            switch (b4) {
                                case 0:
                                    ua2Var2.a0(i2);
                                    break;
                                default:
                                    ua2Var2.Y(i2);
                                    break;
                            }
                        }
                    });
                    ua2Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
            default:
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    hdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ja2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            ua2 ua2Var2 = ua2Var;
                            switch (b4) {
                                case 0:
                                    ua2Var2.a0(i2);
                                    break;
                                default:
                                    ua2Var2.Y(i2);
                                    break;
                            }
                        }
                    });
                    ua2Var.showDialog(hdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
