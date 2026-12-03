// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mhf extends c4 {
    public static final Parcelable.Creator<mhf> CREATOR = new lbf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public mhf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        w4f.l(parcel, 3, this.c);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        w4f.s(parcel, r);
    }
}
