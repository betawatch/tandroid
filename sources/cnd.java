// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cnd extends c4 {
    public static final Parcelable.Creator<cnd> CREATOR = new kmd(6);
    public final nmd a;
    public final nmd b;

    public cnd(nmd nmdVar, nmd nmdVar2) {
        this.a = nmdVar;
        this.b = nmdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cnd)) {
            return false;
        }
        cnd cndVar = (cnd) obj;
        return re1.d(this.a, cndVar.a) && re1.d(this.b, cndVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.k(parcel, 3, this.b, i);
        q6f.s(parcel, r);
    }
}
