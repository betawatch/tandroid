// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ek6 extends e4 {
    public static final Parcelable.Creator<ek6> CREATOR = new tuh((byte) 10);
    public String a;
    public fk6 b;
    public rye c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.k(parcel, 3, this.b, i);
        c9i.k(parcel, 5, this.c, i);
        c9i.s(parcel, r);
    }
}
