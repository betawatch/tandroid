// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                w5c.h("superState must be null");
                return null;
            case 1:
                return new pp9(parcel, classLoader);
            case 2:
                return new cfa(parcel, classLoader);
            case 3:
                return new hic(parcel, classLoader);
            default:
                return new i5d(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new pp9[i];
            case 2:
                return new cfa[i];
            case 3:
                return new hic[i];
            default:
                return new i5d[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                w5c.h("superState must be null");
                return null;
            case 1:
                return new pp9(parcel, null);
            case 2:
                return new cfa(parcel, null);
            case 3:
                return new hic(parcel, null);
            default:
                return new i5d(parcel, null);
        }
    }
}
