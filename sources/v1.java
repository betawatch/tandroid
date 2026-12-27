// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                ujd.b("superState must be null");
                return null;
            case 1:
                return new ko9(parcel, classLoader);
            case 2:
                return new vda(parcel, classLoader);
            case 3:
                return new yzd(parcel, classLoader);
            default:
                return new zme(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new ko9[i];
            case 2:
                return new vda[i];
            case 3:
                return new yzd[i];
            default:
                return new zme[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                ujd.b("superState must be null");
                return null;
            case 1:
                return new ko9(parcel, null);
            case 2:
                return new vda(parcel, null);
            case 3:
                return new yzd(parcel, null);
            default:
                return new zme(parcel, null);
        }
    }
}
