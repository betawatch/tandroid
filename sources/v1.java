// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                dld.b("superState must be null");
                return null;
            case 1:
                return new jp9(parcel, classLoader);
            case 2:
                return new uea(parcel, classLoader);
            case 3:
                return new k1e(parcel, classLoader);
            default:
                return new ooe(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new jp9[i];
            case 2:
                return new uea[i];
            case 3:
                return new k1e[i];
            default:
                return new ooe[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                dld.b("superState must be null");
                return null;
            case 1:
                return new jp9(parcel, null);
            case 2:
                return new uea(parcel, null);
            case 3:
                return new k1e(parcel, null);
            default:
                return new ooe(parcel, null);
        }
    }
}
