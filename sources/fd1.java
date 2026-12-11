// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class fd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjb b;

    public /* synthetic */ fd1(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rjb rjbVar = this.b;
        switch (b) {
            case 0:
                rjbVar.n();
                break;
            case 1:
                rjbVar.K0 = false;
                rjbVar.L0 = TLObject.FLAG_31;
                rjbVar.invalidate();
                rjbVar.S0.setVisibility(0);
                rjbVar.T0.setVisibility(0);
                break;
            default:
                bkb bkbVar = rjbVar.S1;
                qjb qjbVar = bkbVar.Y0;
                if (qjbVar != null) {
                    qjbVar.P = false;
                    qjbVar.b();
                    qjb qjbVar2 = bkbVar.Y0;
                    qjbVar2.m(0L);
                    t0c t0cVar = qjbVar2.G;
                    if (t0cVar != null) {
                        t0cVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
