// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fje extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final jr6 d = new jr6("VideoInfo", null);
    public static final Parcelable.Creator<fje> CREATOR = new yzf((byte) 9);

    public fje(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fje)) {
            return false;
        }
        fje fjeVar = (fje) obj;
        return this.b == fjeVar.b && this.a == fjeVar.a && this.c == fjeVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        s4h.s(parcel, r);
    }
}
