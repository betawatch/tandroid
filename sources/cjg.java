// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cjg extends e4 {
    public static final Parcelable.Creator<cjg> CREATOR = new jig((byte) 11);
    public final long a;

    public cjg(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cjg) && this.a == ((cjg) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        c9i.s(parcel, r);
    }
}
