// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tkf extends c4 {
    public static final Parcelable.Creator<tkf> CREATOR = new vjf((byte) 7);
    public final String a;

    public tkf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tkf) {
            return m1h.a(this.a, ((tkf) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.s(parcel, r);
    }
}
