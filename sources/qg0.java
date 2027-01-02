// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qg0 extends e4 {
    public static final Parcelable.Creator<qg0> CREATOR = new tuh((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        int i2 = this.c;
        c9i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        c9i.s(parcel, r);
    }
}
