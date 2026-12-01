// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gl4 implements rt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ gl4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // rt4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = ine.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                hl4.b(a);
                return a;
            default:
                File a2 = ine.a(context, "firebaseSessions/sessionDataStore.data");
                hl4.b(a2);
                return a2;
        }
    }
}
