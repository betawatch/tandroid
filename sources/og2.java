// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class og2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ og2(byte b) {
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
                pl.e3(new vj1(tL_error, b));
                break;
            case 3:
                pl.e3(new cc7(tLObject, b));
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
