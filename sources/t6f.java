// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class t6f {
    public static hz9 a(byte[] bArr, Parcelable.Creator creator) {
        n4f.h(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        hz9 hz9Var = (hz9) creator.createFromParcel(obtain);
        obtain.recycle();
        return hz9Var;
    }
}
