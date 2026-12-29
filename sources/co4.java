// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class co4 implements vw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ co4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // vw4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = akh.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                do4.b(a);
                return a;
            default:
                File a2 = akh.a(context, "firebaseSessions/sessionDataStore.data");
                do4.b(a2);
                return a2;
        }
    }
}
