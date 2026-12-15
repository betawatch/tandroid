// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class c75 extends c4 {
    public static final Parcelable.Creator<c75> CREATOR = new mkd((byte) 16);
    public final boolean a;

    public c75(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c75) && this.a == ((c75) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m9f.s(parcel, r);
    }
}
