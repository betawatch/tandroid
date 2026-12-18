// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ o59(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.v7;
                cm.g("@" + muc.p(user));
                break;
            case 1:
                q19.b1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                q19.b1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                q19.b1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
