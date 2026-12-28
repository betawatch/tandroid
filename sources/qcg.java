// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qcg extends c4 {
    public static final Parcelable.Creator<qcg> CREATOR = new sbg((byte) 7);
    public final String a;

    public qcg(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qcg) {
            return tth.a(this.a, ((qcg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
