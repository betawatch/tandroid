// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class f61 implements Parcelable {
    public static final Parcelable.Creator<f61> CREATOR = new kaf(15);
    public final jj a;

    public f61(jj jjVar) {
        this.a = jjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f61 a(int i) {
        v69 v69Var;
        if (i == -262) {
            v69Var = v69.b;
        } else {
            v69[] values = v69.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (fu3 fu3Var : fu3.values()) {
                        if (fu3Var.a == i) {
                            v69Var = fu3Var;
                        }
                    }
                    throw new e61(of4.o(i, "Algorithm with COSE value ", " not supported"));
                }
                v69 v69Var2 = values[i2];
                if (v69Var2.a == i) {
                    v69Var = v69Var2;
                    break;
                }
                i2++;
            }
        }
        return new f61(v69Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f61) && this.a.a() == ((f61) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return sw6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
