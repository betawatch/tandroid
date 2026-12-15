// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class auc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ouc b;

    public /* synthetic */ auc(ouc oucVar, byte b) {
        this.a = b;
        this.b = oucVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        ouc oucVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    bm.r(oucVar.S0);
                    oucVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (oucVar.n0 && oucVar.m0 && System.currentTimeMillis() - oucVar.K0 > 500) {
                    bm.r(oucVar.S0);
                    oucVar.R0 = false;
                    oucVar.K0 = System.currentTimeMillis();
                    oucVar.a0.setRelativePosition(oucVar.Z);
                    oucVar.b0 = true;
                    oucVar.H0 = true;
                    oucVar.q0 = oucVar.p0;
                    oucVar.y();
                    break;
                }
                break;
            case 2:
                if (oucVar.H0 && System.currentTimeMillis() - oucVar.K0 > 500) {
                    bm.r(oucVar.S0);
                    oucVar.R0 = false;
                    oucVar.K0 = System.currentTimeMillis();
                    oucVar.Z.setRelativePosition(oucVar.a0);
                    oucVar.b0 = false;
                    oucVar.H0 = false;
                    oucVar.q0 = oucVar.p0;
                    oucVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - oucVar.K0 >= 500) {
                    oucVar.K0 = System.currentTimeMillis();
                    boolean z = oucVar.C0;
                    if (!z && oucVar.B0) {
                        oucVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - oucVar.K0 >= 500) {
                    oucVar.K0 = System.currentTimeMillis();
                    if (oucVar.B0) {
                        oucVar.c(!oucVar.C0);
                        break;
                    }
                }
                break;
            case 5:
                if (oucVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    oucVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(oucVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                oucVar.g();
                break;
        }
    }
}
