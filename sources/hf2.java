// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hf2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ hf2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                hl.d3(new kc((byte) 10));
                break;
            case 2:
                hl.d3(new vi1(tL_error, b));
                break;
            case 3:
                hl.d3(new ma7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.Z6;
                break;
            case 5:
                hl.d3(new kc((byte) 10));
                break;
            case 6:
                hl.d3(new kc((byte) 10));
                break;
            case 7:
                hl.d3(new kc((byte) 10));
                break;
            case 8:
                hl.d3(new kc((byte) 10));
                break;
            case 9:
                hl.d3(new kc((byte) 10));
                break;
            case 10:
                hl.d3(new kc((byte) 10));
                break;
            case 11:
                hl.d3(new kc((byte) 10));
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
