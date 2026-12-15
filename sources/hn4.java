// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hn4 implements rv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ hn4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // rv4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = ate.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                in4.b(a);
                return a;
            default:
                File a2 = ate.a(context, "firebaseSessions/sessionDataStore.data");
                in4.b(a2);
                return a2;
        }
    }
}
