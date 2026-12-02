// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qr7 extends c4 {
    public static final Parcelable.Creator<qr7> CREATOR = new frf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public qr7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        w4f.l(parcel, 4, this.c);
        w4f.s(parcel, r);
    }
}
