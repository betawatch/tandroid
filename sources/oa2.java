// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa2 b;
    public final /* synthetic */ bf[] c;
    public final /* synthetic */ int d;

    public /* synthetic */ oa2(wa2 wa2Var, bf[] bfVarArr, int i, byte b) {
        this.a = b;
        this.b = wa2Var;
        this.c = bfVarArr;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final int i = this.d;
        bf[] bfVarArr = this.c;
        final wa2 wa2Var = this.b;
        final byte b2 = 0;
        switch (b) {
            case 0:
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    final byte b3 = 1;
                    bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: pa2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b3;
                            int i2 = i;
                            wa2 wa2Var2 = wa2Var;
                            switch (b4) {
                                case 0:
                                    wa2Var2.j0(i2);
                                    break;
                                default:
                                    wa2Var2.f0(i2);
                                    break;
                            }
                        }
                    });
                    wa2Var.showDialog(bfVarArr[0]);
                    break;
                }
                break;
            default:
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    bfVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: pa2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            byte b4 = b2;
                            int i2 = i;
                            wa2 wa2Var2 = wa2Var;
                            switch (b4) {
                                case 0:
                                    wa2Var2.j0(i2);
                                    break;
                                default:
                                    wa2Var2.f0(i2);
                                    break;
                            }
                        }
                    });
                    wa2Var.showDialog(bfVarArr[0]);
                    break;
                }
                break;
        }
    }
}
