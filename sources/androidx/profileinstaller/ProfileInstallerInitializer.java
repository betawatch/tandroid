package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements ss5 {
    @Override // ss5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // ss5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new qi5((byte) 24);
        }
        fz8.a(new lg1(this, context.getApplicationContext()));
        return new qi5((byte) 24);
    }
}
