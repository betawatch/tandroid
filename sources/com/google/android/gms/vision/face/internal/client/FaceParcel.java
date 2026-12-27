package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class FaceParcel extends c4 {
    public static final Parcelable.Creator<FaceParcel> CREATOR = new rqf((byte) 21);
    public final lff[] H;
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
        this(i, i2, f, f2, f3, f4, f5, f6, 0.0f, landmarkParcelArr, f7, f8, f9, new lff[0], -1.0f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        s4h.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        s4h.q(parcel, 4, 4);
        parcel.writeFloat(this.d);
        s4h.q(parcel, 5, 4);
        parcel.writeFloat(this.e);
        s4h.q(parcel, 6, 4);
        parcel.writeFloat(this.f);
        s4h.q(parcel, 7, 4);
        parcel.writeFloat(this.h);
        s4h.q(parcel, 8, 4);
        parcel.writeFloat(this.n);
        s4h.o(parcel, 9, this.s, i);
        s4h.q(parcel, 10, 4);
        parcel.writeFloat(this.w);
        s4h.q(parcel, 11, 4);
        parcel.writeFloat(this.x);
        s4h.q(parcel, 12, 4);
        parcel.writeFloat(this.y);
        s4h.o(parcel, 13, this.H, i);
        s4h.q(parcel, 14, 4);
        parcel.writeFloat(this.r);
        s4h.q(parcel, 15, 4);
        parcel.writeFloat(this.I);
        s4h.s(parcel, r);
    }

    public FaceParcel(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, LandmarkParcel[] landmarkParcelArr, float f8, float f9, float f10, lff[] lffVarArr, float f11) {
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
        this.H = lffVarArr;
        this.I = f11;
    }
}
