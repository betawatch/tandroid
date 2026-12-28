package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class LocationAvailability extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new xhi((byte) 6);
    public final int a;
    public final int b;
    public final long c;
    public final short d;
    public final h8g[] e;

    public LocationAvailability(int i, int i2, int i3, long j, h8g[] h8gVarArr) {
        this.d = i < 1000 ? (short) 0 : (short) 1000;
        this.a = i2;
        this.b = i3;
        this.c = j;
        this.e = h8gVarArr;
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
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        wwh.q(parcel, 4, 4);
        short s = this.d;
        parcel.writeInt(s);
        wwh.o(parcel, 5, this.e, i);
        int i2 = s >= 1000 ? 0 : 1;
        wwh.q(parcel, 6, 4);
        parcel.writeInt(i2);
        wwh.s(parcel, r);
    }
}
