// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dee extends c4 {
    public static final Parcelable.Creator<dee> CREATOR = new xde((byte) 12);
    public final wpe a;
    public final wpe b;

    public dee(wpe wpeVar, wpe wpeVar2) {
        this.a = wpeVar;
        this.b = wpeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dee)) {
            return false;
        }
        dee deeVar = (dee) obj;
        return x5f.a(this.a, deeVar.a) && x5f.a(this.b, deeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        wpe wpeVar = this.a;
        c9f.c(parcel, 1, wpeVar == null ? null : wpeVar.p());
        wpe wpeVar2 = this.b;
        c9f.c(parcel, 2, wpeVar2 != null ? wpeVar2.p() : null);
        c9f.s(parcel, r);
    }
}
