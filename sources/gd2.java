// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd2 b;
    public final /* synthetic */ ee[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ gd2(sd2 sd2Var, ee[] eeVarArr, int i, byte b) {
        this.a = b;
        this.b = sd2Var;
        this.c = eeVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        ee[] eeVarArr = this.c;
        final sd2 sd2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                ee eeVar = eeVarArr[0];
                if (eeVar != null) {
                    final byte b3 = 1;
                    eeVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: hd2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            sd2 sd2Var2 = sd2Var;
                            switch (b4) {
                                case 0:
                                    sd2Var2.j0(i2);
                                    break;
                                default:
                                    sd2Var2.h0(i2);
                                    break;
                            }
                        }
                    });
                    sd2Var.showDialog(eeVarArr[0]);
                    break;
                }
                break;
            default:
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    eeVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: hd2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            sd2 sd2Var2 = sd2Var;
                            switch (b4) {
                                case 0:
                                    sd2Var2.j0(i2);
                                    break;
                                default:
                                    sd2Var2.h0(i2);
                                    break;
                            }
                        }
                    });
                    sd2Var.showDialog(eeVarArr[0]);
                    break;
                }
                break;
        }
    }
}
