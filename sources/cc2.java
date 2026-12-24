// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc2 b;
    public final /* synthetic */ de[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ cc2(oc2 oc2Var, de[] deVarArr, int i, byte b) {
        this.a = b;
        this.b = oc2Var;
        this.c = deVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        de[] deVarArr = this.c;
        final oc2 oc2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                de deVar = deVarArr[0];
                if (deVar != null) {
                    final byte b3 = 1;
                    deVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: dc2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            oc2 oc2Var2 = oc2Var;
                            switch (b4) {
                                case 0:
                                    oc2Var2.c0(i2);
                                    break;
                                default:
                                    oc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    oc2Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
            default:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: dc2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            oc2 oc2Var2 = oc2Var;
                            switch (b4) {
                                case 0:
                                    oc2Var2.c0(i2);
                                    break;
                                default:
                                    oc2Var2.a0(i2);
                                    break;
                            }
                        }
                    });
                    oc2Var.showDialog(deVarArr[0]);
                    break;
                }
                break;
        }
    }
}
