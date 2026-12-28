// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                vce.b("superState must be null");
                return null;
            case 1:
                return new eg9(parcel, classLoader);
            case 2:
                return new z4a(parcel, classLoader);
            case 3:
                return new kse(parcel, classLoader);
            default:
                return new cff(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new eg9[i];
            case 2:
                return new z4a[i];
            case 3:
                return new kse[i];
            default:
                return new cff[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                vce.b("superState must be null");
                return null;
            case 1:
                return new eg9(parcel, null);
            case 2:
                return new z4a(parcel, null);
            case 3:
                return new kse(parcel, null);
            default:
                return new cff(parcel, null);
        }
    }
}
