package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements ow5 {
    @Override // ow5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // ow5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new nm5((byte) 24);
        }
        m59.a(new gh1(this, context.getApplicationContext()));
        return new nm5((byte) 24);
    }
}
