package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements ut5 {
    @Override // ut5
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // ut5
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new tj5((byte) 24);
        }
        f19.a(new yg1(this, context.getApplicationContext()));
        return new tj5((byte) 24);
    }
}
