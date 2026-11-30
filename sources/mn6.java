// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mn6 extends c4 {
    public static final Parcelable.Creator<mn6> CREATOR = new xqe((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public rq9 d;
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
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 2, this.a, i);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        rq9 rq9Var = this.d;
        u2f.f(parcel, 5, rq9Var == null ? null : ((dn5) rq9Var.b).asBinder());
        float f = this.e;
        u2f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        u2f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        u2f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        u2f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        u2f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        u2f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        u2f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        u2f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        u2f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        u2f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        u2f.s(parcel, r);
    }
}
