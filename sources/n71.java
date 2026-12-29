// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n71 implements Parcelable {
    public static final Parcelable.Creator<n71> CREATOR = new w5i((byte) 15);
    public final rk a;

    public n71(rk rkVar) {
        this.a = rkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static n71 a(int i) {
        mc9 mc9Var;
        if (i == -262) {
            mc9Var = mc9.b;
        } else {
            mc9[] values = mc9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (mw3 mw3Var : mw3.values()) {
                        if (mw3Var.a == i) {
                            mc9Var = mw3Var;
                        }
                    }
                    throw new m71(sh4.p(i, "Algorithm with COSE value ", " not supported"));
                }
                mc9 mc9Var2 = values[i2];
                if (mc9Var2.a == i) {
                    mc9Var = mc9Var2;
                    break;
                }
                i2++;
            }
        }
        return new n71(mc9Var);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof n71) && this.a.a() == ((n71) obj).a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return zt6.o("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.a), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.a());
    }
}
