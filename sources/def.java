// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class def extends c4 {
    public static final Parcelable.Creator<def> CREATOR = new c8f((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public def(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        m1f.l(parcel, 3, this.c);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m1f.s(parcel, r);
    }
}
