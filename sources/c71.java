// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class c71 implements Parcelable {
    public static final Parcelable.Creator<c71> CREATOR = new fjf(15);
    public final ek a;

    public c71(ek ekVar) {
        this.a = ekVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c71 a(int i) {
        gd9 gd9Var;
        if (i == -262) {
            gd9Var = gd9.b;
        } else {
            gd9[] values = gd9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (yv3 yv3Var : yv3.values()) {
                        if (yv3Var.a == i) {
                            gd9Var = yv3Var;
                        }
                    }
                    throw new b71(ho4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                gd9 gd9Var2 = values[i2];
                if (gd9Var2.a == i) {
                    gd9Var = gd9Var2;
                    break;
                }
                i2++;
            }
        }
        return new c71(gd9Var);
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
        return ho4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
