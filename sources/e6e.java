// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class e6e extends bcd implements wie {
    public final b0e Z(ix7 ix7Var, oze ozeVar) {
        b0e b0eVar;
        Parcel R = R();
        int i = utd.a;
        R.writeStrongBinder(ix7Var);
        R.writeInt(1);
        ozeVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            b0eVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            b0eVar = queryLocalInterface instanceof b0e ? (b0e) queryLocalInterface : new b0e(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
        }
        T.recycle();
        return b0eVar;
    }
}
