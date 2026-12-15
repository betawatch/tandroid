// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pee extends c4 {
    public static final Parcelable.Creator<pee> CREATOR = new jee((byte) 12);
    public final iqe a;
    public final iqe b;

    public pee(iqe iqeVar, iqe iqeVar2) {
        this.a = iqeVar;
        this.b = iqeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pee)) {
            return false;
        }
        pee peeVar = (pee) obj;
        return j6f.a(this.a, peeVar.a) && j6f.a(this.b, peeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        iqe iqeVar = this.a;
        o9f.c(parcel, 1, iqeVar == null ? null : iqeVar.p());
        iqe iqeVar2 = this.b;
        o9f.c(parcel, 2, iqeVar2 != null ? iqeVar2.p() : null);
        o9f.s(parcel, r);
    }
}
