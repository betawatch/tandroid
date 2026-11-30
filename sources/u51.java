// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class u51 implements Parcelable {
    public static final Parcelable.Creator<u51> CREATOR = new i9f(15);
    public final kj a;

    public u51(kj kjVar) {
        this.a = kjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static u51 a(int i) {
        t59 t59Var;
        if (i == -262) {
            t59Var = t59.b;
        } else {
            t59[] values = t59.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (kt3 kt3Var : kt3.values()) {
                        if (kt3Var.a == i) {
                            t59Var = kt3Var;
                        }
                    }
                    throw new t51(se4.o(i, "Algorithm with COSE value ", " not supported"));
                }
                t59 t59Var2 = values[i2];
                if (t59Var2.a == i) {
                    t59Var = t59Var2;
                    break;
                }
                i2++;
            }
        }
        return new u51(t59Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof u51) && this.a.a() == ((u51) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return uv6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
