// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ree extends c4 {
    public static final Parcelable.Creator<ree> CREATOR = new lee((byte) 12);
    public final kqe a;
    public final kqe b;

    public ree(kqe kqeVar, kqe kqeVar2) {
        this.a = kqeVar;
        this.b = kqeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ree)) {
            return false;
        }
        ree reeVar = (ree) obj;
        return l6f.a(this.a, reeVar.a) && l6f.a(this.b, reeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        kqe kqeVar = this.a;
        q9f.c(parcel, 1, kqeVar == null ? null : kqeVar.p());
        kqe kqeVar2 = this.b;
        q9f.c(parcel, 2, kqeVar2 != null ? kqeVar2.p() : null);
        q9f.s(parcel, r);
    }
}
