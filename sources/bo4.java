// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bo4 implements uw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ bo4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // uw4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = lgh.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                co4.b(a);
                return a;
            default:
                File a2 = lgh.a(context, "firebaseSessions/sessionDataStore.data");
                co4.b(a2);
                return a2;
        }
    }
}
