// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class v2f {
    public static hw9 a(byte[] bArr, Parcelable.Creator creator) {
        r0f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        hw9 hw9Var = (hw9) creator.createFromParcel(obtain);
        obtain.recycle();
        return hw9Var;
    }
}
