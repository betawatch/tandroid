// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class tkd extends c4 {
    public static final Parcelable.Creator<tkd> CREATOR = new vjd((byte) 7);
    public final String a;

    public tkd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tkd) {
            return s0f.a(this.a, ((tkd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
