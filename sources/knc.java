// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class knc extends c4 {
    public final int a;
    public final int b;
    public final int c;
    public static final dk6 d = new dk6("VideoInfo", null);
    public static final Parcelable.Creator<knc> CREATOR = new g3e((byte) 9);

    public knc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof knc)) {
            return false;
        }
        knc kncVar = (knc) obj;
        return this.b == kncVar.b && this.a == kncVar.a && this.c == kncVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        i7f.s(parcel, r);
    }
}
