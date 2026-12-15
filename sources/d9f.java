// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class d9f {
    public static k1a a(byte[] bArr, Parcelable.Creator creator) {
        z6f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        k1a k1aVar = (k1a) creator.createFromParcel(obtain);
        obtain.recycle();
        return k1aVar;
    }
}
