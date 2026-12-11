// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c71 implements Parcelable {
    public static final Parcelable.Creator<c71> CREATOR = new qdf(15);
    public final dk a;

    public c71(dk dkVar) {
        this.a = dkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c71 a(int i) {
        da9 da9Var;
        if (i == -262) {
            da9Var = da9.b;
        } else {
            da9[] values = da9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (gv3 gv3Var : gv3.values()) {
                        if (gv3Var.a == i) {
                            da9Var = gv3Var;
                        }
                    }
                    throw new b71(ah4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                da9 da9Var2 = values[i2];
                if (da9Var2.a == i) {
                    da9Var = da9Var2;
                    break;
                }
                i2++;
            }
        }
        return new c71(da9Var);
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
        return ah4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
