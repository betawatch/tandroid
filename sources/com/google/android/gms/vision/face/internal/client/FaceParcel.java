package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class FaceParcel extends c4 {
    public static final Parcelable.Creator<FaceParcel> CREATOR = new z8e((byte) 21);
    public final txd[] H;
    public final float I;
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float h;
    public final float n;
    public final float r;
    public final LandmarkParcel[] s;
    public final float w;
    public final float x;
    public final float y;

    public FaceParcel(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, LandmarkParcel[] landmarkParcelArr, float f7, float f8, float f9) {
        this(i, i2, f, f2, f3, f4, f5, f6, 0.0f, landmarkParcelArr, f7, f8, f9, new txd[0], -1.0f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        umf.q(parcel, 4, 4);
        parcel.writeFloat(this.d);
        umf.q(parcel, 5, 4);
        parcel.writeFloat(this.e);
        umf.q(parcel, 6, 4);
        parcel.writeFloat(this.f);
        umf.q(parcel, 7, 4);
        parcel.writeFloat(this.h);
        umf.q(parcel, 8, 4);
        parcel.writeFloat(this.n);
        umf.o(parcel, 9, this.s, i);
        umf.q(parcel, 10, 4);
        parcel.writeFloat(this.w);
        umf.q(parcel, 11, 4);
        parcel.writeFloat(this.x);
        umf.q(parcel, 12, 4);
        parcel.writeFloat(this.y);
        umf.o(parcel, 13, this.H, i);
        umf.q(parcel, 14, 4);
        parcel.writeFloat(this.r);
        umf.q(parcel, 15, 4);
        parcel.writeFloat(this.I);
        umf.s(parcel, r);
    }

    public FaceParcel(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, LandmarkParcel[] landmarkParcelArr, float f8, float f9, float f10, txd[] txdVarArr, float f11) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.h = f5;
        this.n = f6;
        this.r = f7;
        this.s = landmarkParcelArr;
        this.w = f8;
        this.x = f9;
        this.y = f10;
        this.H = txdVarArr;
        this.I = f11;
    }
}
