package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class CameraPosition extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new b9d((byte) 29);
    public final LatLng a;
    public final float b;
    public final float c;
    public final float d;

    public CameraPosition(LatLng latLng, float f, float f2, float f3) {
        hze.i(latLng, "camera target must not be null.");
        hze.c(f2 >= 0.0f && f2 <= 90.0f, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f2));
        this.a = latLng;
        this.b = f;
        this.c = f2 + 0.0f;
        this.d = (((double) f3) <= 0.0d ? (f3 % 360.0f) + 360.0f : f3) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.a.equals(cameraPosition.a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(cameraPosition.b) && Float.floatToIntBits(this.c) == Float.floatToIntBits(cameraPosition.c) && Float.floatToIntBits(this.d) == Float.floatToIntBits(cameraPosition.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Float.valueOf(this.c), Float.valueOf(this.d)});
    }

    public final String toString() {
        do4 do4Var = new do4(this);
        do4Var.a(this.a, "target");
        do4Var.a(Float.valueOf(this.b), "zoom");
        do4Var.a(Float.valueOf(this.c), "tilt");
        do4Var.a(Float.valueOf(this.d), "bearing");
        return do4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        m1f.q(parcel, 5, 4);
        parcel.writeFloat(this.d);
        m1f.s(parcel, r);
    }
}
