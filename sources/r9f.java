// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class r9f {
    public static q1a a(byte[] bArr, Parcelable.Creator creator) {
        n7f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        q1a q1aVar = (q1a) creator.createFromParcel(obtain);
        obtain.recycle();
        return q1aVar;
    }
}
