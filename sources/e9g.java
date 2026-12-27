// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e9g extends c4 {
    public static final Parcelable.Creator<e9g> CREATOR = new y8g((byte) 12);
    public final vkg a;
    public final vkg b;

    public e9g(vkg vkgVar, vkg vkgVar2) {
        this.a = vkgVar;
        this.b = vkgVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e9g)) {
            return false;
        }
        e9g e9gVar = (e9g) obj;
        return m1h.a(this.a, e9gVar.a) && m1h.a(this.b, e9gVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        vkg vkgVar = this.a;
        s4h.c(parcel, 1, vkgVar == null ? null : vkgVar.p());
        vkg vkgVar2 = this.b;
        s4h.c(parcel, 2, vkgVar2 != null ? vkgVar2.p() : null);
        s4h.s(parcel, r);
    }
}
