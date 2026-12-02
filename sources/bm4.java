// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bm4 implements ku4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ bm4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // ku4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = ioe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                cm4.b(a);
                return a;
            default:
                File a2 = ioe.a(context, "firebaseSessions/sessionDataStore.data");
                cm4.b(a2);
                return a2;
        }
    }
}
