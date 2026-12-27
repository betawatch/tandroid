// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mv6 extends c4 {
    public static final Parcelable.Creator<mv6> CREATOR = new gah((byte) 20);
    public ArrayList H;
    public String I;
    public String J;
    public ArrayList K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public kv6 P;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public String s;
    public int w;
    public ArrayList x;
    public bud y;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.c);
        s4h.l(parcel, 5, this.d);
        s4h.l(parcel, 6, this.e);
        s4h.l(parcel, 7, this.f);
        s4h.l(parcel, 8, this.h);
        s4h.l(parcel, 9, this.n);
        s4h.l(parcel, 10, this.r);
        s4h.l(parcel, 11, this.s);
        int i2 = this.w;
        s4h.q(parcel, 12, 4);
        parcel.writeInt(i2);
        s4h.p(parcel, 13, this.x);
        s4h.k(parcel, 14, this.y, i);
        s4h.p(parcel, 15, this.H);
        s4h.l(parcel, 16, this.I);
        s4h.l(parcel, 17, this.J);
        s4h.p(parcel, 18, this.K);
        boolean z = this.L;
        s4h.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        s4h.p(parcel, 20, this.M);
        s4h.p(parcel, 21, this.N);
        s4h.p(parcel, 22, this.O);
        s4h.k(parcel, 23, this.P, i);
        s4h.s(parcel, r);
    }
}
