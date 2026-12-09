// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class aod extends c4 {
    public static final Parcelable.Creator<aod> CREATOR = new ind(6);
    public final lnd a;
    public final lnd b;

    public aod(lnd lndVar, lnd lndVar2) {
        this.a = lndVar;
        this.b = lndVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aod)) {
            return false;
        }
        aod aodVar = (aod) obj;
        return bf1.d(this.a, aodVar.a) && bf1.d(this.b, aodVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.k(parcel, 3, this.b, i);
        r7f.s(parcel, r);
    }
}
