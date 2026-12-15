// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class juc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ avc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ juc(avc avcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = avcVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        avc avcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new luc(avcVar, (byte) 8));
                int i = avcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                bm.f3(new luc(avcVar, (byte) 10));
                int i2 = avcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
