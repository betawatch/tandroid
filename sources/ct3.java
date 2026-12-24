// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ct3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it3 b;

    public /* synthetic */ ct3(it3 it3Var, byte b) {
        this.a = b;
        this.b = it3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                it3Var.b();
                break;
            case 1:
                it3Var.e = false;
                ft3 ft3Var = it3Var.s;
                if (ft3Var != null) {
                    ft3Var.a(true);
                    it3Var.s = null;
                }
                ht3 ht3Var = it3Var.n;
                if (ht3Var != null) {
                    ht3Var.a();
                }
                it3Var.c = false;
                it3Var.d();
                break;
            default:
                if (it3Var.c && it3Var.r != null) {
                    it3Var.n.b(R.raw.error, 3500, wi6.N0("VideoConvertFail"));
                    it3Var.c = false;
                    it3Var.d();
                    break;
                }
                break;
        }
    }
}
