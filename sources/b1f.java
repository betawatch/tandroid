// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class b1f {
    public static zu9 a(byte[] bArr, Parcelable.Creator creator) {
        vye.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        zu9 zu9Var = (zu9) creator.createFromParcel(obtain);
        obtain.recycle();
        return zu9Var;
    }
}
