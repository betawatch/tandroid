// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u4d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i5d b;

    public /* synthetic */ u4d(i5d i5dVar, byte b) {
        this.a = b;
        this.b = i5dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        i5d i5dVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    cm.r(i5dVar.V0);
                    i5dVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (i5dVar.q0 && i5dVar.p0 && System.currentTimeMillis() - i5dVar.N0 > 500) {
                    cm.r(i5dVar.V0);
                    i5dVar.U0 = false;
                    i5dVar.N0 = System.currentTimeMillis();
                    i5dVar.d0.setRelativePosition(i5dVar.c0);
                    i5dVar.e0 = true;
                    i5dVar.K0 = true;
                    i5dVar.t0 = i5dVar.s0;
                    i5dVar.y();
                    break;
                }
                break;
            case 2:
                if (i5dVar.K0 && System.currentTimeMillis() - i5dVar.N0 > 500) {
                    cm.r(i5dVar.V0);
                    i5dVar.U0 = false;
                    i5dVar.N0 = System.currentTimeMillis();
                    i5dVar.c0.setRelativePosition(i5dVar.d0);
                    i5dVar.e0 = false;
                    i5dVar.K0 = false;
                    i5dVar.t0 = i5dVar.s0;
                    i5dVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - i5dVar.N0 >= 500) {
                    i5dVar.N0 = System.currentTimeMillis();
                    boolean z = i5dVar.F0;
                    if (!z && i5dVar.E0) {
                        i5dVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - i5dVar.N0 >= 500) {
                    i5dVar.N0 = System.currentTimeMillis();
                    if (i5dVar.E0) {
                        i5dVar.c(!i5dVar.F0);
                        break;
                    }
                }
                break;
            case 5:
                if (i5dVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    i5dVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(i5dVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                i5dVar.g();
                break;
        }
    }
}
