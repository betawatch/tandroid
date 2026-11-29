// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ ms8(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.e7;
                hm.g("@" + nec.p(user));
                break;
            case 1:
                mo8.h1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                mo8.h1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                mo8.h1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
