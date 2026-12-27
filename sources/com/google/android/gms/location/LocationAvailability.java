package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class LocationAvailability extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new bqh((byte) 6);
    public final int a;
    public final int b;
    public final long c;
    public final short d;
    public final lgf[] e;

    public LocationAvailability(int i, int i2, int i3, long j, lgf[] lgfVarArr) {
        this.d = i < 1000 ? (short) 0 : (short) 1000;
        this.a = i2;
        this.b = i3;
        this.c = j;
        this.e = lgfVarArr;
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
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        s4h.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        s4h.q(parcel, 4, 4);
        short s = this.d;
        parcel.writeInt(s);
        s4h.o(parcel, 5, this.e, i);
        int i2 = s >= 1000 ? 0 : 1;
        s4h.q(parcel, 6, 4);
        parcel.writeInt(i2);
        s4h.s(parcel, r);
    }
}
