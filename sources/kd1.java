// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class kd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ilb b;

    public /* synthetic */ kd1(ilb ilbVar, byte b) {
        this.a = b;
        this.b = ilbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ilb ilbVar = this.b;
        switch (b) {
            case 0:
                ilbVar.n();
                break;
            case 1:
                ilbVar.N0 = false;
                ilbVar.O0 = TLObject.FLAG_31;
                ilbVar.invalidate();
                ilbVar.V0.setVisibility(0);
                ilbVar.W0.setVisibility(0);
                break;
            default:
                rlb rlbVar = ilbVar.V1;
                hlb hlbVar = rlbVar.b1;
                if (hlbVar != null) {
                    hlbVar.S = false;
                    hlbVar.b();
                    hlb hlbVar2 = rlbVar.b1;
                    hlbVar2.m(0L);
                    rqe rqeVar = hlbVar2.J;
                    if (rqeVar != null) {
                        rqeVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
