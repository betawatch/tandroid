// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ng2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ ng2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                pl.e3(new sc((byte) 10));
                break;
            case 2:
                pl.e3(new uj1(tL_error, b));
                break;
            case 3:
                pl.e3(new md7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.a7;
                break;
            case 5:
                pl.e3(new sc((byte) 10));
                break;
            case 6:
                pl.e3(new sc((byte) 10));
                break;
            case 7:
                pl.e3(new sc((byte) 10));
                break;
            case 8:
                pl.e3(new sc((byte) 10));
                break;
            case 9:
                pl.e3(new sc((byte) 10));
                break;
            case 10:
                pl.e3(new sc((byte) 10));
                break;
            case 11:
                pl.e3(new sc((byte) 10));
                break;
            case 12:
                VoIPService.lambda$createGroupInstance$71(tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$callFailed$111(tLObject, tL_error);
                break;
        }
    }

    private final void a(TLObject tLObject, TLRPC.TL_error tL_error) {
    }
}
