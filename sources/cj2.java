// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ cj2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                an.h3(new wd((byte) 10));
                break;
            case 2:
                an.h3(new ul1(tL_error, b));
                break;
            case 3:
                an.h3(new xm7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.o7;
                break;
            case 5:
                an.h3(new wd((byte) 10));
                break;
            case 6:
                an.h3(new wd((byte) 10));
                break;
            case 7:
                an.h3(new wd((byte) 10));
                break;
            case 8:
                an.h3(new wd((byte) 10));
                break;
            case 9:
                an.h3(new wd((byte) 10));
                break;
            case 10:
                an.h3(new wd((byte) 10));
                break;
            case 11:
                an.h3(new wd((byte) 10));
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
