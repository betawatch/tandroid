// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kxc extends c4 {
    public static final Parcelable.Creator<kxc> CREATOR = new u0e((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public kxc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kxc)) {
            return false;
        }
        kxc kxcVar = (kxc) obj;
        return this.a == kxcVar.a && this.b == kxcVar.b && this.c == kxcVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
