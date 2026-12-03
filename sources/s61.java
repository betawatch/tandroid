// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class s61 implements Parcelable {
    public static final Parcelable.Creator<s61> CREATOR = new kbf(15);
    public final sj a;

    public s61(sj sjVar) {
        this.a = sjVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static s61 a(int i) {
        p79 p79Var;
        if (i == -262) {
            p79Var = p79.b;
        } else {
            p79[] values = p79.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (zu3 zu3Var : zu3.values()) {
                        if (zu3Var.a == i) {
                            p79Var = zu3Var;
                        }
                    }
                    throw new r61(en4.n(i, "Algorithm with COSE value ", " not supported"));
                }
                p79 p79Var2 = values[i2];
                if (p79Var2.a == i) {
                    p79Var = p79Var2;
                    break;
                }
                i2++;
            }
        }
        return new s61(p79Var);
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
        return en4.x("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
