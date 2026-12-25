// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ d69(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                cn.g("@" + lvc.p(user));
                break;
            case 1:
                d29.c1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                d29.c1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                d29.c1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
