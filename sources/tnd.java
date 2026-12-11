// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tnd extends c4 {
    public static final Parcelable.Creator<tnd> CREATOR = new bnd(6);
    public final end a;
    public final end b;

    public tnd(end endVar, end endVar2) {
        this.a = endVar;
        this.b = endVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tnd)) {
            return false;
        }
        tnd tndVar = (tnd) obj;
        return af1.d(this.a, tndVar.a) && af1.d(this.b, tndVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.k(parcel, 3, this.b, i);
        i7f.s(parcel, r);
    }
}
