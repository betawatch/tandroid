// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kpc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final bl6 d = new bl6("VideoInfo", null);
    public static final Parcelable.Creator<kpc> CREATOR = new i5e((byte) 9);

    public kpc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kpc)) {
            return false;
        }
        kpc kpcVar = (kpc) obj;
        return this.b == kpcVar.b && this.a == kpcVar.a && this.c == kpcVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m9f.s(parcel, r);
    }
}
