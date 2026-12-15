// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ur6 extends c4 {
    public static final Parcelable.Creator<ur6> CREATOR = new xwe((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public el0 d;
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
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 2, this.a, i);
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        el0 el0Var = this.d;
        c9f.f(parcel, 5, el0Var == null ? null : el0Var.a.asBinder());
        float f = this.e;
        c9f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        c9f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        c9f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        c9f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        c9f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        c9f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        c9f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        c9f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        c9f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        c9f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        c9f.s(parcel, r);
    }
}
