// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class s61 implements Parcelable {
    public static final Parcelable.Creator<s61> CREATOR = new zcf(15);
    public final sj a;

    public s61(sj sjVar) {
        this.a = sjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static s61 a(int i) {
        y89 y89Var;
        if (i == -262) {
            y89Var = y89.b;
        } else {
            y89[] values = y89.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (av3 av3Var : av3.values()) {
                        if (av3Var.a == i) {
                            y89Var = av3Var;
                        }
                    }
                    throw new r61(tg4.o(i, "Algorithm with COSE value ", " not supported"));
                }
                y89 y89Var2 = values[i2];
                if (y89Var2.a == i) {
                    y89Var = y89Var2;
                    break;
                }
                i2++;
            }
        }
        return new s61(y89Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s61) && this.a.a() == ((s61) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return wx6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
