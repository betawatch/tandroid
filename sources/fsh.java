// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fsh extends c4 {
    public static final Parcelable.Creator<fsh> CREATOR = new kff((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public fsh(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fsh)) {
            return false;
        }
        fsh fshVar = (fsh) obj;
        return this.a == fshVar.a && this.b == fshVar.b && this.c == fshVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4h.s(parcel, r);
    }
}
