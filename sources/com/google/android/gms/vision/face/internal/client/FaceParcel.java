package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class FaceParcel extends c4 {
    public static final Parcelable.Creator<FaceParcel> CREATOR = new ytd((byte) 21);
    public final kid[] E;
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
        this(i, i2, f, f2, f3, f4, f5, f6, 0.0f, landmarkParcelArr, f7, f8, f9, new kid[0], -1.0f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        i7f.q(parcel, 4, 4);
        parcel.writeFloat(this.d);
        i7f.q(parcel, 5, 4);
        parcel.writeFloat(this.e);
        i7f.q(parcel, 6, 4);
        parcel.writeFloat(this.f);
        i7f.q(parcel, 7, 4);
        parcel.writeFloat(this.h);
        i7f.q(parcel, 8, 4);
        parcel.writeFloat(this.n);
        i7f.o(parcel, 9, this.s, i);
        i7f.q(parcel, 10, 4);
        parcel.writeFloat(this.w);
        i7f.q(parcel, 11, 4);
        parcel.writeFloat(this.x);
        i7f.q(parcel, 12, 4);
        parcel.writeFloat(this.y);
        i7f.o(parcel, 13, this.E, i);
        i7f.q(parcel, 14, 4);
        parcel.writeFloat(this.r);
        i7f.q(parcel, 15, 4);
        parcel.writeFloat(this.F);
        i7f.s(parcel, r);
    }

    public FaceParcel(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, LandmarkParcel[] landmarkParcelArr, float f8, float f9, float f10, kid[] kidVarArr, float f11) {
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
        this.E = kidVarArr;
        this.F = f11;
    }
}
