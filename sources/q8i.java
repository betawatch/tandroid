// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class q8i {
    public static ow9 a(byte[] bArr, Parcelable.Creator creator) {
        z6i.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        ow9 ow9Var = (ow9) creator.createFromParcel(obtain);
        obtain.recycle();
        return ow9Var;
    }
}
