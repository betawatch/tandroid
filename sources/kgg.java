// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kgg extends c4 {
    public static final Parcelable.Creator<kgg> CREATOR = new mfg((byte) 7);
    public final String a;

    public kgg(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kgg) {
            return kxh.a(this.a, ((kgg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
