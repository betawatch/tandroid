// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                rfe.b("superState must be null");
                return null;
            case 1:
                return new wh9(parcel, classLoader);
            case 2:
                return new u6a(parcel, classLoader);
            case 3:
                return new lve(parcel, classLoader);
            default:
                return new zif(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new wh9[i];
            case 2:
                return new u6a[i];
            case 3:
                return new lve[i];
            default:
                return new zif[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                rfe.b("superState must be null");
                return null;
            case 1:
                return new wh9(parcel, null);
            case 2:
                return new u6a(parcel, null);
            case 3:
                return new lve(parcel, null);
            default:
                return new zif(parcel, null);
        }
    }
}
