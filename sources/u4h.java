// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u4h extends c4 {
    public static final Parcelable.Creator<u4h> CREATOR = new o4h((byte) 12);
    public final lgh a;
    public final lgh b;

    public u4h(lgh lghVar, lgh lghVar2) {
        this.a = lghVar;
        this.b = lghVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u4h)) {
            return false;
        }
        u4h u4hVar = (u4h) obj;
        return kxh.a(this.a, u4hVar.a) && kxh.a(this.b, u4hVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        lgh lghVar = this.a;
        n0i.c(parcel, 1, lghVar == null ? null : lghVar.p());
        lgh lghVar2 = this.b;
        n0i.c(parcel, 2, lghVar2 != null ? lghVar2.p() : null);
        n0i.s(parcel, r);
    }
}
