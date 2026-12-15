package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements zv5 {
    @Override // zv5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // zv5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new xl5((byte) 24);
        }
        p39.a(new jh1(this, context.getApplicationContext()));
        return new xl5((byte) 24);
    }
}
