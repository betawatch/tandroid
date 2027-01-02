// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ig0 extends e4 {
    public static final Parcelable.Creator<ig0> CREATOR = new w2h((byte) 16);
    public mg0 a;
    public String b;
    public String c;
    public ng0[] d;
    public kg0[] e;
    public String[] f;
    public fg0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 2, this.a, i);
        c9i.l(parcel, 3, this.b);
        c9i.l(parcel, 4, this.c);
        c9i.o(parcel, 5, this.d, i);
        c9i.o(parcel, 6, this.e, i);
        c9i.m(parcel, 7, this.f);
        c9i.o(parcel, 8, this.h, i);
        c9i.s(parcel, r);
    }
}
