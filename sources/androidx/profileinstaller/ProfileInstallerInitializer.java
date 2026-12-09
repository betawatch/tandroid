package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements fv5 {
    @Override // fv5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // fv5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new dl5((byte) 24);
        }
        x29.a(new ih1(this, context.getApplicationContext()));
        return new dl5((byte) 24);
    }
}
