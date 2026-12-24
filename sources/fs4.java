// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs4 implements a15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ fs4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // a15
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = f6f.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                gs4.b(a);
                return a;
            default:
                File a2 = f6f.a(context, "firebaseSessions/sessionDataStore.data");
                gs4.b(a2);
                return a2;
        }
    }
}
