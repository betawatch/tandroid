// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class apf extends c4 {
    public static final Parcelable.Creator<apf> CREATOR = new wff((byte) 18);
    public final int a;
    public final ArrayList b;
    public final t1f c;

    public apf(int i, ArrayList arrayList, t1f t1fVar) {
        this.a = i;
        this.b = arrayList;
        this.c = t1fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.p(parcel, 2, this.b);
        q9f.k(parcel, 3, this.c, i);
        q9f.s(parcel, r);
    }
}
