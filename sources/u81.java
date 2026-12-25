// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u81 implements Parcelable {
    public static final Parcelable.Creator<u81> CREATOR = new grf((byte) 15);
    public final fl a;

    public u81(fl flVar) {
        this.a = flVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static u81 a(int i) {
        zi9 zi9Var;
        if (i == -262) {
            zi9Var = zi9.b;
        } else {
            zi9[] values = zi9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (qz3 qz3Var : qz3.values()) {
                        if (qz3Var.a == i) {
                            zi9Var = qz3Var;
                        }
                    }
                    throw new t81(pl4.p(i, "Algorithm with COSE value ", " not supported"));
                }
                zi9 zi9Var2 = values[i2];
                if (zi9Var2.a == i) {
                    zi9Var = zi9Var2;
                    break;
                }
                i2++;
            }
        }
        return new u81(zi9Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof u81) && this.a.a() == ((u81) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jz6.n("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
