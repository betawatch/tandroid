// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c71 implements Parcelable {
    public static final Parcelable.Creator<c71> CREATOR = new ydf(15);
    public final ek a;

    public c71(ek ekVar) {
        this.a = ekVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c71 a(int i) {
        ma9 ma9Var;
        if (i == -262) {
            ma9Var = ma9.b;
        } else {
            ma9[] values = ma9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (iv3 iv3Var : iv3.values()) {
                        if (iv3Var.a == i) {
                            ma9Var = iv3Var;
                        }
                    }
                    throw new b71(bh4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                ma9 ma9Var2 = values[i2];
                if (ma9Var2.a == i) {
                    ma9Var = ma9Var2;
                    break;
                }
                i2++;
            }
        }
        return new c71(ma9Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c71) && this.a.a() == ((c71) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return bh4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
