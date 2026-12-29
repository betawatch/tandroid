// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tkf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jlf b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ tkf(jlf jlfVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = jlfVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        jlf jlfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new vkf(jlfVar, (byte) 8));
                int i = jlfVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                nm.h3(new vkf(jlfVar, (byte) 10));
                int i2 = jlfVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
