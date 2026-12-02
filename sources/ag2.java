// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ag2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ ag2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                gl.d3(new jc((byte) 10));
                break;
            case 2:
                gl.d3(new hj1(tL_error, b));
                break;
            case 3:
                gl.d3(new nb7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.Z6;
                break;
            case 5:
                gl.d3(new jc((byte) 10));
                break;
            case 6:
                gl.d3(new jc((byte) 10));
                break;
            case 7:
                gl.d3(new jc((byte) 10));
                break;
            case 8:
                gl.d3(new jc((byte) 10));
                break;
            case 9:
                gl.d3(new jc((byte) 10));
                break;
            case 10:
                gl.d3(new jc((byte) 10));
                break;
            case 11:
                gl.d3(new jc((byte) 10));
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
