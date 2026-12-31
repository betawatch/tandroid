// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class nng implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jog b;

    public /* synthetic */ nng(jog jogVar, byte b) {
        this.a = b;
        this.b = jogVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jog jogVar = this.b;
        switch (b) {
            case 0:
                mqg mqgVar = jogVar.e;
                zz6 zz6Var = (zz6) mqgVar.b;
                if (zz6Var == null) {
                    zz6Var = zz6.d((Context) mqgVar.a);
                    mqgVar.b = zz6Var;
                }
                zz6Var.h(jogVar);
                break;
            default:
                jogVar.n();
                break;
        }
    }
}
