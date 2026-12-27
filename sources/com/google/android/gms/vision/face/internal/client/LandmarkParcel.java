package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class LandmarkParcel extends c4 {
    public static final Parcelable.Creator<LandmarkParcel> CREATOR = new ltg((byte) 28);
    public final int a;
    public final float b;
    public final float c;
    public final int d;

    public LandmarkParcel(int i, float f, float f2, int i2) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        g6h.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        g6h.s(parcel, r);
    }
}
