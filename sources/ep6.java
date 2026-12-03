// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ep6 extends c4 {
    public static final Parcelable.Creator<ep6> CREATOR = new yse((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public ls9 d;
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
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        ls9 ls9Var = this.d;
        v4f.f(parcel, 5, ls9Var == null ? null : ((wo5) ls9Var.b).asBinder());
        float f = this.e;
        v4f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        v4f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        v4f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        v4f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        v4f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        v4f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        v4f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        v4f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        v4f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        v4f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        v4f.s(parcel, r);
    }
}
