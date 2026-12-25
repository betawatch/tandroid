// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class p5d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6d b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ p5d(h6d h6dVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = h6dVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        h6d h6dVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new r5d(h6dVar, (byte) 8));
                int i = h6dVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                cn.g3(new r5d(h6dVar, (byte) 10));
                int i2 = h6dVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
