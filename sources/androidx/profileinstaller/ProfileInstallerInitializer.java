package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements at5 {
    @Override // at5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // at5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new qci((byte) 25);
        }
        pz8.a(new ch1(this, context.getApplicationContext()));
        return new qci((byte) 25);
    }
}
