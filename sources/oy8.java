// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ oy8(TLRPC.User user, byte b) {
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
                bm.g("@" + klc.p(user));
                break;
            case 1:
                su8.b1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                su8.b1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                su8.b1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
