// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ gv8(TLRPC.User user, byte b) {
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
                pl.g("@" + mhc.p(user));
                break;
            case 1:
                gr8.b1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                gr8.b1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                gr8.b1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
