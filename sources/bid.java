// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bid extends c4 implements an9 {
    public static final Parcelable.Creator<bid> CREATOR = new igd((byte) 10);
    public final ArrayList a;
    public final String b;

    public bid(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override // an9
    public final Status a() {
        return this.b != null ? Status.e : Status.r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.n(parcel, 1, this.a);
        c9f.l(parcel, 2, this.b);
        c9f.s(parcel, r);
    }
}
