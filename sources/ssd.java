// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ssd extends c4 {
    public static final Parcelable.Creator<ssd> CREATOR = new psd((byte) 3);
    public final float a;
    public final float b;
    public final float c;

    public ssd(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ssd)) {
            return false;
        }
        ssd ssdVar = (ssd) obj;
        return this.a == ssdVar.a && this.b == ssdVar.b && this.c == ssdVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a), Float.valueOf(this.b), Float.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeFloat(this.a);
        vcf.q(parcel, 3, 4);
        parcel.writeFloat(this.b);
        vcf.q(parcel, 4, 4);
        parcel.writeFloat(this.c);
        vcf.s(parcel, r);
    }
}
