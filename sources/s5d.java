// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6d b;

    public /* synthetic */ s5d(h6d h6dVar, byte b) {
        this.a = b;
        this.b = h6dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        h6d h6dVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    cn.r(h6dVar.V0);
                    h6dVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (h6dVar.q0 && h6dVar.p0 && System.currentTimeMillis() - h6dVar.N0 > 500) {
                    cn.r(h6dVar.V0);
                    h6dVar.U0 = false;
                    h6dVar.N0 = System.currentTimeMillis();
                    h6dVar.d0.setRelativePosition(h6dVar.c0);
                    h6dVar.e0 = true;
                    h6dVar.K0 = true;
                    h6dVar.t0 = h6dVar.s0;
                    h6dVar.y();
                    break;
                }
                break;
            case 2:
                if (h6dVar.K0 && System.currentTimeMillis() - h6dVar.N0 > 500) {
                    cn.r(h6dVar.V0);
                    h6dVar.U0 = false;
                    h6dVar.N0 = System.currentTimeMillis();
                    h6dVar.c0.setRelativePosition(h6dVar.d0);
                    h6dVar.e0 = false;
                    h6dVar.K0 = false;
                    h6dVar.t0 = h6dVar.s0;
                    h6dVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - h6dVar.N0 >= 500) {
                    h6dVar.N0 = System.currentTimeMillis();
                    boolean z = h6dVar.F0;
                    if (!z && h6dVar.E0) {
                        h6dVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - h6dVar.N0 >= 500) {
                    h6dVar.N0 = System.currentTimeMillis();
                    if (h6dVar.E0) {
                        h6dVar.c(!h6dVar.F0);
                        break;
                    }
                }
                break;
            case 5:
                if (h6dVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    h6dVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(h6dVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                h6dVar.g();
                break;
        }
    }
}
