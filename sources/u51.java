// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class u51 implements Parcelable {
    public static final Parcelable.Creator<u51> CREATOR = new q7f(15);
    public final jj a;

    public u51(jj jjVar) {
        this.a = jjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static u51 a(int i) {
        n49 n49Var;
        if (i == -262) {
            n49Var = n49.b;
        } else {
            n49[] values = n49.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (gt3 gt3Var : gt3.values()) {
                        if (gt3Var.a == i) {
                            n49Var = gt3Var;
                        }
                    }
                    throw new t51(me4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                n49 n49Var2 = values[i2];
                if (n49Var2.a == i) {
                    n49Var = n49Var2;
                    break;
                }
                i2++;
            }
        }
        return new u51(n49Var);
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
        return me4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
