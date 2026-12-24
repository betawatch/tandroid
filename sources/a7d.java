// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7d b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ a7d(r7d r7dVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = r7dVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        r7d r7dVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new c7d(r7dVar, (byte) 8));
                int i = r7dVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                cn.g3(new c7d(r7dVar, (byte) 10));
                int i2 = r7dVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
