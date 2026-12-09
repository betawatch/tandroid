// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ag0 extends c4 {
    public static final Parcelable.Creator<ag0> CREATOR = new mce((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = this.a;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.l(parcel, 5, this.d);
        r7f.s(parcel, r);
    }
}
