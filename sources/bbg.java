// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bbg extends c4 {
    public static final Parcelable.Creator<bbg> CREATOR = new mfg(15);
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
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.l(parcel, 6, this.e);
        n0i.l(parcel, 7, this.f);
        n0i.l(parcel, 8, this.h);
        n0i.l(parcel, 9, this.n);
        n0i.l(parcel, 10, this.r);
        boolean z = this.s;
        n0i.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        n0i.l(parcel, 12, this.w);
        n0i.s(parcel, r);
    }
}
