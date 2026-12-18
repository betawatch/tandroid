// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                wzb.b("superState must be null");
                return null;
            case 1:
                return new wn9(parcel, classLoader);
            case 2:
                return new nda(parcel, classLoader);
            case 3:
                return new bgc(parcel, classLoader);
            default:
                return new y2d(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new wn9[i];
            case 2:
                return new nda[i];
            case 3:
                return new bgc[i];
            default:
                return new y2d[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                wzb.b("superState must be null");
                return null;
            case 1:
                return new wn9(parcel, null);
            case 2:
                return new nda(parcel, null);
            case 3:
                return new bgc(parcel, null);
            default:
                return new y2d(parcel, null);
        }
    }
}
