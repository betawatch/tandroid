// default package

import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ubd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbd b;

    public /* synthetic */ ubd(vbd vbdVar, byte b) {
        this.a = b;
        this.b = vbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                z zVar = vbdVar.e;
                if (zVar != null) {
                    zVar.f(vbdVar.w);
                    break;
                }
                break;
            default:
                z zVar2 = vbdVar.e;
                if (zVar2 != null) {
                    zVar2.f(vbdVar.w);
                    break;
                }
                break;
        }
    }
}
