// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p49 extends c4 {
    public static final Parcelable.Creator<p49> CREATOR;
    public final t49 a;
    public final mne b;
    public final ArrayList c;

    static {
        lvd.y(2, ywd.a, ywd.b);
        CREATOR = new shd((byte) 27);
    }

    public p49(String str, byte[] bArr, ArrayList arrayList) {
        mne mneVar = mne.c;
        mne o = mne.o(bArr.length, bArr);
        n4f.h(str);
        try {
            this.a = t49.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (s49 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p49)) {
            return false;
        }
        p49 p49Var = (p49) obj;
        ArrayList arrayList = p49Var.c;
        if (!this.a.equals(p49Var.a) || !k3f.a(this.b, p49Var.b)) {
            return false;
        }
        ArrayList arrayList2 = this.c;
        return arrayList2 == null ? arrayList == null : arrayList != null && arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String b = a1e.b(this.b.p());
        return a10.k(wub.m("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        this.a.getClass();
        q6f.l(parcel, 2, "public-key");
        q6f.c(parcel, 3, this.b.p());
        q6f.p(parcel, 4, this.c);
        q6f.s(parcel, r);
    }
}
