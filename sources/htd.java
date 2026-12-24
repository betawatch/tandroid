// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class htd extends c4 {
    public static final Parcelable.Creator<htd> CREATOR = new psd(6);
    public final ssd a;
    public final ssd b;

    public htd(ssd ssdVar, ssd ssdVar2) {
        this.a = ssdVar;
        this.b = ssdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof htd)) {
            return false;
        }
        htd htdVar = (htd) obj;
        return af1.d(this.a, htdVar.a) && af1.d(this.b, htdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 2, this.a, i);
        vcf.k(parcel, 3, this.b, i);
        vcf.s(parcel, r);
    }
}
