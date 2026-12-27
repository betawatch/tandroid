// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bkg extends c4 {
    public static final Parcelable.Creator<bkg> CREATOR = new y8g((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public bkg(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        s4h.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        s4h.s(parcel, r);
    }
}
