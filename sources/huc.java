// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class huc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yuc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ huc(yuc yucVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = yucVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        yuc yucVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new juc(yucVar, (byte) 8));
                int i = yucVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                bm.f3(new juc(yucVar, (byte) 10));
                int i2 = yucVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
