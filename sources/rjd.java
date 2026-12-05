// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rjd extends c4 {
    public static final Parcelable.Creator<rjd> CREATOR = new shd((byte) 18);
    public final String a;

    public rjd(String str) {
        n4f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rjd) {
            return this.a.equals(((rjd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
