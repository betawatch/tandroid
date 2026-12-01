// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
