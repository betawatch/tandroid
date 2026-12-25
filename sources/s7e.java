// default package

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class s7e {
    public static final /* synthetic */ int a = 0;

    static {
        s7e.class.getClassLoader();
    }

    public static Parcelable a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
