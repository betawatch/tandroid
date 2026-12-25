// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ jj2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                cn.g3(new wd((byte) 10));
                break;
            case 2:
                cn.g3(new yl1(tL_error, b));
                break;
            case 3:
                cn.g3(new hm7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.o7;
                break;
            case 5:
                cn.g3(new wd((byte) 10));
                break;
            case 6:
                cn.g3(new wd((byte) 10));
                break;
            case 7:
                cn.g3(new wd((byte) 10));
                break;
            case 8:
                cn.g3(new wd((byte) 10));
                break;
            case 9:
                cn.g3(new wd((byte) 10));
                break;
            case 10:
                cn.g3(new wd((byte) 10));
                break;
            case 11:
                cn.g3(new wd((byte) 10));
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
