// default package

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class b9e {
    public static final /* synthetic */ int a = 0;

    static {
        b9e.class.getClassLoader();
    }

    public static Parcelable a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
