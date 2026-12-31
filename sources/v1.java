// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                une.b("superState must be null");
                return null;
            case 1:
                return new lc9(parcel, classLoader);
            case 2:
                return new v0a(parcel, classLoader);
            case 3:
                return new h4f(parcel, classLoader);
            default:
                return new drf(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new lc9[i];
            case 2:
                return new v0a[i];
            case 3:
                return new h4f[i];
            default:
                return new drf[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                une.b("superState must be null");
                return null;
            case 1:
                return new lc9(parcel, null);
            case 2:
                return new v0a(parcel, null);
            case 3:
                return new h4f(parcel, null);
            default:
                return new drf(parcel, null);
        }
    }
}
