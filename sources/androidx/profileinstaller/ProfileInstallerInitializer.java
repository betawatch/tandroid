package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements lt5 {
    @Override // lt5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // lt5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new jj5((byte) 24);
        }
        wz8.a(new yg1(this, context.getApplicationContext()));
        return new jj5((byte) 24);
    }
}
