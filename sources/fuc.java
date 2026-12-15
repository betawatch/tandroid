// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fuc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wuc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ fuc(wuc wucVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = wucVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        wuc wucVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new huc(wucVar, (byte) 8));
                int i = wucVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                bm.f3(new huc(wucVar, (byte) 10));
                int i2 = wucVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
