// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gd4 extends e4 {
    public static final Parcelable.Creator<gd4> CREATOR = new cti((byte) 11);
    public final String a;

    public gd4(String str) {
        z6i.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gd4) {
            return this.a.equals(((gd4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return c50.k(new StringBuilder("FidoAppIdExtension{appid='"), this.a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.s(parcel, r);
    }
}
