// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
