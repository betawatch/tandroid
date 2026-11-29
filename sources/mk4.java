// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class mk4 implements us4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ mk4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // us4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = nke.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                nk4.b(a);
                return a;
            default:
                File a2 = nke.a(context, "firebaseSessions/sessionDataStore.data");
                nk4.b(a2);
                return a2;
        }
    }
}
