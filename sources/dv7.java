// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dv7 extends c4 {
    public static final Parcelable.Creator<dv7> CREATOR = new nvf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public dv7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m9f.l(parcel, 4, this.c);
        m9f.s(parcel, r);
    }
}
