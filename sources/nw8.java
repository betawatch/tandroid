// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ nw8(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.a7;
                pl.g("@" + bjc.p(user));
                break;
            case 1:
                ps8.b1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                ps8.b1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                ps8.b1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
