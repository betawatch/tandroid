// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m71 implements Parcelable {
    public static final Parcelable.Creator<m71> CREATOR = new d2i((byte) 15);
    public final rk a;

    public m71(rk rkVar) {
        this.a = rkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static m71 a(int i) {
        ta9 ta9Var;
        if (i == -262) {
            ta9Var = ta9.b;
        } else {
            ta9[] values = ta9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (lw3 lw3Var : lw3.values()) {
                        if (lw3Var.a == i) {
                            ta9Var = lw3Var;
                        }
                    }
                    throw new l71(rh4.p(i, "Algorithm with COSE value ", " not supported"));
                }
                ta9 ta9Var2 = values[i2];
                if (ta9Var2.a == i) {
                    ta9Var = ta9Var2;
                    break;
                }
                i2++;
            }
        }
        return new m71(ta9Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof m71) && this.a.a() == ((m71) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ss6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
