// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class eyd extends c4 {
    public static final Parcelable.Creator<eyd> CREATOR = new jwd((byte) 18);
    public final String a;

    public eyd(String str) {
        rjf.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eyd) {
            return this.a.equals(((eyd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
