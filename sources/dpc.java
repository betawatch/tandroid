// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dpc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ dpc(vpc vpcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = vpcVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new fpc(vpcVar, (byte) 8));
                int i = vpcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                gl.d3(new fpc(vpcVar, (byte) 10));
                int i2 = vpcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
