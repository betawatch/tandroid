package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements rs5 {
    @Override // rs5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // rs5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new pi5((byte) 24);
        }
        gz8.a(new lg1(this, context.getApplicationContext()));
        return new pi5((byte) 24);
    }
}
