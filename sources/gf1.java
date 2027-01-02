// default package

import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf1 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ gf1(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = 1;
        byte b2 = 10;
        switch (this.a) {
            case 0:
                Paint paint = sf1.L;
                break;
            case 1:
                int i = l92.m3;
                break;
            case 2:
                break;
            case 3:
                pm.h3(new ud(b2));
                break;
            case 4:
                pm.h3(new lj1(bvbVar, b));
                break;
            case 5:
                pm.h3(new ba7(tLObject, b));
                break;
            case 6:
                RectF rectF = ProfileActivity.o7;
                break;
            case 7:
                pm.h3(new ud(b2));
                break;
            case 8:
                pm.h3(new ud(b2));
                break;
            case 9:
                pm.h3(new ud(b2));
                break;
            case 10:
                pm.h3(new ud(b2));
                break;
            case 11:
                pm.h3(new ud(b2));
                break;
            case 12:
                pm.h3(new ud(b2));
                break;
            case 13:
                pm.h3(new ud(b2));
                break;
            case 14:
                VoIPService.lambda$createGroupInstance$71(tLObject, bvbVar);
                break;
            default:
                VoIPService.lambda$callFailed$111(tLObject, bvbVar);
                break;
        }
    }

    private final void a(bvb bvbVar, TLObject tLObject) {
    }
}
