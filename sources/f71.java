// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class f71 implements Parcelable {
    public static final Parcelable.Creator<f71> CREATOR = new uff(15);
    public final ek a;

    public f71(ek ekVar) {
        this.a = ekVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f71 a(int i) {
        ib9 ib9Var;
        if (i == -262) {
            ib9Var = ib9.b;
        } else {
            ib9[] values = ib9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (xv3 xv3Var : xv3.values()) {
                        if (xv3Var.a == i) {
                            ib9Var = xv3Var;
                        }
                    }
                    throw new e71(jo4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                ib9 ib9Var2 = values[i2];
                if (ib9Var2.a == i) {
                    ib9Var = ib9Var2;
                    break;
                }
                i2++;
            }
        }
        return new f71(ib9Var);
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
        return jo4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
