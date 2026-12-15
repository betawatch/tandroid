// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ ty8(TLRPC.User user, byte b) {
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
                bm.g("@" + tlc.p(user));
                break;
            case 1:
                wu8.b1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                wu8.b1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                wu8.b1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
