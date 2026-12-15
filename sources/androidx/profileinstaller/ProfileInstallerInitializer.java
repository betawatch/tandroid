package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements bw5 {
    @Override // bw5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // bw5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new zl5((byte) 24);
        }
        s39.a(new jh1(this, context.getApplicationContext()));
        return new zl5((byte) 24);
    }
}
