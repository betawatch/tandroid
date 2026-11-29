// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bnc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pnc b;

    public /* synthetic */ bnc(pnc pncVar, byte b) {
        this.a = b;
        this.b = pncVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        pnc pncVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    hm.r(pncVar.S0);
                    pncVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (pncVar.n0 && pncVar.m0 && System.currentTimeMillis() - pncVar.K0 > 500) {
                    hm.r(pncVar.S0);
                    pncVar.R0 = false;
                    pncVar.K0 = System.currentTimeMillis();
                    pncVar.a0.setRelativePosition(pncVar.Z);
                    pncVar.b0 = true;
                    pncVar.H0 = true;
                    pncVar.q0 = pncVar.p0;
                    pncVar.y();
                    break;
                }
                break;
            case 2:
                if (pncVar.H0 && System.currentTimeMillis() - pncVar.K0 > 500) {
                    hm.r(pncVar.S0);
                    pncVar.R0 = false;
                    pncVar.K0 = System.currentTimeMillis();
                    pncVar.Z.setRelativePosition(pncVar.a0);
                    pncVar.b0 = false;
                    pncVar.H0 = false;
                    pncVar.q0 = pncVar.p0;
                    pncVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - pncVar.K0 >= 500) {
                    pncVar.K0 = System.currentTimeMillis();
                    boolean z = pncVar.C0;
                    if (!z && pncVar.B0) {
                        pncVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - pncVar.K0 >= 500) {
                    pncVar.K0 = System.currentTimeMillis();
                    if (pncVar.B0) {
                        pncVar.c(!pncVar.C0);
                        break;
                    }
                }
                break;
            case 5:
                if (pncVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    pncVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(pncVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                pncVar.g();
                break;
        }
    }
}
