// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class r61 implements Parcelable {
    public static final Parcelable.Creator<r61> CREATOR = new kbf(15);
    public final rj a;

    public r61(rj rjVar) {
        this.a = rjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static r61 a(int i) {
        o79 o79Var;
        if (i == -262) {
            o79Var = o79.b;
        } else {
            o79[] values = o79.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (yu3 yu3Var : yu3.values()) {
                        if (yu3Var.a == i) {
                            o79Var = yu3Var;
                        }
                    }
                    throw new q61(ig4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                o79 o79Var2 = values[i2];
                if (o79Var2.a == i) {
                    o79Var = o79Var2;
                    break;
                }
                i2++;
            }
        }
        return new r61(o79Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof r61) && this.a.a() == ((r61) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ig4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
