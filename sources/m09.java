// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;

    public /* synthetic */ m09(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.g7;
                bm.g("@" + moc.p(user));
                break;
            case 1:
                pw8.c1(new ArrayList(Arrays.asList(user)));
                break;
            case 2:
                pw8.c1(new ArrayList(Arrays.asList(user)));
                break;
            default:
                pw8.c1(new ArrayList(Arrays.asList(user)));
                break;
        }
    }
}
