// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class am4 implements ju4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ am4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // ju4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = hoe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                bm4.b(a);
                return a;
            default:
                File a2 = hoe.a(context, "firebaseSessions/sessionDataStore.data");
                bm4.b(a2);
                return a2;
        }
    }
}
