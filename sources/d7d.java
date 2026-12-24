// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d7d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7d b;

    public /* synthetic */ d7d(r7d r7dVar, byte b) {
        this.a = b;
        this.b = r7dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        r7d r7dVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    cn.r(r7dVar.V0);
                    r7dVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (r7dVar.q0 && r7dVar.p0 && System.currentTimeMillis() - r7dVar.N0 > 500) {
                    cn.r(r7dVar.V0);
                    r7dVar.U0 = false;
                    r7dVar.N0 = System.currentTimeMillis();
                    r7dVar.d0.setRelativePosition(r7dVar.c0);
                    r7dVar.e0 = true;
                    r7dVar.K0 = true;
                    r7dVar.t0 = r7dVar.s0;
                    r7dVar.y();
                    break;
                }
                break;
            case 2:
                if (r7dVar.K0 && System.currentTimeMillis() - r7dVar.N0 > 500) {
                    cn.r(r7dVar.V0);
                    r7dVar.U0 = false;
                    r7dVar.N0 = System.currentTimeMillis();
                    r7dVar.c0.setRelativePosition(r7dVar.d0);
                    r7dVar.e0 = false;
                    r7dVar.K0 = false;
                    r7dVar.t0 = r7dVar.s0;
                    r7dVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - r7dVar.N0 >= 500) {
                    r7dVar.N0 = System.currentTimeMillis();
                    boolean z = r7dVar.F0;
                    if (!z && r7dVar.E0) {
                        r7dVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - r7dVar.N0 >= 500) {
                    r7dVar.N0 = System.currentTimeMillis();
                    if (r7dVar.E0) {
                        r7dVar.c(!r7dVar.F0);
                        break;
                    }
                }
                break;
            case 5:
                if (r7dVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    r7dVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(r7dVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                r7dVar.g();
                break;
        }
    }
}
