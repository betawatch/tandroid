// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qkd extends c4 {
    public static final Parcelable.Creator<qkd> CREATOR = new rid((byte) 18);
    public final String a;

    public qkd(String str) {
        o5f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qkd) {
            return this.a.equals(((qkd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
