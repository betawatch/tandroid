package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
