// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gpc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;

    public /* synthetic */ gpc(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    gl.r(vpcVar.S0);
                    vpcVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    break;
                }
                break;
            case 1:
                if (vpcVar.n0 && vpcVar.m0 && System.currentTimeMillis() - vpcVar.K0 > 500) {
                    gl.r(vpcVar.S0);
                    vpcVar.R0 = false;
                    vpcVar.K0 = System.currentTimeMillis();
                    vpcVar.a0.setRelativePosition(vpcVar.Z);
                    vpcVar.b0 = true;
                    vpcVar.H0 = true;
                    vpcVar.q0 = vpcVar.p0;
                    vpcVar.y();
                    break;
                }
                break;
            case 2:
                if (vpcVar.H0 && System.currentTimeMillis() - vpcVar.K0 > 500) {
                    gl.r(vpcVar.S0);
                    vpcVar.R0 = false;
                    vpcVar.K0 = System.currentTimeMillis();
                    vpcVar.Z.setRelativePosition(vpcVar.a0);
                    vpcVar.b0 = false;
                    vpcVar.H0 = false;
                    vpcVar.q0 = vpcVar.p0;
                    vpcVar.y();
                    break;
                }
                break;
            case 3:
                if (System.currentTimeMillis() - vpcVar.K0 >= 500) {
                    vpcVar.K0 = System.currentTimeMillis();
                    boolean z = vpcVar.C0;
                    if (!z && vpcVar.B0) {
                        vpcVar.c(!z);
                        break;
                    }
                }
                break;
            case 4:
                if (System.currentTimeMillis() - vpcVar.K0 >= 500) {
                    vpcVar.K0 = System.currentTimeMillis();
                    if (vpcVar.B0) {
                        vpcVar.c(!vpcVar.C0);
                        break;
                    }
                }
                break;
            case 5:
                if (vpcVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    vpcVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(vpcVar.b, false, Integer.valueOf(i));
                    break;
                }
                break;
            default:
                vpcVar.g();
                break;
        }
    }
}
