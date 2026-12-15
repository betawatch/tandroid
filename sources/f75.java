// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class f75 extends c4 {
    public static final Parcelable.Creator<f75> CREATOR = new qkd((byte) 16);
    public final boolean a;

    public f75(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f75) && this.a == ((f75) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q9f.s(parcel, r);
    }
}
