// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kqe implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yqe b;

    public /* synthetic */ kqe(yqe yqeVar, byte b) {
        this.a = b;
        this.b = yqeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        yqe yqeVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    an.r(yqeVar.V0);
                    yqeVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (yqeVar.q0 && yqeVar.p0 && System.currentTimeMillis() - yqeVar.N0 > 500) {
                    an.r(yqeVar.V0);
                    yqeVar.U0 = false;
                    yqeVar.N0 = System.currentTimeMillis();
                    yqeVar.d0.setRelativePosition(yqeVar.c0);
                    yqeVar.e0 = true;
                    yqeVar.K0 = true;
                    yqeVar.t0 = yqeVar.s0;
                    yqeVar.y();
                    break;
                }
                break;
            case 2:
                if (yqeVar.K0 && System.currentTimeMillis() - yqeVar.N0 > 500) {
                    an.r(yqeVar.V0);
                    yqeVar.U0 = false;
                    yqeVar.N0 = System.currentTimeMillis();
                    yqeVar.c0.setRelativePosition(yqeVar.d0);
                    yqeVar.e0 = false;
                    yqeVar.K0 = false;
                    yqeVar.t0 = yqeVar.s0;
                    yqeVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - yqeVar.N0 >= 500) {
                    yqeVar.N0 = System.currentTimeMillis();
                    boolean z = yqeVar.F0;
                    if (!z && yqeVar.E0) {
                        yqeVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - yqeVar.N0 >= 500) {
                    yqeVar.N0 = System.currentTimeMillis();
                    if (yqeVar.E0) {
                        yqeVar.c(!yqeVar.F0);
                        break;
                    }
                }
                break;
            case 5:
                if (yqeVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    yqeVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(yqeVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                yqeVar.g();
                break;
        }
    }
}
