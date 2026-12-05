// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dmf extends c4 {
    public static final Parcelable.Creator<dmf> CREATOR = new zcf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final xye c;

    public dmf(int i, ArrayList arrayList, xye xyeVar) {
        this.a = i;
        this.b = arrayList;
        this.c = xyeVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.p(parcel, 2, this.b);
        q6f.k(parcel, 3, this.c, i);
        q6f.s(parcel, r);
    }
}
