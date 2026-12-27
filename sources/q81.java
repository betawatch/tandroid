// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q81 implements Parcelable {
    public static final Parcelable.Creator<q81> CREATOR = new vbh((byte) 15);
    public final el a;

    public q81(el elVar) {
        this.a = elVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static q81 a(int i) {
        uj9 uj9Var;
        if (i == -262) {
            uj9Var = uj9.b;
        } else {
            uj9[] values = uj9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (mz3 mz3Var : mz3.values()) {
                        if (mz3Var.a == i) {
                            uj9Var = mz3Var;
                        }
                    }
                    throw new p81(kl4.p(i, "Algorithm with COSE value ", " not supported"));
                }
                uj9 uj9Var2 = values[i2];
                if (uj9Var2.a == i) {
                    uj9Var = uj9Var2;
                    break;
                }
                i2++;
            }
        }
        return new q81(uj9Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q81) && this.a.a() == ((q81) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return qz6.n("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
