// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class g9e extends c4 {
    public static final Parcelable.Creator<g9e> CREATOR = new a9e((byte) 12);
    public final zke a;
    public final zke b;

    public g9e(zke zkeVar, zke zkeVar2) {
        this.a = zkeVar;
        this.b = zkeVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g9e)) {
            return false;
        }
        g9e g9eVar = (g9e) obj;
        return s0f.a(this.a, g9eVar.a) && s0f.a(this.b, g9eVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        zke zkeVar = this.a;
        y3f.c(parcel, 1, zkeVar == null ? null : zkeVar.p());
        zke zkeVar2 = this.b;
        y3f.c(parcel, 2, zkeVar2 != null ? zkeVar2.p() : null);
        y3f.s(parcel, r);
    }
}
