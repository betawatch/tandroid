// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jjd extends c4 {
    public static final Parcelable.Creator<jjd> CREATOR = new w47((byte) 24);
    public final ArrayList a;

    public jjd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.p(parcel, 1, this.a);
        vcf.s(parcel, r);
    }
}
