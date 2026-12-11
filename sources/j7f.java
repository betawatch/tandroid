// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class j7f {
    public static e0a a(byte[] bArr, Parcelable.Creator creator) {
        f5f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        e0a e0aVar = (e0a) creator.createFromParcel(obtain);
        obtain.recycle();
        return e0aVar;
    }
}
