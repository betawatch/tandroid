// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nee extends c4 {
    public static final Parcelable.Creator<nee> CREATOR = new hee((byte) 12);
    public final gqe a;
    public final gqe b;

    public nee(gqe gqeVar, gqe gqeVar2) {
        this.a = gqeVar;
        this.b = gqeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nee)) {
            return false;
        }
        nee neeVar = (nee) obj;
        return h6f.a(this.a, neeVar.a) && h6f.a(this.b, neeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        gqe gqeVar = this.a;
        m9f.c(parcel, 1, gqeVar == null ? null : gqeVar.p());
        gqe gqeVar2 = this.b;
        m9f.c(parcel, 2, gqeVar2 != null ? gqeVar2.p() : null);
        m9f.s(parcel, r);
    }
}
