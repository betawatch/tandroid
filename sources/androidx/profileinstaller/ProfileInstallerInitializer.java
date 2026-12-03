package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements nt5 {
    @Override // nt5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // nt5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new lj5((byte) 24);
        }
        yz8.a(new zg1(this, context.getApplicationContext()));
        return new lj5((byte) 24);
    }
}
