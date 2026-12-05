// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sif extends bcd implements xif {
    public final qif Z(ix7 ix7Var, fjf fjfVar) {
        qif qifVar;
        Parcel R = R();
        int i = utd.a;
        R.writeStrongBinder(ix7Var);
        R.writeInt(1);
        fjfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            qifVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            qifVar = queryLocalInterface instanceof qif ? (qif) queryLocalInterface : new qif(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
        }
        T.recycle();
        return qifVar;
    }
}
