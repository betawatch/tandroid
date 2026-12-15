// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sbd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tbd b;

    public /* synthetic */ sbd(tbd tbdVar, byte b) {
        this.a = b;
        this.b = tbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tbd tbdVar = this.b;
        switch (b) {
            case 0:
                z zVar = tbdVar.e;
                if (zVar != null) {
                    zVar.f(tbdVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = tbdVar.e;
                if (zVar2 != null) {
                    zVar2.f(tbdVar.w);
                    break;
                }
                break;
        }
    }
}
