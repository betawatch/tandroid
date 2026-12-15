// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck b;
    public final /* synthetic */ de c;
    public final /* synthetic */ e d;

    public /* synthetic */ mf(ck ckVar, de deVar, e eVar, byte b) {
        this.a = b;
        this.b = ckVar;
        this.c = deVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        de deVar = this.c;
        ck ckVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new mf(ckVar, deVar, eVar, (byte) 1));
                break;
            default:
                dk.b0(ckVar, deVar, eVar);
                break;
        }
    }
}
