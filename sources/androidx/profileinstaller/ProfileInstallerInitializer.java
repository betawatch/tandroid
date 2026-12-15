package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements cw5 {
    @Override // cw5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // cw5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new am5((byte) 24);
        }
        t39.a(new jh1(this, context.getApplicationContext()));
        return new am5((byte) 24);
    }
}
