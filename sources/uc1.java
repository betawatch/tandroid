// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class uc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ehb b;

    public /* synthetic */ uc1(ehb ehbVar, byte b) {
        this.a = b;
        this.b = ehbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ehb ehbVar = this.b;
        switch (b) {
            case 0:
                ehbVar.n();
                break;
            case 1:
                ehbVar.K0 = false;
                ehbVar.L0 = TLObject.FLAG_31;
                ehbVar.invalidate();
                ehbVar.S0.setVisibility(0);
                ehbVar.T0.setVisibility(0);
                break;
            default:
                ohb ohbVar = ehbVar.S1;
                dhb dhbVar = ohbVar.Y0;
                if (dhbVar != null) {
                    dhbVar.P = false;
                    dhbVar.b();
                    dhb dhbVar2 = ohbVar.Y0;
                    dhbVar2.m(0L);
                    iyb iybVar = dhbVar2.G;
                    if (iybVar != null) {
                        iybVar.setProgress(0L);
                        break;
                    }
                }
                break;
        }
    }
}
