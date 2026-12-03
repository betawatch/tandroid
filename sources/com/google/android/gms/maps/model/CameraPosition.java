package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class CameraPosition extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new jcd((byte) 29);
    public final LatLng a;
    public final float b;
    public final float c;
    public final float d;

    public CameraPosition(LatLng latLng, float f, float f2, float f3) {
        u2f.i(latLng, "camera target must not be null.");
        u2f.c(f2 >= 0.0f && f2 <= 90.0f, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f2));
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
        sp4 sp4Var = new sp4(this);
        sp4Var.a(this.a, "target");
        sp4Var.a(Float.valueOf(this.b), "zoom");
        sp4Var.a(Float.valueOf(this.c), "tilt");
        sp4Var.a(Float.valueOf(this.d), "bearing");
        return sp4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        v4f.q(parcel, 5, 4);
        parcel.writeFloat(this.d);
        v4f.s(parcel, r);
    }
}
