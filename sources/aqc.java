// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aqc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pqc b;

    public /* synthetic */ aqc(pqc pqcVar, byte b) {
        this.a = b;
        this.b = pqcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        pqc pqcVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    ol.r(pqcVar.S0);
                    pqcVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (pqcVar.n0 && pqcVar.m0 && System.currentTimeMillis() - pqcVar.K0 > 500) {
                    ol.r(pqcVar.S0);
                    pqcVar.R0 = false;
                    pqcVar.K0 = System.currentTimeMillis();
                    pqcVar.a0.setRelativePosition(pqcVar.Z);
                    pqcVar.b0 = true;
                    pqcVar.H0 = true;
                    pqcVar.q0 = pqcVar.p0;
                    pqcVar.y();
                    break;
                }
                break;
            case 2:
                if (pqcVar.H0 && System.currentTimeMillis() - pqcVar.K0 > 500) {
                    ol.r(pqcVar.S0);
                    pqcVar.R0 = false;
                    pqcVar.K0 = System.currentTimeMillis();
                    pqcVar.Z.setRelativePosition(pqcVar.a0);
                    pqcVar.b0 = false;
                    pqcVar.H0 = false;
                    pqcVar.q0 = pqcVar.p0;
                    pqcVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - pqcVar.K0 >= 500) {
                    pqcVar.K0 = System.currentTimeMillis();
                    boolean z = pqcVar.C0;
                    if (!z && pqcVar.B0) {
                        pqcVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - pqcVar.K0 >= 500) {
                    pqcVar.K0 = System.currentTimeMillis();
                    if (pqcVar.B0) {
                        pqcVar.c(!pqcVar.C0);
                        break;
                    }
                }
                break;
            case 5:
                if (pqcVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    pqcVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(pqcVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                pqcVar.g();
                break;
        }
    }
}
