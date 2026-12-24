// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sxc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hyc b;

    public /* synthetic */ sxc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    bm.r(hycVar.S0);
                    hycVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (hycVar.n0 && hycVar.m0 && System.currentTimeMillis() - hycVar.K0 > 500) {
                    bm.r(hycVar.S0);
                    hycVar.R0 = false;
                    hycVar.K0 = System.currentTimeMillis();
                    hycVar.a0.setRelativePosition(hycVar.Z);
                    hycVar.b0 = true;
                    hycVar.H0 = true;
                    hycVar.q0 = hycVar.p0;
                    hycVar.y();
                    break;
                }
                break;
            case 2:
                if (hycVar.H0 && System.currentTimeMillis() - hycVar.K0 > 500) {
                    bm.r(hycVar.S0);
                    hycVar.R0 = false;
                    hycVar.K0 = System.currentTimeMillis();
                    hycVar.Z.setRelativePosition(hycVar.a0);
                    hycVar.b0 = false;
                    hycVar.H0 = false;
                    hycVar.q0 = hycVar.p0;
                    hycVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - hycVar.K0 >= 500) {
                    hycVar.K0 = System.currentTimeMillis();
                    boolean z = hycVar.C0;
                    if (!z && hycVar.B0) {
                        hycVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - hycVar.K0 >= 500) {
                    hycVar.K0 = System.currentTimeMillis();
                    if (hycVar.B0) {
                        hycVar.c(!hycVar.C0);
                        break;
                    }
                }
                break;
            case 5:
                if (hycVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    hycVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(hycVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                hycVar.g();
                break;
        }
    }
}
