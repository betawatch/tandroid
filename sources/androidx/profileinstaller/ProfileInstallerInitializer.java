package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements w16 {
    @Override // w16
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // w16
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new yn2((byte) 25);
        }
        za9.a(new bj1(this, context.getApplicationContext()));
        return new yn2((byte) 25);
    }
}
