// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class bm4 implements lu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ bm4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // lu4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = hoe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                cm4.b(a);
                return a;
            default:
                File a2 = hoe.a(context, "firebaseSessions/sessionDataStore.data");
                cm4.b(a2);
                return a2;
        }
    }
}
