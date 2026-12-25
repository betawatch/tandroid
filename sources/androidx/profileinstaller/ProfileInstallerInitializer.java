package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements c26 {
    @Override // c26
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // c26
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new fo2((byte) 25);
        }
        db9.a(new zi1(this, context.getApplicationContext()));
        return new fo2((byte) 25);
    }
}
