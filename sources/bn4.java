// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class bn4 implements yv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ bn4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // yv4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = wve.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                cn4.b(a);
                return a;
            default:
                File a2 = wve.a(context, "firebaseSessions/sessionDataStore.data");
                cn4.b(a2);
                return a2;
        }
    }
}
