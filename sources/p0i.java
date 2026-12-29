// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class p0i {
    public static m2a a(byte[] bArr, Parcelable.Creator creator) {
        ryh.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        m2a m2aVar = (m2a) creator.createFromParcel(obtain);
        obtain.recycle();
        return m2aVar;
    }
}
