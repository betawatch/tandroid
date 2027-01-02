// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class njg extends e4 {
    public static final Parcelable.Creator<njg> CREATOR = new jig((byte) 14);
    public final boolean a;

    public njg(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof njg) && this.a == ((njg) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9i.s(parcel, r);
    }
}
