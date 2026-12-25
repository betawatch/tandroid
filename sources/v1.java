// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v1 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ v1(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return w1.b;
                }
                qac.g("superState must be null");
                return null;
            case 1:
                return new po9(parcel, classLoader);
            case 2:
                return new cea(parcel, classLoader);
            case 3:
                return new xgc(parcel, classLoader);
            default:
                return new x3d(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new po9[i];
            case 2:
                return new cea[i];
            case 3:
                return new xgc[i];
            default:
                return new x3d[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                qac.g("superState must be null");
                return null;
            case 1:
                return new po9(parcel, null);
            case 2:
                return new cea(parcel, null);
            case 3:
                return new xgc(parcel, null);
            default:
                return new x3d(parcel, null);
        }
    }
}
