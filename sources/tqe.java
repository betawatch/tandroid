// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tqe extends c4 {
    public static final Parcelable.Creator<tqe> CREATOR = new obe((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public tqe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        q6f.p(parcel, 4, this.c);
        q6f.s(parcel, r);
    }
}
