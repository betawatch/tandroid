// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dp6 extends c4 {
    public static final Parcelable.Creator<dp6> CREATOR = new zse((byte) 0);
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
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        ls9 ls9Var = this.d;
        w4f.f(parcel, 5, ls9Var == null ? null : ((vo5) ls9Var.b).asBinder());
        float f = this.e;
        w4f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        w4f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        w4f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        w4f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        w4f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        w4f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        w4f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        w4f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        w4f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        w4f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        w4f.s(parcel, r);
    }
}
