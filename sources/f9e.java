// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class f9e extends c4 {
    public static final Parcelable.Creator<f9e> CREATOR = new z8e((byte) 12);
    public final yke a;
    public final yke b;

    public f9e(yke ykeVar, yke ykeVar2) {
        this.a = ykeVar;
        this.b = ykeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f9e)) {
            return false;
        }
        f9e f9eVar = (f9e) obj;
        return r0f.a(this.a, f9eVar.a) && r0f.a(this.b, f9eVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        yke ykeVar = this.a;
        x3f.c(parcel, 1, ykeVar == null ? null : ykeVar.p());
        yke ykeVar2 = this.b;
        x3f.c(parcel, 2, ykeVar2 != null ? ykeVar2.p() : null);
        x3f.s(parcel, r);
    }
}
