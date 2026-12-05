// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nrc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ esc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ nrc(esc escVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = escVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        esc escVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new prc(escVar, (byte) 8));
                int i = escVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                pl.e3(new prc(escVar, (byte) 10));
                int i2 = escVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
