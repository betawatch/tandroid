// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lmd extends c4 {
    public static final Parcelable.Creator<lmd> CREATOR = new mkd((byte) 18);
    public final String a;

    public lmd(String str) {
        j7f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lmd) {
            return this.a.equals(((lmd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.s(parcel, r);
    }
}
