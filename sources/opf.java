// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class opf extends c4 {
    public static final Parcelable.Creator<opf> CREATOR = new jcd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public opf(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof opf)) {
            return false;
        }
        opf opfVar = (opf) obj;
        return this.a == opfVar.a && this.b == opfVar.b && this.c == opfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        a1f.s(parcel, r);
    }
}
