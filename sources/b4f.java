// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class b4f {
    public static kx9 a(byte[] bArr, Parcelable.Creator creator) {
        x1f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        kx9 kx9Var = (kx9) creator.createFromParcel(obtain);
        obtain.recycle();
        return kx9Var;
    }
}
