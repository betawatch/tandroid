// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
