package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements kw5 {
    @Override // kw5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // kw5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new ach();
        }
        v49.a(new rh1(this, context.getApplicationContext()));
        return new ach();
    }
}
