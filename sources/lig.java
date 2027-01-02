// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lig extends e4 {
    public static final Parcelable.Creator<lig> CREATOR = new wmg(15);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public boolean s;
    public String w;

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
        boolean z = this.s;
        c9i.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        c9i.l(parcel, 12, this.w);
        c9i.s(parcel, r);
    }
}
