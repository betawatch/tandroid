package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class LatLngBounds extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new u2e(29);
    public final LatLng a;
    public final LatLng b;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        r4f.i(latLng, "southwest must not be null.");
        r4f.i(latLng2, "northeast must not be null.");
        double d = latLng2.a;
        double d2 = latLng.a;
        r4f.c(d >= d2, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d2), Double.valueOf(d));
        this.a = latLng;
        this.b = latLng2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.a.equals(latLngBounds.a) && this.b.equals(latLngBounds.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        et4 et4Var = new et4(this);
        et4Var.d(this.a, "southwest");
        et4Var.d(this.b, "northeast");
        return et4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.k(parcel, 3, this.b, i);
        u6f.s(parcel, r);
    }
}
