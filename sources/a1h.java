// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a1h extends c4 {
    public static final Parcelable.Creator<a1h> CREATOR = new u0h((byte) 12);
    public final rch a;
    public final rch b;

    public a1h(rch rchVar, rch rchVar2) {
        this.a = rchVar;
        this.b = rchVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a1h)) {
            return false;
        }
        a1h a1hVar = (a1h) obj;
        return tth.a(this.a, a1hVar.a) && tth.a(this.b, a1hVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        rch rchVar = this.a;
        wwh.c(parcel, 1, rchVar == null ? null : rchVar.p());
        rch rchVar2 = this.b;
        wwh.c(parcel, 2, rchVar2 != null ? rchVar2.p() : null);
        wwh.s(parcel, r);
    }
}
