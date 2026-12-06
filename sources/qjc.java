// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qjc extends c4 {
    public static final Parcelable.Creator<qjc> CREATOR = new pmd((byte) 20);
    public final boolean a;

    public qjc(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qjc) && this.a == ((qjc) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.s(parcel, r);
    }
}
