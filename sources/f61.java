// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class f61 implements Parcelable {
    public static final Parcelable.Creator<f61> CREATOR = new laf(15);
    public final jj a;

    public f61(jj jjVar) {
        this.a = jjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f61 a(int i) {
        x69 x69Var;
        if (i == -262) {
            x69Var = x69.b;
        } else {
            x69[] values = x69.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (eu3 eu3Var : eu3.values()) {
                        if (eu3Var.a == i) {
                            x69Var = eu3Var;
                        }
                    }
                    throw new e61(nf4.o(i, "Algorithm with COSE value ", " not supported"));
                }
                x69 x69Var2 = values[i2];
                if (x69Var2.a == i) {
                    x69Var = x69Var2;
                    break;
                }
                i2++;
            }
        }
        return new f61(x69Var);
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
        return rw6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
