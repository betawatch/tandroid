package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
