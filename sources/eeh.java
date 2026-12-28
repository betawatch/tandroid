// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class eeh extends c4 {
    public static final Parcelable.Creator<eeh> CREATOR = new u0h((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public eeh(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.b);
        wwh.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        wwh.l(parcel, 4, this.a);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        wwh.s(parcel, r);
    }
}
