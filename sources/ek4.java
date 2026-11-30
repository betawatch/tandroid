// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ek4 implements ps4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ ek4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // ps4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = jje.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                fk4.b(a);
                return a;
            default:
                File a2 = jje.a(context, "firebaseSessions/sessionDataStore.data");
                fk4.b(a2);
                return a2;
        }
    }
}
