// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bqc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qqc b;

    public /* synthetic */ bqc(qqc qqcVar, byte b) {
        this.a = b;
        this.b = qqcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        qqc qqcVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    pl.r(qqcVar.S0);
                    qqcVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (qqcVar.n0 && qqcVar.m0 && System.currentTimeMillis() - qqcVar.K0 > 500) {
                    pl.r(qqcVar.S0);
                    qqcVar.R0 = false;
                    qqcVar.K0 = System.currentTimeMillis();
                    qqcVar.a0.setRelativePosition(qqcVar.Z);
                    qqcVar.b0 = true;
                    qqcVar.H0 = true;
                    qqcVar.q0 = qqcVar.p0;
                    qqcVar.y();
                    break;
                }
                break;
            case 2:
                if (qqcVar.H0 && System.currentTimeMillis() - qqcVar.K0 > 500) {
                    pl.r(qqcVar.S0);
                    qqcVar.R0 = false;
                    qqcVar.K0 = System.currentTimeMillis();
                    qqcVar.Z.setRelativePosition(qqcVar.a0);
                    qqcVar.b0 = false;
                    qqcVar.H0 = false;
                    qqcVar.q0 = qqcVar.p0;
                    qqcVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - qqcVar.K0 >= 500) {
                    qqcVar.K0 = System.currentTimeMillis();
                    boolean z = qqcVar.C0;
                    if (!z && qqcVar.B0) {
                        qqcVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - qqcVar.K0 >= 500) {
                    qqcVar.K0 = System.currentTimeMillis();
                    if (qqcVar.B0) {
                        qqcVar.c(!qqcVar.C0);
                        break;
                    }
                }
                break;
            case 5:
                if (qqcVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    qqcVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(qqcVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                qqcVar.g();
                break;
        }
    }
}
