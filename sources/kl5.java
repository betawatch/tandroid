// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll5 b;

    public /* synthetic */ kl5(ll5 ll5Var, byte b) {
        this.a = b;
        this.b = ll5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ll5 ll5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ll5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                cn.h3(new kl5(ll5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = ll5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                ll5Var.b();
                break;
        }
    }
}
