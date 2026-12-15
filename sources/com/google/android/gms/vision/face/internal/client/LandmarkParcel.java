package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class LandmarkParcel extends c4 {
    public static final Parcelable.Creator<LandmarkParcel> CREATOR = new jxe((byte) 28);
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
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        o9f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o9f.s(parcel, r);
    }
}
