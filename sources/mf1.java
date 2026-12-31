// default package

import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf1 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ mf1(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = 1;
        byte b2 = 10;
        switch (this.a) {
            case 0:
                Paint paint = yf1.L;
                break;
            case 1:
                int i = fa2.m3;
                break;
            case 2:
                break;
            case 3:
                pm.h3(new ud(b2));
                break;
            case 4:
                pm.h3(new sj1(jxbVar, b));
                break;
            case 5:
                pm.h3(new oc7(tLObject, b));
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
                VoIPService.lambda$createGroupInstance$71(tLObject, jxbVar);
                break;
            default:
                VoIPService.lambda$callFailed$111(tLObject, jxbVar);
                break;
        }
    }

    private final void a(jxb jxbVar, TLObject tLObject) {
    }
}
