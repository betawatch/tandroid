// default package

import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ctd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qtd b;

    public /* synthetic */ ctd(qtd qtdVar, byte b) {
        this.a = b;
        this.b = qtdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qtd qtdVar = this.b;
        switch (b) {
            case 0:
                bl6 bl6Var = qtd.i;
                Log.i(bl6Var.a, bl6Var.d("transfer with type = %d has timed out", Integer.valueOf(qtdVar.e)));
                qtdVar.b(101);
                break;
            default:
                zz8 zz8Var = new zz8(qtdVar, (byte) 29);
                gja gjaVar = qtdVar.f;
                j7f.h(gjaVar);
                gjaVar.a(zz8Var);
                break;
        }
    }
}
