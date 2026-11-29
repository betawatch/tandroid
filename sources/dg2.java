// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class dg2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ dg2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                hm.c3(new kd((byte) 10));
                break;
            case 2:
                hm.c3(new tj1(tL_error, b));
                break;
            case 3:
                hm.c3(new ga7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.e7;
                break;
            case 5:
                hm.c3(new kd((byte) 10));
                break;
            case 6:
                hm.c3(new kd((byte) 10));
                break;
            case 7:
                hm.c3(new kd((byte) 10));
                break;
            case 8:
                hm.c3(new kd((byte) 10));
                break;
            case 9:
                hm.c3(new kd((byte) 10));
                break;
            case 10:
                hm.c3(new kd((byte) 10));
                break;
            case 11:
                hm.c3(new kd((byte) 10));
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
