// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lce extends c4 {
    public static final Parcelable.Creator<lce> CREATOR = new fce((byte) 12);
    public final doe a;
    public final doe b;

    public lce(doe doeVar, doe doeVar2) {
        this.a = doeVar;
        this.b = doeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lce)) {
            return false;
        }
        lce lceVar = (lce) obj;
        return d4f.a(this.a, lceVar.a) && d4f.a(this.b, lceVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        doe doeVar = this.a;
        i7f.c(parcel, 1, doeVar == null ? null : doeVar.p());
        doe doeVar2 = this.b;
        i7f.c(parcel, 2, doeVar2 != null ? doeVar2.p() : null);
        i7f.s(parcel, r);
    }
}
