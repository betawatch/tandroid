// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rye extends e4 {
    public static final Parcelable.Creator<rye> CREATOR = new tuh(23);
    public long a;
    public long b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        long j = this.a;
        c9i.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        c9i.q(parcel, 3, 8);
        parcel.writeLong(j2);
        c9i.s(parcel, r);
    }
}
