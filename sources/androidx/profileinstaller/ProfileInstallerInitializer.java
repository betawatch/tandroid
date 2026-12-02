package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements rs5 {
    @Override // rs5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // rs5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new pi5((byte) 24);
        }
        gz8.a(new lg1(this, context.getApplicationContext()));
        return new pi5((byte) 24);
    }
}
