// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class foe extends c4 {
    public static final Parcelable.Creator<foe> CREATOR = new a9e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public foe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        y3f.p(parcel, 4, this.c);
        y3f.s(parcel, r);
    }
}
