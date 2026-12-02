// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ii5 extends c4 {
    public static final Parcelable.Creator<ii5> CREATOR = new srd(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public ii5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.c(parcel, 3, this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.s(parcel, r);
    }
}
