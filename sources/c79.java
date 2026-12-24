// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ c79(TLRPC.User user, byte b) {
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
                cn.g("@" + uwc.p(user));
                break;
            case 1:
                d39.c1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                d39.c1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                d39.c1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
