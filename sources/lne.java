// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lne extends c4 {
    public static final Parcelable.Creator<lne> CREATOR = new z9e((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public lne(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.b);
        w4f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        w4f.l(parcel, 4, this.a);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        w4f.s(parcel, r);
    }
}
