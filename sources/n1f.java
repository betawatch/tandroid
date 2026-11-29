// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class n1f {
    public static jv9 a(byte[] bArr, Parcelable.Creator creator) {
        hze.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        jv9 jv9Var = (jv9) creator.createFromParcel(obtain);
        obtain.recycle();
        return jv9Var;
    }
}
