// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nmc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ enc b;
    public final /* synthetic */ VoIPService c;

    public /* synthetic */ nmc(enc encVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = encVar;
        this.c = voIPService;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        enc encVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new pmc(encVar, (byte) 8));
                int i = encVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    break;
                }
                break;
            default:
                gl.d3(new pmc(encVar, (byte) 10));
                int i2 = encVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    break;
                }
                break;
        }
    }
}
