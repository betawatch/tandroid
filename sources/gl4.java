// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
