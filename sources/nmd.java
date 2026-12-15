// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nmd extends c4 {
    public static final Parcelable.Creator<nmd> CREATOR = new dkd((byte) 19);
    public final wpe a;
    public final wpe b;
    public final wpe c;
    public final int d;

    public nmd(wpe wpeVar, wpe wpeVar2, wpe wpeVar3, int i) {
        this.a = wpeVar;
        this.b = wpeVar2;
        this.c = wpeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nmd)) {
            return false;
        }
        nmd nmdVar = (nmd) obj;
        return x5f.a(this.a, nmdVar.a) && x5f.a(this.b, nmdVar.b) && x5f.a(this.c, nmdVar.c) && this.d == nmdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        wpe wpeVar = this.a;
        String b = i3e.b(wpeVar == null ? null : wpeVar.p());
        wpe wpeVar2 = this.b;
        String b2 = i3e.b(wpeVar2 == null ? null : wpeVar2.p());
        wpe wpeVar3 = this.c;
        String b3 = i3e.b(wpeVar3 != null ? wpeVar3.p() : null);
        StringBuilder l = c4c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return ms9.k(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        wpe wpeVar = this.a;
        c9f.c(parcel, 1, wpeVar == null ? null : wpeVar.p());
        wpe wpeVar2 = this.b;
        c9f.c(parcel, 2, wpeVar2 == null ? null : wpeVar2.p());
        wpe wpeVar3 = this.c;
        c9f.c(parcel, 3, wpeVar3 != null ? wpeVar3.p() : null);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9f.s(parcel, r);
    }
}
