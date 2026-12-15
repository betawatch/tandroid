// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ipd extends c4 {
    public static final Parcelable.Creator<ipd> CREATOR = new fpd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public ipd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ipd)) {
            return false;
        }
        ipd ipdVar = (ipd) obj;
        return this.a == ipdVar.a && this.b == ipdVar.b && this.c == ipdVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        o9f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        o9f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        o9f.s(parcel, r);
    }
}
