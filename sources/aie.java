// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class aie extends c4 {
    public static final Parcelable.Creator<aie> CREATOR = new uhe((byte) 12);
    public final ste a;
    public final ste b;

    public aie(ste steVar, ste steVar2) {
        this.a = steVar;
        this.b = steVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aie)) {
            return false;
        }
        aie aieVar = (aie) obj;
        return o9f.a(this.a, aieVar.a) && o9f.a(this.b, aieVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ste steVar = this.a;
        ucf.c(parcel, 1, steVar == null ? null : steVar.p());
        ste steVar2 = this.b;
        ucf.c(parcel, 2, steVar2 != null ? steVar2.p() : null);
        ucf.s(parcel, r);
    }
}
