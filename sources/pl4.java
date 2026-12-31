// default package

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pl4 implements fu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;

    public /* synthetic */ pl4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override // fu4
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = jsh.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                ql4.b(a);
                return a;
            default:
                File a2 = jsh.a(context, "firebaseSessions/sessionDataStore.data");
                ql4.b(a2);
                return a2;
        }
    }
}
