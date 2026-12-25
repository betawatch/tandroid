// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ds4 implements y05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ ds4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // y05
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = x4f.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                es4.b(a);
                return a;
            default:
                File a2 = x4f.a(context, "firebaseSessions/sessionDataStore.data");
                es4.b(a2);
                return a2;
        }
    }
}
