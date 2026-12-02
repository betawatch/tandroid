package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements mt5 {
    @Override // mt5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // mt5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new kj5((byte) 24);
        }
        xz8.a(new yg1(this, context.getApplicationContext()));
        return new kj5((byte) 24);
    }
}
