// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class po7 extends c4 {
    public static final Parcelable.Creator<po7> CREATOR = new w47((byte) 29);
    public final boolean a;
    public final int b;

    public po7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        vcf.s(parcel, r);
    }
}
