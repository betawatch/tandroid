package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class FaceParcel extends c4 {
    public static final Parcelable.Creator<FaceParcel> CREATOR = new opd((byte) 21);
    public final ced[] E;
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
        this(i, i2, f, f2, f3, f4, f5, f6, 0.0f, landmarkParcelArr, f7, f8, f9, new ced[0], -1.0f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        u2f.q(parcel, 4, 4);
        parcel.writeFloat(this.d);
        u2f.q(parcel, 5, 4);
        parcel.writeFloat(this.e);
        u2f.q(parcel, 6, 4);
        parcel.writeFloat(this.f);
        u2f.q(parcel, 7, 4);
        parcel.writeFloat(this.h);
        u2f.q(parcel, 8, 4);
        parcel.writeFloat(this.n);
        u2f.o(parcel, 9, this.s, i);
        u2f.q(parcel, 10, 4);
        parcel.writeFloat(this.w);
        u2f.q(parcel, 11, 4);
        parcel.writeFloat(this.x);
        u2f.q(parcel, 12, 4);
        parcel.writeFloat(this.y);
        u2f.o(parcel, 13, this.E, i);
        u2f.q(parcel, 14, 4);
        parcel.writeFloat(this.r);
        u2f.q(parcel, 15, 4);
        parcel.writeFloat(this.F);
        u2f.s(parcel, r);
    }

    public FaceParcel(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, LandmarkParcel[] landmarkParcelArr, float f8, float f9, float f10, ced[] cedVarArr, float f11) {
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
        this.E = cedVarArr;
        this.F = f11;
    }
}
