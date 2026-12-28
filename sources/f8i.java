// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f8i extends c4 {
    public static final Parcelable.Creator<f8i> CREATOR = new d2i((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public f8i(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        wwh.l(parcel, 3, this.c);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        wwh.s(parcel, r);
    }
}
