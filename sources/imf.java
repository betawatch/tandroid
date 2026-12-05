// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class imf extends c4 {
    public static final Parcelable.Creator<imf> CREATOR = new zcf((byte) 19);
    public final long a;
    public final mne b;
    public final mne c;
    public final mne d;

    public imf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        n4f.h(bArr);
        mne o = mne.o(bArr.length, bArr);
        n4f.h(bArr2);
        mne o2 = mne.o(bArr2.length, bArr2);
        n4f.h(bArr3);
        mne o3 = mne.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof imf)) {
            return false;
        }
        imf imfVar = (imf) obj;
        return this.a == imfVar.a && k3f.a(this.b, imfVar.b) && k3f.a(this.c, imfVar.c) && k3f.a(this.d, imfVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        q6f.c(parcel, 2, this.b.p());
        q6f.c(parcel, 3, this.c.p());
        q6f.c(parcel, 4, this.d.p());
        q6f.s(parcel, r);
    }
}
