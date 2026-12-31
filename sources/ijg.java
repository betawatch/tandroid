// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ijg extends e4 {
    public static final Parcelable.Creator<ijg> CREATOR = new pig((byte) 11);
    public final long a;

    public ijg(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ijg) && this.a == ((ijg) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        o8i.s(parcel, r);
    }
}
