package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class FaceParcel extends c4 {
    public static final Parcelable.Creator<FaceParcel> CREATOR = new wnd((byte) 21);
    public final kcd[] E;
    public final float F;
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
        this(i, i2, f, f2, f3, f4, f5, f6, 0.0f, landmarkParcelArr, f7, f8, f9, new kcd[0], -1.0f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        a1f.q(parcel, 4, 4);
        parcel.writeFloat(this.d);
        a1f.q(parcel, 5, 4);
        parcel.writeFloat(this.e);
        a1f.q(parcel, 6, 4);
        parcel.writeFloat(this.f);
        a1f.q(parcel, 7, 4);
        parcel.writeFloat(this.h);
        a1f.q(parcel, 8, 4);
        parcel.writeFloat(this.n);
        a1f.o(parcel, 9, this.s, i);
        a1f.q(parcel, 10, 4);
        parcel.writeFloat(this.w);
        a1f.q(parcel, 11, 4);
        parcel.writeFloat(this.x);
        a1f.q(parcel, 12, 4);
        parcel.writeFloat(this.y);
        a1f.o(parcel, 13, this.E, i);
        a1f.q(parcel, 14, 4);
        parcel.writeFloat(this.r);
        a1f.q(parcel, 15, 4);
        parcel.writeFloat(this.F);
        a1f.s(parcel, r);
    }

    public FaceParcel(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, LandmarkParcel[] landmarkParcelArr, float f8, float f9, float f10, kcd[] kcdVarArr, float f11) {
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
        this.E = kcdVarArr;
        this.F = f11;
    }
}
