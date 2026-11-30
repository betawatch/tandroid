// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ofc extends c4 {
    public static final Parcelable.Creator<ofc> CREATOR = new zgd((byte) 23);
    public final int a;
    public final short b;
    public final short c;

    public ofc(int i, short s, short s2) {
        this.a = i;
        this.b = s;
        this.c = s2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ofc)) {
            return false;
        }
        ofc ofcVar = (ofc) obj;
        return this.a == ofcVar.a && this.b == ofcVar.b && this.c == ofcVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Short.valueOf(this.b), Short.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        a1f.s(parcel, r);
    }
}
