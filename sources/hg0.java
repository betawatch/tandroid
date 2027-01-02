// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hg0 extends e4 {
    public static final Parcelable.Creator<hg0> CREATOR = new vbh((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public gg0 f;
    public gg0 h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        c9i.l(parcel, 4, this.c);
        c9i.l(parcel, 5, this.d);
        c9i.l(parcel, 6, this.e);
        c9i.k(parcel, 7, this.f, i);
        c9i.k(parcel, 8, this.h, i);
        c9i.s(parcel, r);
    }
}
