// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gqb extends c4 {
    public static final Parcelable.Creator<gqb> CREATOR = new kcd((byte) 0);
    public final int a;
    public List b;

    public gqb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.p(parcel, 2, this.b);
        w4f.s(parcel, r);
    }
}
