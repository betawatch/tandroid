// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pjf extends c4 {
    public static final Parcelable.Creator<pjf> CREATOR = new laf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final jwe c;

    public pjf(int i, ArrayList arrayList, jwe jweVar) {
        this.a = i;
        this.b = arrayList;
        this.c = jweVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.p(parcel, 2, this.b);
        y3f.k(parcel, 3, this.c, i);
        y3f.s(parcel, r);
    }
}
