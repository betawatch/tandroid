// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qmc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ enc b;

    public /* synthetic */ qmc(enc encVar, byte b) {
        this.a = b;
        this.b = encVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        enc encVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    gl.r(encVar.S0);
                    encVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (encVar.n0 && encVar.m0 && System.currentTimeMillis() - encVar.K0 > 500) {
                    gl.r(encVar.S0);
                    encVar.R0 = false;
                    encVar.K0 = System.currentTimeMillis();
                    encVar.a0.setRelativePosition(encVar.Z);
                    encVar.b0 = true;
                    encVar.H0 = true;
                    encVar.q0 = encVar.p0;
                    encVar.y();
                    break;
                }
                break;
            case 2:
                if (encVar.H0 && System.currentTimeMillis() - encVar.K0 > 500) {
                    gl.r(encVar.S0);
                    encVar.R0 = false;
                    encVar.K0 = System.currentTimeMillis();
                    encVar.Z.setRelativePosition(encVar.a0);
                    encVar.b0 = false;
                    encVar.H0 = false;
                    encVar.q0 = encVar.p0;
                    encVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - encVar.K0 >= 500) {
                    encVar.K0 = System.currentTimeMillis();
                    boolean z = encVar.C0;
                    if (!z && encVar.B0) {
                        encVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - encVar.K0 >= 500) {
                    encVar.K0 = System.currentTimeMillis();
                    if (encVar.B0) {
                        encVar.c(!encVar.C0);
                        break;
                    }
                }
                break;
            case 5:
                if (encVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    encVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(encVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                encVar.g();
                break;
        }
    }
}
