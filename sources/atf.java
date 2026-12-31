// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class atf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mtf b;

    public /* synthetic */ atf(mtf mtfVar, byte b) {
        this.a = b;
        this.b = mtfVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        mtf mtfVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    pm.r(mtfVar.V0);
                    mtfVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (mtfVar.q0 && mtfVar.p0 && System.currentTimeMillis() - mtfVar.N0 > 500) {
                    pm.r(mtfVar.V0);
                    mtfVar.U0 = false;
                    mtfVar.N0 = System.currentTimeMillis();
                    mtfVar.d0.setRelativePosition(mtfVar.c0);
                    mtfVar.e0 = true;
                    mtfVar.K0 = true;
                    mtfVar.t0 = mtfVar.s0;
                    mtfVar.y();
                    break;
                }
                break;
            case 2:
                if (mtfVar.K0 && System.currentTimeMillis() - mtfVar.N0 > 500) {
                    pm.r(mtfVar.V0);
                    mtfVar.U0 = false;
                    mtfVar.N0 = System.currentTimeMillis();
                    mtfVar.c0.setRelativePosition(mtfVar.d0);
                    mtfVar.e0 = false;
                    mtfVar.K0 = false;
                    mtfVar.t0 = mtfVar.s0;
                    mtfVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - mtfVar.N0 >= 500) {
                    mtfVar.N0 = System.currentTimeMillis();
                    boolean z = mtfVar.F0;
                    if (!z && mtfVar.E0) {
                        mtfVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - mtfVar.N0 >= 500) {
                    mtfVar.N0 = System.currentTimeMillis();
                    if (mtfVar.E0) {
                        mtfVar.c(!mtfVar.F0);
                        break;
                    }
                }
                break;
            case 5:
                if (mtfVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    mtfVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(mtfVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                mtfVar.g();
                break;
        }
    }
}
