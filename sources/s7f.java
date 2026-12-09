// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class s7f {
    public static n0a a(byte[] bArr, Parcelable.Creator creator) {
        o5f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        n0a n0aVar = (n0a) creator.createFromParcel(obtain);
        obtain.recycle();
        return n0aVar;
    }
}
