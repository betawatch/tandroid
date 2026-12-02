// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class gl4 implements qt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ gl4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // qt4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = jne.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                hl4.b(a);
                return a;
            default:
                File a2 = jne.a(context, "firebaseSessions/sessionDataStore.data");
                hl4.b(a2);
                return a2;
        }
    }
}
