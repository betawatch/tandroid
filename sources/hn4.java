// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class hn4 implements tv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ hn4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // tv4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = cte.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                in4.b(a);
                return a;
            default:
                File a2 = cte.a(context, "firebaseSessions/sessionDataStore.data");
                in4.b(a2);
                return a2;
        }
    }
}
