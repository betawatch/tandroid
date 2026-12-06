// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class mm4 implements yu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ mm4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // yu4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = cqe.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                nm4.b(a);
                return a;
            default:
                File a2 = cqe.a(context, "firebaseSessions/sessionDataStore.data");
                nm4.b(a2);
                return a2;
        }
    }
}
