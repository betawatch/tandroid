// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tk9 extends c4 {
    public static final Parcelable.Creator<tk9> CREATOR = new w47((byte) 17);
    public final Bundle a;
    public pt b;

    public tk9(Bundle bundle) {
        this.a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.b(parcel, 2, this.a);
        vcf.s(parcel, r);
    }
}
