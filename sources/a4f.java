// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class a4f {
    public static jx9 a(byte[] bArr, Parcelable.Creator creator) {
        w1f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        jx9 jx9Var = (jx9) creator.createFromParcel(obtain);
        obtain.recycle();
        return jx9Var;
    }
}
