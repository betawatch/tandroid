package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements rq5 {
    @Override // rq5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // rq5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new og5((byte) 24);
        }
        tw8.a(new zf1(this, context.getApplicationContext()));
        return new og5((byte) 24);
    }
}
