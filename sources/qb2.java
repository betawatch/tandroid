// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc2 b;
    public final /* synthetic */ pd[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ qb2(cc2 cc2Var, pd[] pdVarArr, int i, byte b) {
        this.a = b;
        this.b = cc2Var;
        this.c = pdVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        pd[] pdVarArr = this.c;
        final cc2 cc2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                pd pdVar = pdVarArr[0];
                if (pdVar != null) {
                    final byte b3 = 1;
                    pdVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: rb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            cc2 cc2Var2 = cc2Var;
                            switch (b4) {
                                case 0:
                                    cc2Var2.c0(i2);
                                    break;
                                default:
                                    cc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    cc2Var.showDialog(pdVarArr[0]);
                    break;
                }
                break;
            default:
                pd pdVar2 = pdVarArr[0];
                if (pdVar2 != null) {
                    pdVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: rb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            cc2 cc2Var2 = cc2Var;
                            switch (b4) {
                                case 0:
                                    cc2Var2.c0(i2);
                                    break;
                                default:
                                    cc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    cc2Var.showDialog(pdVarArr[0]);
                    break;
                }
                break;
        }
    }
}
