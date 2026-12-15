// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class p9f {
    public static o1a a(byte[] bArr, Parcelable.Creator creator) {
        l7f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        o1a o1aVar = (o1a) creator.createFromParcel(obtain);
        obtain.recycle();
        return o1aVar;
    }
}
