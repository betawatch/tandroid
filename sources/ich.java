// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ich extends e4 {
    public static final Parcelable.Creator<ich> CREATOR = new cch((byte) 12);
    public final znh a;
    public final znh b;

    public ich(znh znhVar, znh znhVar2) {
        this.a = znhVar;
        this.b = znhVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ich)) {
            return false;
        }
        ich ichVar = (ich) obj;
        return t5i.a(this.a, ichVar.a) && t5i.a(this.b, ichVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        znh znhVar = this.a;
        o8i.c(parcel, 1, znhVar == null ? null : znhVar.p());
        znh znhVar2 = this.b;
        o8i.c(parcel, 2, znhVar2 != null ? znhVar2.p() : null);
        o8i.s(parcel, r);
    }
}
