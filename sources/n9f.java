// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class n9f {
    public static n1a a(byte[] bArr, Parcelable.Creator creator) {
        j7f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        n1a n1aVar = (n1a) creator.createFromParcel(obtain);
        obtain.recycle();
        return n1aVar;
    }
}
