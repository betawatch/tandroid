// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ikd extends c4 {
    public static final Parcelable.Creator<ikd> CREATOR = new yhd((byte) 19);
    public final sne a;
    public final sne b;
    public final sne c;
    public final int d;

    public ikd(sne sneVar, sne sneVar2, sne sneVar3, int i) {
        this.a = sneVar;
        this.b = sneVar2;
        this.c = sneVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ikd)) {
            return false;
        }
        ikd ikdVar = (ikd) obj;
        return o3f.a(this.a, ikdVar.a) && o3f.a(this.b, ikdVar.b) && o3f.a(this.c, ikdVar.c) && this.d == ikdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        sne sneVar = this.a;
        String b = e1e.b(sneVar == null ? null : sneVar.p());
        sne sneVar2 = this.b;
        String b2 = e1e.b(sneVar2 == null ? null : sneVar2.p());
        sne sneVar3 = this.c;
        String b3 = e1e.b(sneVar3 != null ? sneVar3.p() : null);
        StringBuilder l = pvb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return to9.l(l, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        sne sneVar = this.a;
        u6f.c(parcel, 1, sneVar == null ? null : sneVar.p());
        sne sneVar2 = this.b;
        u6f.c(parcel, 2, sneVar2 == null ? null : sneVar2.p());
        sne sneVar3 = this.c;
        u6f.c(parcel, 3, sneVar3 != null ? sneVar3.p() : null);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u6f.s(parcel, r);
    }
}
