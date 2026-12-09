// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qsc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ etc b;

    public /* synthetic */ qsc(etc etcVar, byte b) {
        this.a = b;
        this.b = etcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        etc etcVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    bm.r(etcVar.S0);
                    etcVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (etcVar.n0 && etcVar.m0 && System.currentTimeMillis() - etcVar.K0 > 500) {
                    bm.r(etcVar.S0);
                    etcVar.R0 = false;
                    etcVar.K0 = System.currentTimeMillis();
                    etcVar.a0.setRelativePosition(etcVar.Z);
                    etcVar.b0 = true;
                    etcVar.H0 = true;
                    etcVar.q0 = etcVar.p0;
                    etcVar.y();
                    break;
                }
                break;
            case 2:
                if (etcVar.H0 && System.currentTimeMillis() - etcVar.K0 > 500) {
                    bm.r(etcVar.S0);
                    etcVar.R0 = false;
                    etcVar.K0 = System.currentTimeMillis();
                    etcVar.Z.setRelativePosition(etcVar.a0);
                    etcVar.b0 = false;
                    etcVar.H0 = false;
                    etcVar.q0 = etcVar.p0;
                    etcVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - etcVar.K0 >= 500) {
                    etcVar.K0 = System.currentTimeMillis();
                    boolean z = etcVar.C0;
                    if (!z && etcVar.B0) {
                        etcVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - etcVar.K0 >= 500) {
                    etcVar.K0 = System.currentTimeMillis();
                    if (etcVar.B0) {
                        etcVar.c(!etcVar.C0);
                        break;
                    }
                }
                break;
            case 5:
                if (etcVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    etcVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(etcVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                etcVar.g();
                break;
        }
    }
}
