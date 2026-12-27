// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oq5 extends c4 {
    public static final Parcelable.Creator<oq5> CREATOR = new rqf(3);
    public final String a;
    public final byte[] b;
    public final int c;

    public oq5(int i, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.c(parcel, 3, this.b);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        s4h.s(parcel, r);
    }
}
