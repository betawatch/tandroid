// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r4d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i5d b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ r4d(i5d i5dVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = i5dVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        i5d i5dVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new t4d(i5dVar, (byte) 8));
                int i = i5dVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                cm.f3(new t4d(i5dVar, (byte) 10));
                int i2 = i5dVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
