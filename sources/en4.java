// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class en4 implements ov4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ en4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // ov4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = ose.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                fn4.b(a);
                return a;
            default:
                File a2 = ose.a(context, "firebaseSessions/sessionDataStore.data");
                fn4.b(a2);
                return a2;
        }
    }
}
