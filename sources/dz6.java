// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dz6 extends c4 {
    public static final Parcelable.Creator<dz6> CREATOR = new faf((byte) 0);
    public float H;
    public LatLng a;
    public String b;
    public String c;
    public pm0 d;
    public float e;
    public float f;
    public boolean h;
    public boolean n;
    public boolean r;
    public float s;
    public float w;
    public float x;
    public float y;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        pm0 pm0Var = this.d;
        umf.f(parcel, 5, pm0Var == null ? null : pm0Var.a.asBinder());
        float f = this.e;
        umf.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        umf.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        umf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        umf.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        umf.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        umf.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        umf.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        umf.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        umf.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.H;
        umf.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        umf.s(parcel, r);
    }
}
