// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b71 implements Parcelable {
    public static final Parcelable.Creator<b71> CREATOR = new kdi((byte) 15);
    public final tk a;

    public b71(tk tkVar) {
        this.a = tkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b71 a(int i) {
        e79 e79Var;
        if (i == -262) {
            e79Var = e79.b;
        } else {
            e79[] values = e79.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (wu3 wu3Var : wu3.values()) {
                        if (wu3Var.a == i) {
                            e79Var = wu3Var;
                        }
                    }
                    throw new a71(of4.q(i, "Algorithm with COSE value ", " not supported"));
                }
                e79 e79Var2 = values[i2];
                if (e79Var2.a == i) {
                    e79Var = e79Var2;
                    break;
                }
                i2++;
            }
        }
        return new b71(e79Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b71) && this.a.a() == ((b71) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return zo6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
