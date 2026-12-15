// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gn4 implements qv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ gn4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // qv4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = yse.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                hn4.b(a);
                return a;
            default:
                File a2 = yse.a(context, "firebaseSessions/sessionDataStore.data");
                hn4.b(a2);
                return a2;
        }
    }
}
