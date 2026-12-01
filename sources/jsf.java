// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class jsf extends c4 {
    public static final Parcelable.Creator<jsf> CREATOR = new ffd((byte) 6);
    public final int a;
    public final boolean b;
    public final boolean c;

    public jsf(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jsf)) {
            return false;
        }
        jsf jsfVar = (jsf) obj;
        return this.a == jsfVar.a && this.b == jsfVar.b && this.c == jsfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        y3f.s(parcel, r);
    }
}
