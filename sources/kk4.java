// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kk4 implements us4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ kk4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // us4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = ame.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                lk4.b(a);
                return a;
            default:
                File a2 = ame.a(context, "firebaseSessions/sessionDataStore.data");
                lk4.b(a2);
                return a2;
        }
    }
}
