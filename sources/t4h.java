// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class t4h {
    public static j9a a(byte[] bArr, Parcelable.Creator creator) {
        t2h.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        j9a j9aVar = (j9a) creator.createFromParcel(obtain);
        obtain.recycle();
        return j9aVar;
    }
}
