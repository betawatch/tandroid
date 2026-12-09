// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qm4 implements dv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ qm4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // dv4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = vqe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                rm4.b(a);
                return a;
            default:
                File a2 = vqe.a(context, "firebaseSessions/sessionDataStore.data");
                rm4.b(a2);
                return a2;
        }
    }
}
