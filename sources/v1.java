// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                fce.b("superState must be null");
                return null;
            case 1:
                return new t89(parcel, classLoader);
            case 2:
                return new lw9(parcel, classLoader);
            case 3:
                return new l4f(parcel, classLoader);
            default:
                return new crf(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w1[i];
            case 1:
                return new t89[i];
            case 2:
                return new lw9[i];
            case 3:
                return new l4f[i];
            default:
                return new crf[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w1.b;
                }
                fce.b("superState must be null");
                return null;
            case 1:
                return new t89(parcel, null);
            case 2:
                return new lw9(parcel, null);
            case 3:
                return new l4f(parcel, null);
            default:
                return new crf(parcel, null);
        }
    }
}
