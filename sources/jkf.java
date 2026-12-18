// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class jkf {
    public static c9a a(byte[] bArr, Parcelable.Creator creator) {
        mif.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        c9a c9aVar = (c9a) creator.createFromParcel(obtain);
        obtain.recycle();
        return c9aVar;
    }
}
