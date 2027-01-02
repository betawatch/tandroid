// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d9f extends e4 {
    public static final Parcelable.Creator<d9f> CREATOR = new jig((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        int i2 = this.a;
        c9i.q(parcel, 1, 4);
        parcel.writeInt(i2);
        c9i.l(parcel, 2, this.b);
        c9i.l(parcel, 3, this.c);
        c9i.s(parcel, r);
    }
}
