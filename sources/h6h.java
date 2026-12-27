// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class h6h {
    public static iaa a(byte[] bArr, Parcelable.Creator creator) {
        g4h.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        iaa iaaVar = (iaa) creator.createFromParcel(obtain);
        obtain.recycle();
        return iaaVar;
    }
}
