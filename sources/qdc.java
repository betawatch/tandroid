// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qdc extends c4 {
    public static final Parcelable.Creator<qdc> CREATOR = new u0e((byte) 9);
    public final odc a;
    public final String b;

    static {
        new qdc("supported", null);
        new qdc("not-supported", null);
    }

    public qdc(String str, String str2) {
        rjf.h(str);
        try {
            this.a = odc.a(str);
            this.b = str2;
        } catch (pdc e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qdc)) {
            return false;
        }
        qdc qdcVar = (qdc) obj;
        return lsf.a(this.a, qdcVar.a) && lsf.a(this.b, qdcVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a.a);
        nlf.l(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
