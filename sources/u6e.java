// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class u6e extends jud implements ece {
    public static ece asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        return queryLocalInterface instanceof ece ? (ece) queryLocalInterface : new o0e(iBinder);
    }
}
