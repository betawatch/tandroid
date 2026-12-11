// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class k65 extends c4 {
    public static final Parcelable.Creator<k65> CREATOR = new jid((byte) 16);
    public final boolean a;

    public k65(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof k65) && this.a == ((k65) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        i7f.s(parcel, r);
    }
}
