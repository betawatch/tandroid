// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb2 b;
    public final /* synthetic */ ie[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ fb2(rb2 rb2Var, ie[] ieVarArr, int i, byte b) {
        this.a = b;
        this.b = rb2Var;
        this.c = ieVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ie[] ieVarArr = this.c;
        final rb2 rb2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    final byte b3 = 1;
                    ieVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: gb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            rb2 rb2Var2 = rb2Var;
                            switch (b4) {
                                case 0:
                                    rb2Var2.c0(i2);
                                    break;
                                default:
                                    rb2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    rb2Var.showDialog(ieVarArr[0]);
                    break;
                }
                break;
            default:
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    ieVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: gb2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            rb2 rb2Var2 = rb2Var;
                            switch (b4) {
                                case 0:
                                    rb2Var2.c0(i2);
                                    break;
                                default:
                                    rb2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    rb2Var.showDialog(ieVarArr[0]);
                    break;
                }
                break;
        }
    }
}
