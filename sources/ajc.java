// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ajc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final rg6 d = new rg6("VideoInfo", null);
    public static final Parcelable.Creator<ajc> CREATOR = new xyd((byte) 9);

    public ajc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ajc)) {
            return false;
        }
        ajc ajcVar = (ajc) obj;
        return this.b == ajcVar.b && this.a == ajcVar.a && this.c == ajcVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
