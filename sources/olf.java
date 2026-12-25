// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class olf {
    public static q9a a(byte[] bArr, Parcelable.Creator creator) {
        rjf.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        q9a q9aVar = (q9a) creator.createFromParcel(obtain);
        obtain.recycle();
        return q9aVar;
    }
}
