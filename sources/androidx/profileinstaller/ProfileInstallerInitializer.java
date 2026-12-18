package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements z06 {
    @Override // z06
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // z06
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new en2((byte) 25);
        }
        na9.a(new di1(this, context.getApplicationContext()));
        return new en2((byte) 25);
    }
}
