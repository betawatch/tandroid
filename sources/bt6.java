// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bt6 extends c4 {
    public static final Parcelable.Creator<bt6> CREATOR = new t0f((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public dl0 d;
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
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 2, this.a, i);
        ucf.l(parcel, 3, this.b);
        ucf.l(parcel, 4, this.c);
        dl0 dl0Var = this.d;
        ucf.f(parcel, 5, dl0Var == null ? null : dl0Var.a.asBinder());
        float f = this.e;
        ucf.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        ucf.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        ucf.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        ucf.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        ucf.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        ucf.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        ucf.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        ucf.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        ucf.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        ucf.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        ucf.s(parcel, r);
    }
}
