package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements ew5 {
    @Override // ew5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // ew5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new cm5((byte) 24);
        }
        v39.a(new jh1(this, context.getApplicationContext()));
        return new cm5((byte) 24);
    }
}
