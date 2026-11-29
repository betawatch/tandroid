// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t61 implements Parcelable {
    public static final Parcelable.Creator<t61> CREATOR = new c8f(15);
    public final kk a;

    public t61(kk kkVar) {
        this.a = kkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static t61 a(int i) {
        u49 u49Var;
        if (i == -262) {
            u49Var = u49.b;
        } else {
            u49[] values = u49.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (fu3 fu3Var : fu3.values()) {
                        if (fu3Var.a == i) {
                            u49Var = fu3Var;
                        }
                    }
                    throw new s61(te4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                u49 u49Var2 = values[i2];
                if (u49Var2.a == i) {
                    u49Var = u49Var2;
                    break;
                }
                i2++;
            }
        }
        return new t61(u49Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof t61) && this.a.a() == ((t61) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return te4.y("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
