// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ sy8(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.s7;
                bm.g("@" + rlc.p(user));
                break;
            case 1:
                vu8.b1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                vu8.b1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                vu8.b1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
