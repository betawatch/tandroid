// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ad1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ajb b;

    public /* synthetic */ ad1(ajb ajbVar, byte b) {
        this.a = b;
        this.b = ajbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ajb ajbVar = this.b;
        switch (b) {
            case 0:
                ajbVar.n();
                break;
            case 1:
                ajbVar.K0 = false;
                ajbVar.L0 = TLObject.FLAG_31;
                ajbVar.invalidate();
                ajbVar.S0.setVisibility(0);
                ajbVar.T0.setVisibility(0);
                break;
            default:
                kjb kjbVar = ajbVar.S1;
                zib zibVar = kjbVar.Y0;
                if (zibVar != null) {
                    zibVar.P = false;
                    zibVar.b();
                    zib zibVar2 = kjbVar.Y0;
                    zibVar2.m(0L);
                    e0c e0cVar = zibVar2.G;
                    if (e0cVar != null) {
                        e0cVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
