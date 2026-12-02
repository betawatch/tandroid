// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fae extends c4 {
    public static final Parcelable.Creator<fae> CREATOR = new z9e((byte) 12);
    public final yle a;
    public final yle b;

    public fae(yle yleVar, yle yleVar2) {
        this.a = yleVar;
        this.b = yleVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fae)) {
            return false;
        }
        fae faeVar = (fae) obj;
        return q1f.a(this.a, faeVar.a) && q1f.a(this.b, faeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        yle yleVar = this.a;
        w4f.c(parcel, 1, yleVar == null ? null : yleVar.p());
        yle yleVar2 = this.b;
        w4f.c(parcel, 2, yleVar2 != null ? yleVar2.p() : null);
        w4f.s(parcel, r);
    }
}
