// default package

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public final class rgf implements IInterface {
    public final IBinder a;

    public rgf(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
