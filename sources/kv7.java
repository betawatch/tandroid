// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kv7 extends c4 {
    public static final Parcelable.Creator<kv7> CREATOR = new xhi((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public kv7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        wwh.l(parcel, 4, this.c);
        wwh.s(parcel, r);
    }
}
