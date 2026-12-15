// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f71 implements Parcelable {
    public static final Parcelable.Creator<f71> CREATOR = new sff(15);
    public final ek a;

    public f71(ek ekVar) {
        this.a = ekVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f71 a(int i) {
        hb9 hb9Var;
        if (i == -262) {
            hb9Var = hb9.b;
        } else {
            hb9[] values = hb9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (wv3 wv3Var : wv3.values()) {
                        if (wv3Var.a == i) {
                            hb9Var = wv3Var;
                        }
                    }
                    throw new e71(io4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                hb9 hb9Var2 = values[i2];
                if (hb9Var2.a == i) {
                    hb9Var = hb9Var2;
                    break;
                }
                i2++;
            }
        }
        return new f71(hb9Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f71) && this.a.a() == ((f71) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return io4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
