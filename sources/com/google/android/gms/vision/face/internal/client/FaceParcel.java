package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class FaceParcel extends e4 {
    public static final Parcelable.Creator<FaceParcel> CREATOR = new xtg((byte) 21);
    public final qig[] H;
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
        this(i, i2, f, f2, f3, f4, f5, f6, 0.0f, landmarkParcelArr, f7, f8, f9, new qig[0], -1.0f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o8i.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        o8i.q(parcel, 4, 4);
        parcel.writeFloat(this.d);
        o8i.q(parcel, 5, 4);
        parcel.writeFloat(this.e);
        o8i.q(parcel, 6, 4);
        parcel.writeFloat(this.f);
        o8i.q(parcel, 7, 4);
        parcel.writeFloat(this.h);
        o8i.q(parcel, 8, 4);
        parcel.writeFloat(this.n);
        o8i.o(parcel, 9, this.s, i);
        o8i.q(parcel, 10, 4);
        parcel.writeFloat(this.w);
        o8i.q(parcel, 11, 4);
        parcel.writeFloat(this.x);
        o8i.q(parcel, 12, 4);
        parcel.writeFloat(this.y);
        o8i.o(parcel, 13, this.H, i);
        o8i.q(parcel, 14, 4);
        parcel.writeFloat(this.r);
        o8i.q(parcel, 15, 4);
        parcel.writeFloat(this.I);
        o8i.s(parcel, r);
    }

    public FaceParcel(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, LandmarkParcel[] landmarkParcelArr, float f8, float f9, float f10, qig[] qigVarArr, float f11) {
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
        this.H = qigVarArr;
        this.I = f11;
    }
}
