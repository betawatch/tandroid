// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class egg extends c4 {
    public static final Parcelable.Creator<egg> CREATOR = new mfg(6);
    public final pfg a;
    public final pfg b;

    public egg(pfg pfgVar, pfg pfgVar2) {
        this.a = pfgVar;
        this.b = pfgVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof egg)) {
            return false;
        }
        egg eggVar = (egg) obj;
        return hf1.d(this.a, eggVar.a) && hf1.d(this.b, eggVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.k(parcel, 3, this.b, i);
        n0i.s(parcel, r);
    }
}
