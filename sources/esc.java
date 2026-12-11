// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class esc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vsc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ esc(vsc vscVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = vscVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                am.f3(new gsc(vscVar, (byte) 8));
                int i = vscVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                am.f3(new gsc(vscVar, (byte) 10));
                int i2 = vscVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
