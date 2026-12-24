// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pxc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hyc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ pxc(hyc hycVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = hycVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new rxc(hycVar, (byte) 8));
                int i = hycVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                bm.g3(new rxc(hycVar, (byte) 10));
                int i2 = hycVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
