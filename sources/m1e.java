// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class m1e extends c4 {
    public static final Parcelable.Creator<m1e> CREATOR = new u0e(6);
    public final x0e a;
    public final x0e b;

    public m1e(x0e x0eVar, x0e x0eVar2) {
        this.a = x0eVar;
        this.b = x0eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1e)) {
            return false;
        }
        m1e m1eVar = (m1e) obj;
        return tg1.d(this.a, m1eVar.a) && tg1.d(this.b, m1eVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        nlf.k(parcel, 3, this.b, i);
        nlf.s(parcel, r);
    }
}
