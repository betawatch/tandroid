// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ube extends c4 {
    public static final Parcelable.Creator<ube> CREATOR = new obe((byte) 12);
    public final mne a;
    public final mne b;

    public ube(mne mneVar, mne mneVar2) {
        this.a = mneVar;
        this.b = mneVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ube)) {
            return false;
        }
        ube ubeVar = (ube) obj;
        return k3f.a(this.a, ubeVar.a) && k3f.a(this.b, ubeVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        mne mneVar = this.a;
        q6f.c(parcel, 1, mneVar == null ? null : mneVar.p());
        mne mneVar2 = this.b;
        q6f.c(parcel, 2, mneVar2 != null ? mneVar2.p() : null);
        q6f.s(parcel, r);
    }
}
