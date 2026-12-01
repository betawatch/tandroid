// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class apc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ spc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ apc(spc spcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = spcVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        spc spcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new cpc(spcVar, (byte) 8));
                int i = spcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                gl.d3(new cpc(spcVar, (byte) 10));
                int i2 = spcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
