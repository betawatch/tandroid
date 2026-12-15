// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qe8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smb b;

    public /* synthetic */ qe8(smb smbVar, byte b) {
        this.a = b;
        this.b = smbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        smb smbVar = this.b;
        switch (b) {
            case 0:
                smbVar.U();
                break;
            case 1:
                smbVar.d0 = true;
                smbVar.k(true);
                break;
            case 2:
                if (smbVar.G != null) {
                    hmb hmbVar = smbVar.w;
                    if (hmbVar != null) {
                        ep5.c = true;
                        hmbVar.setLayerType(2, null);
                    }
                    smbVar.G.addListener(new bmb(smbVar, b2));
                    smbVar.G.setDuration(320L);
                    smbVar.G.setInterpolator(f73.h);
                    smbVar.G.start();
                    break;
                }
                break;
            case 3:
                smbVar.w0 = null;
                smbVar.U();
                break;
            case 4:
                smbVar.P(true);
                break;
            case 5:
                smbVar.W();
                pmb pmbVar = smbVar.t0;
                ImageReceiver imageReceiver = pmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(false, true);
                }
                ImageReceiver imageReceiver2 = pmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.v0(false, true);
                    break;
                }
                break;
            default:
                smbVar.i();
                break;
        }
    }
}
