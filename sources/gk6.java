// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gk6 extends e4 {
    public static final Parcelable.Creator<gk6> CREATOR = new edi((byte) 20);
    public ArrayList H;
    public String I;
    public String J;
    public ArrayList K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public ek6 P;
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
    public rye y;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        c9i.l(parcel, 4, this.c);
        c9i.l(parcel, 5, this.d);
        c9i.l(parcel, 6, this.e);
        c9i.l(parcel, 7, this.f);
        c9i.l(parcel, 8, this.h);
        c9i.l(parcel, 9, this.n);
        c9i.l(parcel, 10, this.r);
        c9i.l(parcel, 11, this.s);
        int i2 = this.w;
        c9i.q(parcel, 12, 4);
        parcel.writeInt(i2);
        c9i.p(parcel, 13, this.x);
        c9i.k(parcel, 14, this.y, i);
        c9i.p(parcel, 15, this.H);
        c9i.l(parcel, 16, this.I);
        c9i.l(parcel, 17, this.J);
        c9i.p(parcel, 18, this.K);
        boolean z = this.L;
        c9i.q(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        c9i.p(parcel, 20, this.M);
        c9i.p(parcel, 21, this.N);
        c9i.p(parcel, 22, this.O);
        c9i.k(parcel, 23, this.P, i);
        c9i.s(parcel, r);
    }
}
