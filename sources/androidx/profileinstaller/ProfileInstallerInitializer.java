package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements ev5 {
    @Override // ev5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // ev5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new cl5((byte) 24);
        }
        m29.a(new gh1(this, context.getApplicationContext()));
        return new cl5((byte) 24);
    }
}
