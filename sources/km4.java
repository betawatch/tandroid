// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class km4 implements tu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ km4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // tu4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = xpe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                lm4.b(a);
                return a;
            default:
                File a2 = xpe.a(context, "firebaseSessions/sessionDataStore.data");
                lm4.b(a2);
                return a2;
        }
    }
}
