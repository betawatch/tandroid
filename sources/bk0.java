// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bk0 extends c4 {
    public static final Parcelable.Creator<bk0> CREATOR = new msd((byte) 21);
    public final boolean a;
    public final byte[] b;
    public final String c;

    public bk0(boolean z, byte[] bArr, String str) {
        if (z) {
            rjf.h(bArr);
            rjf.h(str);
        }
        this.a = z;
        this.b = bArr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk0)) {
            return false;
        }
        bk0 bk0Var = (bk0) obj;
        return this.a == bk0Var.a && Arrays.equals(this.b, bk0Var.b) && Objects.equals(this.c, bk0Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.a), this.c) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        nlf.c(parcel, 2, this.b);
        nlf.l(parcel, 3, this.c);
        nlf.s(parcel, r);
    }
}
