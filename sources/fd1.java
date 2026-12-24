// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ onb b;

    public /* synthetic */ fd1(onb onbVar, byte b) {
        this.a = b;
        this.b = onbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        onb onbVar = this.b;
        switch (b) {
            case 0:
                onbVar.n();
                break;
            case 1:
                onbVar.K0 = false;
                onbVar.L0 = TLObject.FLAG_31;
                onbVar.invalidate();
                onbVar.S0.setVisibility(0);
                onbVar.T0.setVisibility(0);
                break;
            default:
                xnb xnbVar = onbVar.S1;
                nnb nnbVar = xnbVar.Y0;
                if (nnbVar != null) {
                    nnbVar.P = false;
                    nnbVar.b();
                    nnb nnbVar2 = xnbVar.Y0;
                    nnbVar2.m(0L);
                    m5c m5cVar = nnbVar2.G;
                    if (m5cVar != null) {
                        m5cVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
