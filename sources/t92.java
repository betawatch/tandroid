// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba2 b;
    public final /* synthetic */ bf[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ t92(ba2 ba2Var, bf[] bfVarArr, int i, byte b) {
        this.a = b;
        this.b = ba2Var;
        this.c = bfVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        bf[] bfVarArr = this.c;
        final ba2 ba2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    final byte b3 = 1;
                    bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: u92
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            ba2 ba2Var2 = ba2Var;
                            switch (b4) {
                                case 0:
                                    ba2Var2.i0(i2);
                                    break;
                                default:
                                    ba2Var2.g0(i2);
                                    break;
                            }
                        }
                    });
                    ba2Var.showDialog(bfVarArr[0]);
                    break;
                }
                break;
            default:
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    bfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: u92
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            ba2 ba2Var2 = ba2Var;
                            switch (b4) {
                                case 0:
                                    ba2Var2.i0(i2);
                                    break;
                                default:
                                    ba2Var2.g0(i2);
                                    break;
                            }
                        }
                    });
                    ba2Var.showDialog(bfVarArr[0]);
                    break;
                }
                break;
        }
    }
}
