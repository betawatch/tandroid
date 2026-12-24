// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class r33 extends c4 {
    public static final Parcelable.Creator<r33> CREATOR = new m41((byte) 12);
    public final String a;
    public final Bundle b;

    public r33(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.b(parcel, 2, this.b);
        vcf.s(parcel, r);
    }
}
