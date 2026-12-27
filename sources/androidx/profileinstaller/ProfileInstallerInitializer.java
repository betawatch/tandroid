package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements y16 {
    @Override // y16
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // y16
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new zn2((byte) 25);
        }
        yb9.a(new cj1(this, context.getApplicationContext()));
        return new zn2((byte) 25);
    }
}
