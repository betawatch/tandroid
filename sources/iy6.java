// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iy6 extends c4 {
    public static final Parcelable.Creator<iy6> CREATOR = new wrg((byte) 0);
    public float H;
    public LatLng a;
    public String b;
    public String c;
    public mm0 d;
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
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.c);
        mm0 mm0Var = this.d;
        s4h.f(parcel, 5, mm0Var == null ? null : mm0Var.a.asBinder());
        float f = this.e;
        s4h.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        s4h.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        s4h.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        s4h.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        s4h.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        s4h.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        s4h.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        s4h.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        s4h.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.H;
        s4h.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        s4h.s(parcel, r);
    }
}
