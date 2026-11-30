// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lgd extends c4 {
    public static final Parcelable.Creator<lgd> CREATOR = new bed((byte) 19);
    public final wje a;
    public final wje b;
    public final wje c;
    public final int d;

    public lgd(wje wjeVar, wje wjeVar2, wje wjeVar3, int i) {
        this.a = wjeVar;
        this.b = wjeVar2;
        this.c = wjeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lgd)) {
            return false;
        }
        lgd lgdVar = (lgd) obj;
        return nze.a(this.a, lgdVar.a) && nze.a(this.b, lgdVar.b) && nze.a(this.c, lgdVar.c) && this.d == lgdVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        wje wjeVar = this.a;
        String b = hxd.b(wjeVar == null ? null : wjeVar.p());
        wje wjeVar2 = this.b;
        String b2 = hxd.b(wjeVar2 == null ? null : wjeVar2.p());
        wje wjeVar3 = this.c;
        String b3 = hxd.b(wjeVar3 != null ? wjeVar3.p() : null);
        StringBuilder m = irb.m("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        m.append(b3);
        m.append(", getPinUvAuthProtocol=");
        return jl9.k(m, this.d, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        wje wjeVar = this.a;
        u2f.c(parcel, 1, wjeVar == null ? null : wjeVar.p());
        wje wjeVar2 = this.b;
        u2f.c(parcel, 2, wjeVar2 == null ? null : wjeVar2.p());
        wje wjeVar3 = this.c;
        u2f.c(parcel, 3, wjeVar3 != null ? wjeVar3.p() : null);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u2f.s(parcel, r);
    }
}
