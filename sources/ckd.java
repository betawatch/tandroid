// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ckd extends c4 {
    public static final Parcelable.Creator<ckd> CREATOR = new shd((byte) 19);
    public final mne a;
    public final mne b;
    public final mne c;
    public final int d;

    public ckd(mne mneVar, mne mneVar2, mne mneVar3, int i) {
        this.a = mneVar;
        this.b = mneVar2;
        this.c = mneVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ckd)) {
            return false;
        }
        ckd ckdVar = (ckd) obj;
        return k3f.a(this.a, ckdVar.a) && k3f.a(this.b, ckdVar.b) && k3f.a(this.c, ckdVar.c) && this.d == ckdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        mne mneVar = this.a;
        String b = a1e.b(mneVar == null ? null : mneVar.p());
        mne mneVar2 = this.b;
        String b2 = a1e.b(mneVar2 == null ? null : mneVar2.p());
        mne mneVar3 = this.c;
        String b3 = a1e.b(mneVar3 != null ? mneVar3.p() : null);
        StringBuilder m = wub.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return io9.k(m, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        mne mneVar = this.a;
        q6f.c(parcel, 1, mneVar == null ? null : mneVar.p());
        mne mneVar2 = this.b;
        q6f.c(parcel, 2, mneVar2 == null ? null : mneVar2.p());
        mne mneVar3 = this.c;
        q6f.c(parcel, 3, mneVar3 != null ? mneVar3.p() : null);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q6f.s(parcel, r);
    }
}
