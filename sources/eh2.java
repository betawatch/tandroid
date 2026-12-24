// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ eh2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                bm.g3(new vc((byte) 10));
                break;
            case 2:
                bm.g3(new ck1(tL_error, b));
                break;
            case 3:
                bm.g3(new wg7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.g7;
                break;
            case 5:
                bm.g3(new vc((byte) 10));
                break;
            case 6:
                bm.g3(new vc((byte) 10));
                break;
            case 7:
                bm.g3(new vc((byte) 10));
                break;
            case 8:
                bm.g3(new vc((byte) 10));
                break;
            case 9:
                bm.g3(new vc((byte) 10));
                break;
            case 10:
                bm.g3(new vc((byte) 10));
                break;
            case 11:
                bm.g3(new vc((byte) 10));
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
