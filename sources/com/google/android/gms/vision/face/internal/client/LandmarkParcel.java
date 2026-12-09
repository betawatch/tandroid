package com.google.android.gms.vision.face.internal.client;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class LandmarkParcel extends c4 {
    public static final Parcelable.Creator<LandmarkParcel> CREATOR = new mve((byte) 28);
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
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }
}
