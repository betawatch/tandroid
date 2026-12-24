package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class LocationAvailability extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new zyf((byte) 6);
    public final int a;
    public final int b;
    public final long c;
    public final short d;
    public final apd[] e;

    public LocationAvailability(int i, int i2, int i3, long j, apd[] apdVarArr) {
        this.d = i < 1000 ? (short) 0 : (short) 1000;
        this.a = i2;
        this.b = i3;
        this.c = j;
        this.e = apdVarArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationAvailability)) {
            return false;
        }
        LocationAvailability locationAvailability = (LocationAvailability) obj;
        return this.a == locationAvailability.a && this.b == locationAvailability.b && this.c == locationAvailability.c && this.d == locationAvailability.d && Arrays.equals(this.e, locationAvailability.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.d)});
    }

    public final String toString() {
        return "LocationAvailability[" + (this.d < 1000) + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        vcf.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        vcf.q(parcel, 4, 4);
        short s = this.d;
        parcel.writeInt(s);
        vcf.o(parcel, 5, this.e, i);
        int i2 = s >= 1000 ? 0 : 1;
        vcf.q(parcel, 6, 4);
        parcel.writeInt(i2);
        vcf.s(parcel, r);
    }
}
