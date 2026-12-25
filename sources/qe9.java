// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qe9 extends c4 {
    public static final Parcelable.Creator<qe9> CREATOR = new jwd((byte) 28);
    public final te9 a;
    public final u81 b;

    public qe9(String str, int i) {
        rjf.h(str);
        try {
            this.a = te9.a(str);
            try {
                this.b = u81.a(i);
            } catch (t81 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (se9 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qe9)) {
            return false;
        }
        qe9 qe9Var = (qe9) obj;
        return this.a.equals(qe9Var.a) && this.b.equals(qe9Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return y50.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        this.a.getClass();
        nlf.l(parcel, 2, "public-key");
        nlf.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        nlf.s(parcel, r);
    }
}
