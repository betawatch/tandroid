package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements nr5 {
    @Override // nr5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // nr5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new jh5((byte) 24);
        }
        dx8.a(new xg1(this, context.getApplicationContext()));
        return new jh5((byte) 24);
    }
}
