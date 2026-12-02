// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
