package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class CameraPosition extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new mbf((byte) 29);
    public final LatLng a;
    public final float b;
    public final float c;
    public final float d;

    public CameraPosition(LatLng latLng, float f, float f2, float f3) {
        t2h.i(latLng, "camera target must not be null.");
        t2h.c(f2 >= 0.0f && f2 <= 90.0f, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f2));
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
        ts4 ts4Var = new ts4(this);
        ts4Var.d(this.a, "target");
        ts4Var.d(Float.valueOf(this.b), "zoom");
        ts4Var.d(Float.valueOf(this.c), "tilt");
        ts4Var.d(Float.valueOf(this.d), "bearing");
        return ts4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        s4h.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        s4h.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        s4h.q(parcel, 5, 4);
        parcel.writeFloat(this.d);
        s4h.s(parcel, r);
    }
}
