// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gj4 extends c4 {
    public static final Parcelable.Creator<gj4> CREATOR = new a7g((byte) 11);
    public final String a;

    public gj4(String str) {
        rjf.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gj4) {
            return this.a.equals(((gj4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return y50.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.s(parcel, r);
    }
}
