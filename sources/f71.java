// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class f71 implements Parcelable {
    public static final Parcelable.Creator<f71> CREATOR = new iff(15);
    public final ek a;

    public f71(ek ekVar) {
        this.a = ekVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f71 a(int i) {
        eb9 eb9Var;
        if (i == -262) {
            eb9Var = eb9.b;
        } else {
            eb9[] values = eb9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (uv3 uv3Var : uv3.values()) {
                        if (uv3Var.a == i) {
                            eb9Var = uv3Var;
                        }
                    }
                    throw new e71(go4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                eb9 eb9Var2 = values[i2];
                if (eb9Var2.a == i) {
                    eb9Var = eb9Var2;
                    break;
                }
                i2++;
            }
        }
        return new f71(eb9Var);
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
        return go4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
